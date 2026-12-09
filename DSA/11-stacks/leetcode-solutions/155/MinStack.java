import java.util.*;
public final class MinStack {
    private record Entry(int value,int minimum) { }
    private final ArrayDeque<Entry> entries=new ArrayDeque<>();
    public MinStack() { }
    public void push(int val) {entries.push(new Entry(val,entries.isEmpty()?val:Math.min(val,entries.peek().minimum())));}
    public void pop() {entries.pop();}
    public int top() {return entries.element().value();}
    public int getMin() {return entries.element().minimum();}
}
