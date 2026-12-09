import java.util.*;

public final class JudgeChecks {
    private JudgeChecks() { }
    public static void main(String[] args) {
        if(new Solution().firstMissingPositive(new int[]{3,4,-1,1})!=2)throw new AssertionError();
        System.out.println("Judge wrapper 41: passed local interface check");
    }
}
