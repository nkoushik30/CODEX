import java.util.*;

public final class JudgeChecks {
    private JudgeChecks() { }
    public static void main(String[] args) {
        if(new Solution().trap(new int[]{3,0,2,0,4})!=7)throw new AssertionError();
        System.out.println("Judge wrapper 42: passed local interface check");
    }
}
