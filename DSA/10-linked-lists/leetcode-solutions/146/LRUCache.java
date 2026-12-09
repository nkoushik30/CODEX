import java.util.*;
public final class LRUCache {
    private final Lru data;
    public LRUCache(int capacity) {data=new Lru(capacity);}
    public int get(int key) {return data.get(key).orElse(-1);}
    public void put(int key,int value) {data.put(key,value);}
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
}
