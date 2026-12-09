import java.util.*;

public final class JudgeChecks {
    private JudgeChecks() { }
    public static void main(String[] args) {
        if(new Solution().missingNumber(new int[]{3,0,1})!=2)throw new AssertionError();
        System.out.println("Judge wrapper 268: passed local interface check");
    }
}
