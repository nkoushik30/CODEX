import java.util.*;
public final class JudgeChecks {
 private JudgeChecks() { }
 public static void main(String[] args) {Solution s=new Solution();if(s.generateParenthesis(3).size()!=5||!s.generateParenthesis(0).equals(List.of("")))throw new AssertionError();System.out.println("Backtracking adapter 22 interface checks passed");}
}
