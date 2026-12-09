import java.util.*;
public final class MyCircularDeque {
    private final RingDeque data;
    public MyCircularDeque(int k) {data=new RingDeque(k);}
    public boolean insertFront(int value) {return data.offerFirst(value);}
    public boolean insertLast(int value) {return data.offerLast(value);}
    public boolean deleteFront() {return data.pollFirst().isPresent();}
    public boolean deleteLast() {return data.pollLast().isPresent();}
    public int getFront() {return data.peekFirst().orElse(-1);}
    public int getRear() {return data.peekLast().orElse(-1);}
    public boolean isEmpty() {return data.size()==0;}
    public boolean isFull() {return data.size()==data.capacity();}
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
}
