import java.util.*;

public final class JudgeChecks {
    private JudgeChecks() { }
    public static void main(String[] args) {
        int[] nums={2,0,1,2,1,0};new Solution().sortColors(nums);if(!Arrays.equals(nums,new int[]{0,0,1,1,2,2}))throw new AssertionError();
        System.out.println("Judge wrapper 75: passed local interface check");
    }
}
