import java.util.*;
public final class MyStack {
    private final OneQueueStack data=new OneQueueStack();
    public MyStack() { }
    public void push(int x) {data.push(x);}
    public int pop() {return data.pop().orElseThrow();}
    public int top() {return data.peek().orElseThrow();}
    public boolean empty() {return data.size()==0;}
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
}
