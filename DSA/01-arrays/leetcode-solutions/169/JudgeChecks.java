import java.util.*;

public final class JudgeChecks {
    private JudgeChecks() { }
    public static void main(String[] args) {
        if(new Solution().majorityElement(new int[]{2,2,1})!=2)throw new AssertionError();
        System.out.println("Judge wrapper 169: passed local interface check");
    }
}
