import java.util.*;
public final class JudgeChecks {
 private JudgeChecks() { }
 public static void main(String[] args) {Solution s=new Solution();String[] rows={".34678912","672195348","198342567","859761423","426853791","713924856","961537284","287419635","345286179"};char[][] board=Arrays.stream(rows).map(String::toCharArray).toArray(char[][]::new);s.solveSudoku(board);if(board[0][0]!='5')throw new AssertionError();System.out.println("Backtracking adapter 37 interface checks passed");}
}
