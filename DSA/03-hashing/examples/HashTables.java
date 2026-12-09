import java.util.OptionalInt;

/** Educational int-to-int tables; every int key/value is valid, absence is OptionalInt. */
public final class HashTables {
    private HashTables() { }
    public interface IntMap {
        OptionalInt get(int key);
        OptionalInt put(int key, int value);
        OptionalInt remove(int key);
        int size();
    }
    private static int spread(int key) { return key ^ (key >>> 16); }
    private static int capacity(int requested) {
        if (requested < 1 || requested > 1 << 29) throw new IllegalArgumentException("capacity out of teaching range");
        int size = 4; while (size < requested) size *= 2; return size;
    }
    private static int doubled(int current) {
        if (current >= 1 << 29) throw new IllegalStateException("table capacity limit");
        return current * 2;
    }
    public static final class Chaining implements IntMap {
        private static final class Node {
            private final int key; private int value; private Node next;
            private Node(int key, int value, Node next) { this.key = key; this.value = value; this.next = next; }
        }
        private Node[] buckets; private int size;
        public Chaining(int initialCapacity) { buckets = new Node[HashTables.capacity(initialCapacity)]; }
        public int size() { return size; }
        public int capacity() { return buckets.length; }
        public OptionalInt get(int key) {
            for (Node node = buckets[spread(key) & (buckets.length - 1)]; node != null; node = node.next)
                if (node.key == key) return OptionalInt.of(node.value);
            return OptionalInt.empty();
        }
        public OptionalInt put(int key, int value) {
            int index = spread(key) & (buckets.length - 1);
            for (Node node = buckets[index]; node != null; node = node.next) if (node.key == key) {
                int old = node.value; node.value = value; return OptionalInt.of(old);
            }
            if (size + 1 > buckets.length - buckets.length / 4) { rehash(doubled(buckets.length)); index = spread(key) & (buckets.length - 1); }
            buckets[index] = new Node(key, value, buckets[index]); size++; return OptionalInt.empty();
        }
        private void rehash(int newCapacity) {
            Node[] old = buckets; buckets = new Node[newCapacity];
            for (Node head : old) while (head != null) {
                Node next = head.next; int index = spread(head.key) & (newCapacity - 1);
                head.next = buckets[index]; buckets[index] = head; head = next;
            }
        }
        public OptionalInt remove(int key) {
            int index = spread(key) & (buckets.length - 1); Node previous = null;
            for (Node node = buckets[index]; node != null; node = node.next) {
                if (node.key == key) {
                    if (previous == null) buckets[index] = node.next; else previous.next = node.next;
                    size--; return OptionalInt.of(node.value);
                }
                previous = node;
            }
            return OptionalInt.empty();
        }
    }
    public enum Probing { LINEAR, QUADRATIC_TRIANGULAR, DOUBLE_HASH }
    public static final class OpenAddressed implements IntMap {
        private int[] keys, values; private byte[] state; // 0 never used, 1 live, 2 tombstone
        private int size, used; private final Probing strategy;
        public OpenAddressed(int initialCapacity, Probing strategy) {
            this.strategy = java.util.Objects.requireNonNull(strategy); allocate(HashTables.capacity(initialCapacity));
        }
        private void allocate(int length) { keys = new int[length]; values = new int[length]; state = new byte[length]; size = 0; used = 0; }
        public int size() { return size; }
        public int capacity() { return keys.length; }
        public int occupiedIncludingTombstones() { return used; }
        private int step(int key) { return ((Integer.rotateRight(spread(key), 16) | 1) & (keys.length - 1)); }
        private int next(int index, int visited, int doubleStep) {
            int increment = switch (strategy) { case LINEAR -> 1; case QUADRATIC_TRIANGULAR -> visited + 1; case DOUBLE_HASH -> doubleStep; };
            return (index + increment) & (keys.length - 1);
        }
        private int find(int key) {
            int index = spread(key) & (keys.length - 1), doubleStep = step(key);
            for (int visited = 0; visited < keys.length; visited++) {
                if (state[index] == 0) return -1;
                if (state[index] == 1 && keys[index] == key) return index;
                index = next(index, visited, doubleStep);
            }
            return -1;
        }
        public OptionalInt get(int key) { int index = find(key); return index < 0 ? OptionalInt.empty() : OptionalInt.of(values[index]); }
        public OptionalInt put(int key, int value) {
            int existing = find(key);
            if (existing >= 0) { int old = values[existing]; values[existing] = value; return OptionalInt.of(old); }
            // Separate live/used thresholds leave slack, avoiding a cleanup on every delete/insert near capacity.
            if (size + 1 > keys.length / 2) rehash(doubled(keys.length));
            else if (used + 1 > keys.length - keys.length / 4) rehash(keys.length);
            insertAbsent(key, value); return OptionalInt.empty();
        }
        private void insertAbsent(int key, int value) {
            int index = spread(key) & (keys.length - 1), doubleStep = step(key), deleted = -1;
            for (int visited = 0; visited < keys.length; visited++) {
                if (state[index] == 2 && deleted < 0) deleted = index;
                if (state[index] == 0) {
                    int destination = deleted < 0 ? index : deleted;
                    if (state[destination] == 0) used++;
                    state[destination] = 1; keys[destination] = key; values[destination] = value; size++; return;
                }
                index = next(index, visited, doubleStep);
            }
            if (deleted >= 0) { state[deleted] = 1; keys[deleted] = key; values[deleted] = value; size++; return; }
            throw new IllegalStateException("no reachable insertion slot");
        }
        private void rehash(int length) {
            int[] oldKeys = keys, oldValues = values; byte[] oldState = state; allocate(length);
            for (int i = 0; i < oldKeys.length; i++) if (oldState[i] == 1) insertAbsent(oldKeys[i], oldValues[i]);
        }
        public OptionalInt remove(int key) {
            int index = find(key); if (index < 0) return OptionalInt.empty();
            state[index] = 2; size--; return OptionalInt.of(values[index]);
        }
    }
    public static void main(String[] args) {
        IntMap chain = new Chaining(4); chain.put(0, 10); chain.put(4, 20); chain.remove(0);
        System.out.println(chain.get(4));
        for (Probing strategy : Probing.values()) {
            OpenAddressed table = new OpenAddressed(8, strategy);
            table.put(0, 10); table.put(8, 20); table.remove(0); table.put(16, 30);
            System.out.println(strategy + ": " + table.get(8) + "/" + table.get(16) + "; size=" + table.size());
        }
    }
}
