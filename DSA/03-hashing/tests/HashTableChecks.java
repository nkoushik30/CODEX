import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.OptionalInt;
import java.util.Random;
import java.util.Set;

public final class HashTableChecks {
    private static int checks;
    private HashTableChecks() { }
    private static void equal(Object actual, Object expected) {
        checks++; if (!actual.equals(expected)) throw new AssertionError(actual + " != " + expected);
    }
    private static OptionalInt optional(Integer value) { return value == null ? OptionalInt.empty() : OptionalInt.of(value); }
    private static void exercise(HashTables.IntMap table, long seed) {
        Map<Integer,Integer> expected = new HashMap<>(); Random random = new Random(seed);
        for (int operation = 0; operation < 6000; operation++) {
            int key = switch (random.nextInt(10)) { case 0 -> Integer.MIN_VALUE; case 1 -> Integer.MAX_VALUE; default -> (random.nextInt(80) - 40) * 4096; };
            int value = random.nextInt();
            switch (random.nextInt(3)) {
                case 0 -> equal(table.put(key, value), optional(expected.put(key, value)));
                case 1 -> equal(table.remove(key), optional(expected.remove(key)));
                default -> equal(table.get(key), optional(expected.get(key)));
            }
            equal(table.size(), expected.size());
            for (var entry : expected.entrySet()) equal(table.get(entry.getKey()), OptionalInt.of(entry.getValue()));
        }
        for (int key : Set.copyOf(expected.keySet())) equal(table.remove(key), optional(expected.remove(key)));
        equal(table.size(), 0);
        equal(table.put(Integer.MIN_VALUE, Integer.MIN_VALUE), OptionalInt.empty());
        equal(table.get(Integer.MIN_VALUE), OptionalInt.of(Integer.MIN_VALUE));
        equal(table.put(Integer.MIN_VALUE, 0), OptionalInt.of(Integer.MIN_VALUE));
    }
    public static void main(String[] args) {
        exercise(new HashTables.Chaining(4), 7301);
        for (HashTables.Probing strategy : HashTables.Probing.values()) {
            exercise(new HashTables.OpenAddressed(4, strategy), 7301);
            HashTables.OpenAddressed table = new HashTables.OpenAddressed(8, strategy);
            table.put(0, 10); table.put(8, 20); table.remove(0);
            equal(table.get(8), OptionalInt.of(20)); // Deletion cannot break a displaced key's search.
            equal(table.put(8, 21), OptionalInt.of(20)); // Tombstone before existing key must not create a duplicate.
            equal(table.size(), 1); table.put(16, 30); equal(table.get(16), OptionalInt.of(30));
        }
        for (int capacity = 4; capacity <= 512; capacity *= 2) {
            Set<Integer> visited = new HashSet<>(); int slot = 0;
            for (int probe = 0; probe < capacity; probe++) { visited.add(slot); slot = (slot + probe + 1) % capacity; }
            equal(visited.size(), capacity);
            for (int step = 1; step < capacity; step += 2) {
                visited.clear();
                for (int probe = 0; probe < capacity; probe++) visited.add(probe * step % capacity);
                equal(visited.size(), capacity);
            }
        }
        try { new HashTables.Chaining(0); throw new AssertionError(); }
        catch (IllegalArgumentException expected) { checks++; }
        System.out.println("Hash table differential / probe coverage checks passed: " + checks);
    }
}
