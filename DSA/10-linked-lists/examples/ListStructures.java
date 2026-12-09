import java.util.ArrayList;
import java.util.List;
import java.util.OptionalInt;

/** Encapsulated list structures; diagnostic snapshots cost linear time/output space. */
public final class ListStructures {
    private ListStructures() { }
    private static final class SinglyNode {
        private final int value; private SinglyNode next;
        private SinglyNode(int value) { this.value = value; }
    }
    public static final class Singly {
        private final SinglyNode dummy = new SinglyNode(0); private SinglyNode tail = dummy; private int size;
        public int size() { return size; }
        public OptionalInt get(int index) {
            if (index < 0 || index >= size) return OptionalInt.empty(); SinglyNode node = dummy.next;
            for (int i = 0; i < index; i++) node = node.next; return OptionalInt.of(node.value);
        }
        public void append(int value) { insert(size, value); }
        public void insert(int index, int value) {
            if (index < 0 || index > size) throw new IndexOutOfBoundsException(); int nextSize = Math.addExact(size, 1);
            SinglyNode previous = index == size ? tail : dummy;
            if (index != size) for (int i = 0; i < index; i++) previous = previous.next;
            SinglyNode node = new SinglyNode(value); node.next = previous.next; previous.next = node; if (previous == tail) tail = node; size = nextSize;
        }
        public int remove(int index) {
            java.util.Objects.checkIndex(index, size); SinglyNode previous = dummy;
            for (int i = 0; i < index; i++) previous = previous.next;
            SinglyNode removed = previous.next; previous.next = removed.next; if (removed == tail) tail = previous; removed.next = null; size--; return removed.value;
        }
        public List<Integer> values() {
            List<Integer> result = new ArrayList<>(); SinglyNode node = dummy.next, last = dummy;
            for (int i = 0; i < size; i++) { if (node == null) throw new IllegalStateException("short chain"); result.add(node.value); last = node; node = node.next; }
            if (node != null || last != tail || tail.next != null) throw new IllegalStateException("invalid size/tail"); return List.copyOf(result);
        }
    }
    private static final class DoublyNode {
        private final int value; private DoublyNode previous, next;
        private DoublyNode(int value) { this.value = value; }
    }
    public static final class Doubly {
        private final DoublyNode first = new DoublyNode(0), last = new DoublyNode(0); private int size;
        public Doubly() { first.next = last; last.previous = first; }
        public int size() { return size; }
        private DoublyNode at(int index) {
            java.util.Objects.checkIndex(index, size);
            if (index < size / 2) { DoublyNode node = first.next; for (int i = 0; i < index; i++) node = node.next; return node; }
            DoublyNode node = last.previous; for (int i = size - 1; i > index; i--) node = node.previous; return node;
        }
        public OptionalInt get(int index) { return index < 0 || index >= size ? OptionalInt.empty() : OptionalInt.of(at(index).value); }
        public void insert(int index, int value) {
            if (index < 0 || index > size) throw new IndexOutOfBoundsException(); int nextSize = Math.addExact(size, 1);
            DoublyNode after = index == size ? last : at(index), before = after.previous, node = new DoublyNode(value);
            node.previous = before; node.next = after; before.next = node; after.previous = node; size = nextSize;
        }
        public int remove(int index) {
            DoublyNode node = at(index); node.previous.next = node.next; node.next.previous = node.previous; node.previous = null; node.next = null; size--; return node.value;
        }
        public boolean linksValid() {
            if (first.previous != null || last.next != null) return false; DoublyNode node = first;
            for (long seen = 0; seen <= size; seen++) { if (node.next == null || node.next.previous != node) return false; node = node.next; if (node == last) return seen == size; }
            return false;
        }
        public List<Integer> forward() {
            List<Integer> values = new ArrayList<>(); DoublyNode node = first.next;
            for (int i = 0; i < size; i++) { if (node == null || node == last) throw new IllegalStateException(); values.add(node.value); node = node.next; }
            if (node != last) throw new IllegalStateException(); return List.copyOf(values);
        }
        public List<Integer> backward() {
            List<Integer> values = new ArrayList<>(); DoublyNode node = last.previous;
            for (int i = 0; i < size; i++) { if (node == null || node == first) throw new IllegalStateException(); values.add(node.value); node = node.previous; }
            if (node != first) throw new IllegalStateException(); return List.copyOf(values);
        }
    }
    public static final class Circular {
        private SinglyNode tail; private int size;
        public int size() { return size; }
        public void append(int value) {
            int nextSize = Math.addExact(size, 1); SinglyNode node = new SinglyNode(value);
            if (tail == null) node.next = node; else { node.next = tail.next; tail.next = node; }
            tail = node; size = nextSize;
        }
        public OptionalInt removeFirst() {
            if (tail == null) return OptionalInt.empty(); SinglyNode head = tail.next;
            if (head == tail) tail = null; else tail.next = head.next;
            head.next = null; size--; return OptionalInt.of(head.value);
        }
        /** Move first items to the end; negative amounts rotate in the opposite direction. */
        public void rotateForward(long amount) {
            if (tail == null) return;
            long steps = Math.floorMod(amount, (long) size); for (long i = 0; i < steps; i++) tail = tail.next;
        }
        public List<Integer> values() {
            if (size == 0) { if (tail != null) throw new IllegalStateException(); return List.of(); }
            if (tail == null || tail.next == null) throw new IllegalStateException(); SinglyNode node = tail.next; List<Integer> values = new ArrayList<>();
            for (int i = 0; i < size; i++) {
                if (node == null || i > 0 && node == tail.next || i + 1 == size && node != tail) throw new IllegalStateException("wrong cycle length/tail");
                values.add(node.value); node = node.next;
            }
            if (node != tail.next) throw new IllegalStateException("wrong cycle length"); return List.copyOf(values);
        }
    }
    public static void main(String[] args) {
        Singly singly = new Singly(); singly.append(2); singly.insert(0, 1); singly.append(3); singly.remove(1); System.out.println(singly.values());
        Doubly doubly = new Doubly(); doubly.insert(0, 1); doubly.insert(1, 2); doubly.insert(1, 3); System.out.println(doubly.forward() + "/" + doubly.backward());
        Circular circular = new Circular(); circular.append(1); circular.append(2); circular.append(3); circular.rotateForward(1); System.out.println(circular.values());
    }
}
