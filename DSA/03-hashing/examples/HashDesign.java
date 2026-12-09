import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.OptionalInt;
import java.util.Random;
import java.util.TreeMap;

/** Immutable record keys, explicit iteration semantics and two small hash-based designs. */
public final class HashDesign {
    private HashDesign() { }
    public record Cell(int row, int column) { }
    /** Single-threaded bounded LRU; OptionalInt distinguishes absence from every valid int value. */
    public static final class LruCache {
        private final int capacity;
        private final LinkedHashMap<Integer,Integer> entries = new LinkedHashMap<>(16, .75f, true);
        public LruCache(int capacity) {
            if (capacity < 0) throw new IllegalArgumentException("negative cache capacity"); this.capacity = capacity;
        }
        public OptionalInt get(int key) { Integer value = entries.get(key); return value == null ? OptionalInt.empty() : OptionalInt.of(value); }
        public void put(int key, int value) {
            entries.put(key, value);
            if (entries.size() > capacity) { var oldest = entries.keySet().iterator(); oldest.next(); oldest.remove(); }
        }
        public List<Integer> leastToMostRecent() { return List.copyOf(entries.keySet()); }
    }
    /** Array+index map for expected-O(1) insert/delete and uniform seeded random retrieval. */
    public static final class RandomizedSet {
        private final List<Integer> values = new ArrayList<>();
        private final Map<Integer,Integer> index = new HashMap<>();
        private final Random random;
        public RandomizedSet(long seed) { random = new Random(seed); }
        public boolean insert(int value) {
            if (index.containsKey(value)) return false;
            index.put(value, values.size()); values.add(value); return true;
        }
        public boolean remove(int value) {
            Integer position = index.remove(value); if (position == null) return false;
            int last = values.remove(values.size() - 1);
            if (position < values.size()) { values.set(position, last); index.put(last, position); }
            return true;
        }
        public OptionalInt randomValue() {
            return values.isEmpty() ? OptionalInt.empty() : OptionalInt.of(values.get(random.nextInt(values.size())));
        }
        public int size() { return values.size(); }
        public List<Integer> snapshot() { return List.copyOf(values); }
    }
    public static void main(String[] args) {
        Map<Cell,String> labels = new HashMap<>(); labels.put(new Cell(2, 3), "A");
        System.out.println(labels.get(new Cell(2, 3)));
        LinkedHashSet<Integer> insertionOrder = new LinkedHashSet<>(List.of(3, 1, 3, 2));
        System.out.println(insertionOrder); System.out.println(new TreeMap<>(Map.of(3, "c", 1, "a", 2, "b")).keySet());
        LruCache cache = new LruCache(2); cache.put(1, 10); cache.put(2, 20); cache.get(1); cache.put(3, 30);
        System.out.println(cache.leastToMostRecent());
        RandomizedSet set = new RandomizedSet(42); set.insert(7); set.insert(9); set.remove(7);
        System.out.println(set.randomValue());
    }
}
