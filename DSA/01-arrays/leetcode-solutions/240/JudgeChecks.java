import java.util.*;

public final class JudgeChecks {
    private JudgeChecks() { }
    public static void main(String[] args) {
        Solution s=new Solution();if(!s.searchMatrix(new int[][]{{1,4},{2,5}},2)||s.searchMatrix(new int[][]{{1,4},{2,5}},3))throw new AssertionError();
        System.out.println("Judge wrapper 240: passed local interface check");
    }
}
