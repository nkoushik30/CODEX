import java.util.*;
public final class MyQueue {
    private final TwoStackQueue data=new TwoStackQueue();
    public MyQueue() { }
    public void push(int x) {data.offer(x);}
    public int pop() {return data.poll().orElseThrow();}
    public int peek() {return data.peek().orElseThrow();}
    public boolean empty() {return data.size()==0;}
    public static final class TwoStackQueue {
        private final ArrayDeque<Integer> incoming = new ArrayDeque<>(), outgoing = new ArrayDeque<>();
        public int size() { return Math.addExact(incoming.size(), outgoing.size()); }
        public void offer(int value) { incoming.push(value); }
        private void prepare() { if (outgoing.isEmpty()) while (!incoming.isEmpty()) outgoing.push(incoming.pop()); }
        public OptionalInt peek() { prepare(); return outgoing.isEmpty() ? OptionalInt.empty() : OptionalInt.of(outgoing.peek()); }
        public OptionalInt poll() { prepare(); return outgoing.isEmpty() ? OptionalInt.empty() : OptionalInt.of(outgoing.pop()); }
    }
}
