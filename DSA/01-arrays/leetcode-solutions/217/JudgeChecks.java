import java.util.*;

public final class JudgeChecks {
    private JudgeChecks() { }
    public static void main(String[] args) {
        if(!new Solution().containsDuplicate(new int[]{1,2,1})||new Solution().containsDuplicate(new int[]{}))throw new AssertionError();
        System.out.println("Judge wrapper 217: passed local interface check");
    }
}
