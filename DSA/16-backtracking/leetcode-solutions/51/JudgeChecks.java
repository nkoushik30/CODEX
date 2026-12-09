import java.util.*;
public final class JudgeChecks {
 private JudgeChecks() { }
 public static void main(String[] args) {Solution s=new Solution();if(s.solveNQueens(4).size()!=2||!s.solveNQueens(1).equals(List.of(List.of("Q"))))throw new AssertionError();System.out.println("Backtracking adapter 51 interface checks passed");}
}
