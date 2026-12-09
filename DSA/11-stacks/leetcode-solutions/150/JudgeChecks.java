import java.util.*;
public final class JudgeChecks {
    private JudgeChecks() { }
    public static void main(String[] args) {Solution s=new Solution();if(s.evalRPN(new String[]{"2","1","+","3","*"})!=9||s.evalRPN(new String[]{"4","13","5","/","+"})!=6||s.evalRPN(new String[]{"7","-3","/"})!=-2)throw new AssertionError();System.out.println("Stack adapter 150 interface checks passed");}
}
