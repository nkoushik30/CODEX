import java.util.*;

public final class JudgeChecks {
    private JudgeChecks() { }
    public static void main(String[] args) {
        if(!new Solution().spiralOrder(new int[][]{{1,2,3},{4,5,6}}).equals(List.of(1,2,3,6,5,4)))throw new AssertionError();
        System.out.println("Judge wrapper 54: passed local interface check");
    }
}
