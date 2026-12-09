import java.util.*;

public final class JudgeChecks {
    private JudgeChecks() { }
    public static void main(String[] args) {
        if(!Arrays.deepEquals(new Solution().insert(new int[][]{{1,2},{4,5}},new int[]{2,4}),new int[][]{{1,5}}))throw new AssertionError();
        System.out.println("Judge wrapper 57: passed local interface check");
    }
}
