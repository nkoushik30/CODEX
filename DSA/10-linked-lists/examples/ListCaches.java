import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.OptionalInt;

/** Single-threaded manual sentinel designs; lookup costs have ordinary hash-table assumptions. */
public final class ListCaches {
    private ListCaches() { }
    private static final class Entry {
        private final int key; private int value; private long frequency = 1; private Entry previous, next;
        private Entry(int key, int value) { this.key = key; this.value = value; }
    }
    private static final class Bucket {
        private final Entry root = new Entry(0, 0);
        private Bucket() { root.next = root; root.previous = root; }
        private boolean isEmpty() { return root.next == root; }
        private void append(Entry node) { node.previous = root.previous; node.next = root; root.previous.next = node; root.previous = node; }
        private static void unlink(Entry node) { node.previous.next = node.next; node.next.previous = node.previous; node.previous = null; node.next = null; }
        private Entry removeOldest() { if (isEmpty()) throw new IllegalStateException(); Entry node = root.next; unlink(node); return node; }
        private List<Integer> keys(int expectedMaximum) {
            List<Integer> result = new ArrayList<>(); Entry previous = root, node = root.next;
            while (node != root) {
                if (node == null || node.previous != previous || result.size() >= expectedMaximum) throw new IllegalStateException("broken bucket");
                result.add(node.key); previous = node; node = node.next;
            }
            if (root.previous != previous || previous.next != root) throw new IllegalStateException(); return List.copyOf(result);
        }
    }
    public static final class Lru {
        private final int capacity; private final Map<Integer,Entry> entries = new HashMap<>(); private final Bucket order = new Bucket();
        public Lru(int capacity) { if (capacity < 0) throw new IllegalArgumentException(); this.capacity = capacity; }
        public OptionalInt get(int key) {
            Entry entry = entries.get(key); if (entry == null) return OptionalInt.empty(); Bucket.unlink(entry); order.append(entry); return OptionalInt.of(entry.value);
        }
        public void put(int key, int value) {
            if (capacity == 0) return; Entry existing = entries.get(key);
            if (existing != null) { existing.value = value; Bucket.unlink(existing); order.append(existing); return; }
            if (entries.size() == capacity) entries.remove(order.removeOldest().key);
            Entry entry = new Entry(key, value); entries.put(key, entry); order.append(entry);
        }
        public int size() { return entries.size(); }
        public List<Integer> leastToMostRecent() { return order.keys(entries.size()); }
    }
    public static final class Lfu {
        private final int capacity; private final Map<Integer,Entry> entries = new HashMap<>(); private final Map<Long,Bucket> buckets = new HashMap<>(); private long minimumFrequency;
        public Lfu(int capacity) { if (capacity < 0) throw new IllegalArgumentException(); this.capacity = capacity; }
        private void touch(Entry entry) {
            long nextFrequency = Math.incrementExact(entry.frequency); Bucket old = buckets.get(entry.frequency); Bucket.unlink(entry);
            if (old.isEmpty()) { buckets.remove(entry.frequency); if (minimumFrequency == entry.frequency) minimumFrequency = nextFrequency; }
            entry.frequency = nextFrequency; buckets.computeIfAbsent(nextFrequency, ignored -> new Bucket()).append(entry);
        }
        public OptionalInt get(int key) {
            Entry entry = entries.get(key); if (entry == null) return OptionalInt.empty(); touch(entry); return OptionalInt.of(entry.value);
        }
        /** An update to an existing key counts as an access. */
        public void put(int key, int value) {
            if (capacity == 0) return; Entry existing = entries.get(key);
            if (existing != null) { touch(existing); existing.value = value; return; }
            if (entries.size() == capacity) {
                Bucket oldest = buckets.get(minimumFrequency); Entry removed = oldest.removeOldest(); entries.remove(removed.key);
                if (oldest.isEmpty()) buckets.remove(minimumFrequency);
            }
            Entry entry = new Entry(key, value); entries.put(key, entry); buckets.computeIfAbsent(1L, ignored -> new Bucket()).append(entry); minimumFrequency = 1;
        }
        public int size() { return entries.size(); }
        /** O(n) diagnostic; verifies bucket membership, recency links and minimum invariant. */
        public Map<Integer,Long> frequencies() {
            Map<Integer,Long> result = new HashMap<>(); long minimum = Long.MAX_VALUE;
            for (var bucket : buckets.entrySet()) {
                List<Integer> keys = bucket.getValue().keys(entries.size()); if (keys.isEmpty()) throw new IllegalStateException("empty stored bucket");
                minimum = Math.min(minimum, bucket.getKey());
                for (int key : keys) {
                    Entry entry = entries.get(key);
                    if (entry == null || entry.frequency != bucket.getKey() || result.put(key, entry.frequency) != null) throw new IllegalStateException("bad membership");
                }
            }
            if (result.size() != entries.size() || !entries.isEmpty() && minimum != minimumFrequency) throw new IllegalStateException("wrong minimum/size");
            return Map.copyOf(result);
        }
    }
    public static void main(String[] args) {
        Lru lru = new Lru(2); lru.put(1, 10); lru.put(2, 20); lru.get(1); lru.put(3, 30); System.out.println(lru.leastToMostRecent());
        Lfu lfu = new Lfu(2); lfu.put(1, 10); lfu.put(2, 20); lfu.get(1); lfu.put(3, 30); System.out.println(lfu.frequencies());
    }
}
