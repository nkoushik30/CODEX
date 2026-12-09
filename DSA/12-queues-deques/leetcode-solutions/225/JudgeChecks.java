public final class JudgeChecks {
    private JudgeChecks() { }
    public static void main(String[] args) {MyStack s=new MyStack();s.push(1);s.push(2);if(s.top()!=2||s.pop()!=2||s.pop()!=1||!s.empty())throw new AssertionError();System.out.println("Queue adapter 225 interface checks passed");}
}
