import java.util.*;

public final class JudgeChecks {
    private JudgeChecks() { }
    public static void main(String[] args) {
        int[] nums={3,2,2,3};int kept=new Solution().removeElement(nums,3);if(kept!=2||!Arrays.equals(Arrays.copyOf(nums,kept),new int[]{2,2}))throw new AssertionError();
        System.out.println("Judge wrapper 27: passed local interface check");
    }
}
