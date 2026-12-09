import java.util.*;
public final class JudgeChecks {
    private JudgeChecks() { }
    public static void main(String[] args) {MinStack s=new MinStack();s.push(-2);s.push(0);s.push(-3);if(s.getMin()!=-3)throw new AssertionError();s.pop();if(s.top()!=0||s.getMin()!=-2)throw new AssertionError();s.push(-2);s.pop();if(s.getMin()!=-2)throw new AssertionError();System.out.println("Stack adapter 155 interface checks passed");}
}
