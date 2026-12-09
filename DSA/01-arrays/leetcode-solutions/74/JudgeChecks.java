import java.util.*;

public final class JudgeChecks {
    private JudgeChecks() { }
    public static void main(String[] args) {
        Solution s=new Solution();if(!s.searchMatrix(new int[][]{{1,3,5},{7,9,11}},9)||s.searchMatrix(new int[][]{{1,3,5},{7,9,11}},6))throw new AssertionError();
        System.out.println("Judge wrapper 74: passed local interface check");
    }
}
