import java.util.*;

public final class JudgeChecks {
    private JudgeChecks() { }
    public static void main(String[] args) {
        int[] nums={1,2,3,4,5};new Solution().rotate(nums,2);if(!Arrays.equals(nums,new int[]{4,5,1,2,3}))throw new AssertionError();
        System.out.println("Judge wrapper 189: passed local interface check");
    }
}
