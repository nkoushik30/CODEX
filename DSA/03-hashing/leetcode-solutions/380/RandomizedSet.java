import java.util.*;
public final class RandomizedSet {
        private final List<Integer> values = new ArrayList<>();
        private final Map<Integer,Integer> index = new HashMap<>();
        private final Random random;
        public RandomizedSet() { random = new Random(); }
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
    public int getRandom() { return randomValue().orElseThrow(java.util.NoSuchElementException::new); }
}
