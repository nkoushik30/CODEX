public final class JudgeChecks {
    private JudgeChecks() { }
    public static void main(String[] args) {MyQueue q=new MyQueue();q.push(1);q.push(2);if(q.peek()!=1||q.pop()!=1)throw new AssertionError();q.push(3);if(q.pop()!=2||q.pop()!=3||!q.empty())throw new AssertionError();System.out.println("Queue adapter 232 interface checks passed");}
}
