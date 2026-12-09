import java.util.*;

public final class JudgeChecks {
    private JudgeChecks() { }
    public static void main(String[] args) {
        int[] nums={0,1,0,3,12};new Solution().moveZeroes(nums);if(!Arrays.equals(nums,new int[]{1,3,12,0,0}))throw new AssertionError();
        System.out.println("Judge wrapper 283: passed local interface check");
    }
}
