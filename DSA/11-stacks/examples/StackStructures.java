import java.util.ArrayDeque;
import java.util.NoSuchElementException;
import java.util.OptionalInt;

/** Single-threaded teaching stacks. No sentinel int is reserved for absence. */
public final class StackStructures {
    private StackStructures() { }
    public static final class Fixed {
        private final int[] data;
        private int size;
        public Fixed(int capacity) {
            if (capacity < 0) throw new IllegalArgumentException("negative capacity");
            data = new int[capacity];
        }
        public int size() { return size; }
        public boolean push(int value) {
            if (size == data.length) return false;
            data[size++] = value;
            return true;
        }
        public OptionalInt peek() { return size == 0 ? OptionalInt.empty() : OptionalInt.of(data[size - 1]); }
        public OptionalInt pop() { return size == 0 ? OptionalInt.empty() : OptionalInt.of(data[--size]); }
    }
    private record Link(int value, Link next) { }
    public static final class Linked {
        private Link head;
        private int size;
        public int size() { return size; }
        public void push(int value) {
            int nextSize = Math.incrementExact(size);
            head = new Link(value, head);
            size = nextSize;
        }
        public OptionalInt peek() { return head == null ? OptionalInt.empty() : OptionalInt.of(head.value()); }
        public OptionalInt pop() {
            if (head == null) return OptionalInt.empty();
            int value = head.value(); head = head.next(); size--;
            return OptionalInt.of(value);
        }
    }
    private record Minimum(int value, int minimum) { }
    /** Each frame includes the minimum of this frame and all frames below it. */
    public static final class MinStack {
        private final ArrayDeque<Minimum> entries = new ArrayDeque<>();
        public void push(int value) {
            entries.push(new Minimum(value, entries.isEmpty() ? value : Math.min(value, entries.peek().minimum())));
        }
        public int size() { return entries.size(); }
        public int pop() { if (entries.isEmpty()) throw new NoSuchElementException(); return entries.pop().value(); }
        public int top() { if (entries.isEmpty()) throw new NoSuchElementException(); return entries.peek().value(); }
        public int minimum() { if (entries.isEmpty()) throw new NoSuchElementException(); return entries.peek().minimum(); }
    }
    /** Only (), [] and {} are accepted: a non-delimiter is a contract error. */
    public static boolean balanced(String text) {
        ArrayDeque<Character> stack = new ArrayDeque<>();
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c == '(' || c == '[' || c == '{') stack.push(c);
            else if (c == ')' || c == ']' || c == '}') {
                char expected = c == ')' ? '(' : c == ']' ? '[' : '{';
                if (stack.isEmpty() || stack.pop() != expected) return false;
            } else throw new IllegalArgumentException("non-delimiter");
        }
        return stack.isEmpty();
    }
    public static void main(String[] args) {
        Fixed stack = new Fixed(2); stack.push(4); stack.push(-1);
        System.out.println(stack.pop() + " " + stack.peek() + " " + balanced("{[()]}") + " " + balanced("([)]"));
        MinStack minimum = new MinStack(); minimum.push(3); minimum.push(1); minimum.push(1); minimum.pop();
        System.out.println("minimum=" + minimum.minimum());
    }
}
