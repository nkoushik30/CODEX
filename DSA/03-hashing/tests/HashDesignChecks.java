import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.OptionalInt;
import java.util.Random;
import java.util.Set;
import java.util.TreeMap;

public final class HashDesignChecks {
    private static int checks;
    private HashDesignChecks() { }
    private static void equal(Object actual, Object expected) {
        checks++; if (!actual.equals(expected)) throw new AssertionError(actual + " != " + expected);
    }
    private record CollisionKey(int value) { @Override public int hashCode() { return 0; } }
    public static void main(String[] args) {
        equal(new HashDesign.Cell(2, 3).equals(new HashDesign.Cell(2, 3)), true);
        equal(new HashDesign.Cell(2, 3).hashCode(), new HashDesign.Cell(2, 3).hashCode());
        Map<CollisionKey,Integer> collisionMap = new HashMap<>();
        for (int i = 0; i < 100; i++) collisionMap.put(new CollisionKey(i), i);
        for (int i = 0; i < 100; i++) equal(collisionMap.get(new CollisionKey(i)), i);
        Map<String,Integer> nullable = new HashMap<>(); nullable.put(null, null);
        equal(nullable.containsKey(null), true); equal(nullable.get(null) == null, true); equal(nullable.containsKey("absent"), false);
        LinkedHashMap<Integer,String> ordered = new LinkedHashMap<>(); ordered.put(3, "a"); ordered.put(1, "b"); ordered.put(3, "c");
        equal(new ArrayList<>(ordered.keySet()), List.of(3, 1)); ordered.remove(3); ordered.put(3, "d");
        equal(new ArrayList<>(ordered.keySet()), List.of(1, 3));
        equal(new ArrayList<>(new LinkedHashSet<>(List.of(3, 1, 3, 2))), List.of(3, 1, 2));
        TreeMap<Integer,String> sorted = new TreeMap<>(ordered); equal(new ArrayList<>(sorted.keySet()), List.of(1, 3));
        equal(sorted.floorKey(2), 1);
        TreeMap<String,Integer> lengthOrder = new TreeMap<>(java.util.Comparator.comparingInt(String::length));
        lengthOrder.put("ab", 1); lengthOrder.put("cd", 2); equal(lengthOrder.size(), 1);
        Random random = new Random(7303);
        for (int capacity = 0; capacity <= 5; capacity++) {
            HashDesign.LruCache cache = new HashDesign.LruCache(capacity);
            Map<Integer,Integer> reference = new HashMap<>(); List<Integer> recency = new ArrayList<>();
            for (int i = 0; i < 2000; i++) {
                int key = random.nextInt(10), value = random.nextInt();
                if (random.nextBoolean()) {
                    Integer expected = reference.get(key);
                    equal(cache.get(key), expected == null ? OptionalInt.empty() : OptionalInt.of(expected));
                    if (expected != null) { recency.remove(Integer.valueOf(key)); recency.add(key); }
                } else {
                    cache.put(key, value); reference.put(key, value); recency.remove(Integer.valueOf(key)); recency.add(key);
                    if (recency.size() > capacity) reference.remove(recency.remove(0));
                }
                equal(cache.leastToMostRecent(), recency);
            }
        }
        HashDesign.RandomizedSet set = new HashDesign.RandomizedSet(42); Set<Integer> reference = new HashSet<>();
        for (int i = 0; i < 6000; i++) {
            int value = random.nextInt(50) - 25;
            if (random.nextBoolean()) equal(set.insert(value), reference.add(value)); else equal(set.remove(value), reference.remove(value));
            equal(set.size(), reference.size()); equal(new HashSet<>(set.snapshot()), reference);
            OptionalInt selected = set.randomValue(); equal(selected.isEmpty(), reference.isEmpty());
            if (selected.isPresent()) equal(reference.contains(selected.getAsInt()), true);
        }
        try { new HashDesign.LruCache(-1); throw new AssertionError(); }
        catch (IllegalArgumentException expected) { checks++; }
        System.out.println("Hash collection / design model checks passed: " + checks);
    }
}
