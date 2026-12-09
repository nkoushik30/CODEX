import java.util.*;

public final class JudgeChecks {
    private JudgeChecks() { }
    public static void main(String[] args) {
        if(!Arrays.deepEquals(new Solution().intervalIntersection(new int[][]{{1,3}},new int[][]{{3,5}}),new int[][]{{3,3}}))throw new AssertionError();
        System.out.println("Judge wrapper 986: passed local interface check");
    }
}
