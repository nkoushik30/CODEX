import java.util.*;
public final class JudgeChecks {
    private JudgeChecks() { }
    public static void main(String[] args) {Solution s=new Solution();if(!s.isValid("{[]}")||s.isValid("([)]")||s.isValid("]"))throw new AssertionError();System.out.println("Stack adapter 20 interface checks passed");}
}
