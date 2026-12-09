import java.util.*;

public final class JudgeChecks {
    private JudgeChecks() { }
    public static void main(String[] args) {
        if(new Solution().maxProduct(new int[]{-2,3,-4})!=24)throw new AssertionError();
        System.out.println("Judge wrapper 152: passed local interface check");
    }
}
