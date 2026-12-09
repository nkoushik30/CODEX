import java.util.ArrayDeque;
import java.util.OptionalInt;

public final class QueueStructures {
    private QueueStructures() { }
    /** Deliberately simple fixed array queue: dequeue shifts remaining elements. */
    public static final class Linear {
        private final int[] data;
        private int size;
        public Linear(int capacity) { if (capacity < 0) throw new IllegalArgumentException(); data = new int[capacity]; }
        public int size() { return size; }
        public boolean offer(int value) { if (size == data.length) return false; data[size++] = value; return true; }
        public OptionalInt peek() { return size == 0 ? OptionalInt.empty() : OptionalInt.of(data[0]); }
        public OptionalInt poll() {
            if (size == 0) return OptionalInt.empty();
            int value = data[0]; size--; System.arraycopy(data, 1, data, 0, size); return OptionalInt.of(value);
        }
    }
    private static final class Link {
        private final int value;
        private Link next;
        private Link(int value) { this.value = value; }
    }
    public static final class Linked {
        private Link head, tail;
        private int size;
        public int size() { return size; }
        public void offer(int value) {
            int nextSize = Math.incrementExact(size); Link node = new Link(value);
            if (tail == null) head = node; else tail.next = node;
            tail = node; size = nextSize;
        }
        public OptionalInt peek() { return head == null ? OptionalInt.empty() : OptionalInt.of(head.value); }
        public OptionalInt poll() {
            if (head == null) return OptionalInt.empty();
            int value = head.value; head = head.next; if (head == null) tail = null; size--; return OptionalInt.of(value);
        }
    }
    /** Fixed circular deque; explicit size distinguishes full from empty. */
    public static final class RingDeque {
        private final int[] data;
        private int head, size;
        public RingDeque(int capacity) { if (capacity < 0) throw new IllegalArgumentException(); data = new int[capacity]; }
        public int size() { return size; }
        public int capacity() { return data.length; }
        private int index(int offset) { return (int) (((long) head + offset) % data.length); }
        public boolean offerLast(int value) {
            if (size == data.length) return false;
            data[index(size)] = value; size++; return true;
        }
        public boolean offerFirst(int value) {
            if (size == data.length) return false;
            head = head == 0 ? data.length - 1 : head - 1;
            data[head] = value; size++; return true;
        }
        public OptionalInt peekFirst() { return size == 0 ? OptionalInt.empty() : OptionalInt.of(data[head]); }
        public OptionalInt peekLast() { return size == 0 ? OptionalInt.empty() : OptionalInt.of(data[index(size - 1)]); }
        public OptionalInt pollFirst() {
            if (size == 0) return OptionalInt.empty();
            int value = data[head]; head = index(1); size--; return OptionalInt.of(value);
        }
        public OptionalInt pollLast() {
            if (size == 0) return OptionalInt.empty();
            int value = data[index(size - 1)]; size--; return OptionalInt.of(value);
        }
    }
    public static final class TwoStackQueue {
        private final ArrayDeque<Integer> incoming = new ArrayDeque<>(), outgoing = new ArrayDeque<>();
        public int size() { return Math.addExact(incoming.size(), outgoing.size()); }
        public void offer(int value) { incoming.push(value); }
        private void prepare() { if (outgoing.isEmpty()) while (!incoming.isEmpty()) outgoing.push(incoming.pop()); }
        public OptionalInt peek() { prepare(); return outgoing.isEmpty() ? OptionalInt.empty() : OptionalInt.of(outgoing.peek()); }
        public OptionalInt poll() { prepare(); return outgoing.isEmpty() ? OptionalInt.empty() : OptionalInt.of(outgoing.pop()); }
    }
    public static final class OneQueueStack {
        private final ArrayDeque<Integer> queue = new ArrayDeque<>();
        public int size() { return queue.size(); }
        public void push(int value) {
            int oldSize = queue.size(); queue.addLast(value);
            for (int i = 0; i < oldSize; i++) queue.addLast(queue.removeFirst());
        }
        public OptionalInt peek() { return queue.isEmpty() ? OptionalInt.empty() : OptionalInt.of(queue.peekFirst()); }
        public OptionalInt pop() { return queue.isEmpty() ? OptionalInt.empty() : OptionalInt.of(queue.removeFirst()); }
    }
    public static void main(String[] args) {
        RingDeque ring = new RingDeque(3); ring.offerLast(1); ring.offerLast(2); ring.pollFirst(); ring.offerLast(3); ring.offerLast(4);
        System.out.println("ring " + ring.pollFirst() + " " + ring.pollFirst() + " " + ring.pollFirst());
        TwoStackQueue queue = new TwoStackQueue(); queue.offer(1); queue.offer(2); queue.poll(); queue.offer(3);
        System.out.println("two stacks " + queue.poll() + " " + queue.poll());
    }
}
