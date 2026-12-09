import java.util.*;
public final class JudgeChecks {
 private JudgeChecks() { }
 public static void main(String[] args) {Solution s=new Solution();char[][] board={{'A','B'},{'C','D'}};if(!s.exist(board,"ABD")||s.exist(board,"ABA")||board[0][0]!='A')throw new AssertionError();System.out.println("Backtracking adapter 79 interface checks passed");}
}
