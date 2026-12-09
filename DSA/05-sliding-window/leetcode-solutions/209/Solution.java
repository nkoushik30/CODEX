import java.util.*;
class Solution {
    public int minSubArrayLen(int target,int[] nums) { return h_minimumLengthNonnegative(nums,target); }
    public static int h_minimumLengthNonnegative(int[] values, long target) {
        for (int value : values) if (value < 0) throw new IllegalArgumentException("nonnegative values required");
        if (target <= 0) return 0;
        long sum = 0; int left = 0, best = 0;
        for (int right = 0; right < values.length; right++) {
            sum += values[right];
            while (sum >= target) { int length = right - left + 1; best = best == 0 ? length : Math.min(best, length); sum -= values[left++]; }
        }
        return best;
    }
}
