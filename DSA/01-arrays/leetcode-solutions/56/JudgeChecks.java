import java.util.*;

public final class JudgeChecks {
    private JudgeChecks() { }
    public static void main(String[] args) {
        if(!Arrays.deepEquals(new Solution().merge(new int[][]{{1,3},{2,6},{8,10}}),new int[][]{{1,6},{8,10}}))throw new AssertionError();
        System.out.println("Judge wrapper 56: passed local interface check");
    }
}
