import java.util.*;

public final class JudgeChecks {
    private JudgeChecks() { }
    public static void main(String[] args) {
        if(new Solution().maxSubArray(new int[]{-8,-2,-5})!=-2)throw new AssertionError();
        System.out.println("Judge wrapper 53: passed local interface check");
    }
}
