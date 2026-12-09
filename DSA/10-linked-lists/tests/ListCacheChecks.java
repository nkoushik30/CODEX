import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.OptionalInt;
import java.util.Random;

public final class ListCacheChecks {
    private static int checks;
    private ListCacheChecks() { }
    private static void equal(Object actual, Object expected) { checks++; if (!actual.equals(expected)) throw new AssertionError(actual + " != " + expected); }
    private static final class ModelEntry {
        private int value; private long frequency, lastUse;
        private ModelEntry(int value, long time) { this.value = value; frequency = 1; lastUse = time; }
    }
    private static OptionalInt optional(Integer value) { return value == null ? OptionalInt.empty() : OptionalInt.of(value); }
    private static OptionalInt modelGet(Map<Integer,ModelEntry> entries, int key, long time) {
        ModelEntry entry = entries.get(key); if (entry == null) return OptionalInt.empty(); entry.frequency++; entry.lastUse = time; return OptionalInt.of(entry.value);
    }
    private static void modelPut(Map<Integer,ModelEntry> entries, int capacity, int key, int value, long time) {
        if (capacity == 0) return; ModelEntry existing = entries.get(key);
        if (existing != null) { existing.value = value; existing.frequency++; existing.lastUse = time; return; }
        if (entries.size() == capacity) {
            Integer victim = null;
            for (var candidate : entries.entrySet()) if (victim == null || candidate.getValue().frequency < entries.get(victim).frequency || candidate.getValue().frequency == entries.get(victim).frequency && candidate.getValue().lastUse < entries.get(victim).lastUse) victim = candidate.getKey();
            entries.remove(victim);
        }
        entries.put(key, new ModelEntry(value, time));
    }
    private static Map<Integer,Long> frequencies(Map<Integer,ModelEntry> entries) {
        Map<Integer,Long> result = new HashMap<>(); entries.forEach((key, entry) -> result.put(key, entry.frequency)); return result;
    }
    public static void main(String[] args) {
        Random random = new Random(8004);
        for (int capacity = 0; capacity <= 6; capacity++) {
            ListCaches.Lru lru = new ListCaches.Lru(capacity); ListCaches.Lfu lfu = new ListCaches.Lfu(capacity);
            Map<Integer,Integer> values = new HashMap<>(); List<Integer> recency = new ArrayList<>(); Map<Integer,ModelEntry> model = new HashMap<>(); long time = 0;
            for (int operation = 0; operation < 4000; operation++) {
                int key = random.nextInt(12) - 2, value = random.nextInt(); time++;
                if (random.nextBoolean()) {
                    equal(lru.get(key), optional(values.get(key))); if (values.containsKey(key)) { recency.remove(Integer.valueOf(key)); recency.add(key); }
                    equal(lfu.get(key), modelGet(model, key, time));
                } else {
                    lru.put(key, value); lfu.put(key, value); modelPut(model, capacity, key, value, time);
                    if (capacity > 0) {
                        values.put(key, value); recency.remove(Integer.valueOf(key)); recency.add(key);
                        if (recency.size() > capacity) values.remove(recency.remove(0));
                    }
                }
                equal(lru.leastToMostRecent(), recency); equal(lru.size(), values.size()); equal(lfu.frequencies(), frequencies(model)); equal(lfu.size(), model.size());
            }
            for (int key = -2; key < 10; key++) {
                equal(lru.get(key), optional(values.get(key))); if (values.containsKey(key)) { recency.remove(Integer.valueOf(key)); recency.add(key); }
                equal(lru.leastToMostRecent(), recency); equal(lfu.get(key), modelGet(model, key, ++time)); equal(lfu.frequencies(), frequencies(model));
            }
        }
        ListCaches.Lfu tie = new ListCaches.Lfu(2); tie.put(1, -1); tie.put(2, Integer.MIN_VALUE); tie.put(3, 3);
        equal(tie.get(1), OptionalInt.empty()); equal(tie.get(2), OptionalInt.of(Integer.MIN_VALUE)); equal(tie.get(3), OptionalInt.of(3));
        tie.put(4, 4); equal(tie.get(2), OptionalInt.empty()); // Both2/3 had frequency2;2 was less recent.
        ListCaches.Lru one = new ListCaches.Lru(1); one.put(0, -1); equal(one.get(0), OptionalInt.of(-1)); one.put(1, 2); equal(one.get(0), OptionalInt.empty());
        try { new ListCaches.Lru(-1); throw new AssertionError(); } catch (IllegalArgumentException expected) { checks++; }
        try { new ListCaches.Lfu(-1); throw new AssertionError(); } catch (IllegalArgumentException expected) { checks++; }
        System.out.println("Manual LRU/LFU independent timestamp / recency-model checks passed: " + checks);
    }
}
