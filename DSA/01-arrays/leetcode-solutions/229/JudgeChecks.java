import java.util.*;

public final class JudgeChecks {
    private JudgeChecks() { }
    public static void main(String[] args) {
        if(!new Solution().majorityElement(new int[]{1,2,3,1,2,1}).equals(List.of(1)))throw new AssertionError();
        System.out.println("Judge wrapper 229: passed local interface check");
    }
}
