import java.util.*;

public final class JudgeChecks {
    private JudgeChecks() { }
    public static void main(String[] args) {
        int[] nums={1,3,2};new Solution().nextPermutation(nums);if(!Arrays.equals(nums,new int[]{2,1,3}))throw new AssertionError();
        System.out.println("Judge wrapper 31: passed local interface check");
    }
}
