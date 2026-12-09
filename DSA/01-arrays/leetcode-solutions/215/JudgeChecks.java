import java.util.*;

public final class JudgeChecks {
    private JudgeChecks() { }
    public static void main(String[] args) {
        if(new Solution().findKthLargest(new int[]{3,2,1,5,6,4},2)!=5)throw new AssertionError();
        System.out.println("Judge wrapper 215: passed local interface check");
    }
}
