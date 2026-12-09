import java.util.*;

public final class JudgeChecks {
    private JudgeChecks() { }
    public static void main(String[] args) {
        if(!Arrays.equals(new Solution().productExceptSelf(new int[]{1,2,3,4}),new int[]{24,12,8,6}))throw new AssertionError();
        System.out.println("Judge wrapper 238: passed local interface check");
    }
}
