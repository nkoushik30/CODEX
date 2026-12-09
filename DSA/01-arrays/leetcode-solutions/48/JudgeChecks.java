import java.util.*;

public final class JudgeChecks {
    private JudgeChecks() { }
    public static void main(String[] args) {
        int[][] matrix={{1,2},{3,4}};new Solution().rotate(matrix);if(!Arrays.deepEquals(matrix,new int[][]{{3,1},{4,2}}))throw new AssertionError();
        System.out.println("Judge wrapper 48: passed local interface check");
    }
}
