import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.OptionalInt;
import java.util.Random;

public final class ListStructureChecks {
    private static int checks;
    private ListStructureChecks() { }
    private static void equal(Object actual, Object expected) { checks++; if (!actual.equals(expected)) throw new AssertionError(actual + " != " + expected); }
    public static void main(String[] args) {
        Random random = new Random(8002); ListStructures.Singly singly = new ListStructures.Singly(); ListStructures.Doubly doubly = new ListStructures.Doubly(); List<Integer> reference = new ArrayList<>();
        for (int operation = 0; operation < 4000; operation++) {
            if (reference.isEmpty() || random.nextBoolean()) {
                int index = random.nextInt(reference.size() + 1), value = random.nextInt(); singly.insert(index, value); doubly.insert(index, value); reference.add(index, value);
            } else {
                int index = random.nextInt(reference.size()), expected = reference.remove(index); equal(singly.remove(index), expected); equal(doubly.remove(index), expected);
            }
            int query = random.nextInt(reference.size() + 2) - 1;
            OptionalInt expectedQuery = query < 0 || query >= reference.size() ? OptionalInt.empty() : OptionalInt.of(reference.get(query));
            equal(singly.get(query), expectedQuery); equal(doubly.get(query), expectedQuery);
            equal(singly.values(), reference); equal(doubly.forward(), reference); equal(singly.size(), reference.size()); equal(doubly.size(), reference.size()); equal(doubly.linksValid(), true);
            List<Integer> backward = new ArrayList<>(reference); Collections.reverse(backward); equal(doubly.backward(), backward);
        }
        ListStructures.Circular circle = new ListStructures.Circular(); reference = new ArrayList<>();
        for (int operation = 0; operation < 4000; operation++) {
            switch (random.nextInt(3)) {
                case 0 -> { int value = random.nextInt(); circle.append(value); reference.add(value); }
                case 1 -> { OptionalInt expected = reference.isEmpty() ? OptionalInt.empty() : OptionalInt.of(reference.remove(0)); equal(circle.removeFirst(), expected); }
                default -> { long amount = random.nextLong(); circle.rotateForward(amount); if (!reference.isEmpty()) Collections.rotate(reference, -(int) Math.floorMod(amount, (long) reference.size())); }
            }
            equal(circle.values(), reference); equal(circle.size(), reference.size());
        }
        while (!reference.isEmpty()) { equal(circle.removeFirst(), OptionalInt.of(reference.remove(0))); equal(circle.values(), reference); }
        equal(circle.removeFirst(), OptionalInt.empty()); circle.rotateForward(Long.MIN_VALUE); equal(circle.values(), List.of());
        int size = singly.size(); List<Integer> before = singly.values();
        try { singly.insert(-1, 0); throw new AssertionError(); } catch (IndexOutOfBoundsException expected) { checks++; }
        equal(singly.values(), before); equal(singly.size(), size);
        try { doubly.remove(doubly.size()); throw new AssertionError(); } catch (IndexOutOfBoundsException expected) { checks++; }
        equal(doubly.linksValid(), true);
        System.out.println("Singly / doubly / circular reference-model checks passed: " + checks);
    }
}
