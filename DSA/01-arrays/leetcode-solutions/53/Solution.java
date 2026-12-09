import java.util.*;

class Solution {
    public int maxSubArray(int[] nums) { return Math.toIntExact(maxSubarraySum(nums)); }

    public static long maxSubarraySum(int[] values) {
        if (values.length == 0) throw new IllegalArgumentException("array must not be empty");
        long endingHere = values[0];
        long best = endingHere;
        for (int i = 1; i < values.length; i++) {
            endingHere = Math.max(values[i], endingHere + values[i]);
            best = Math.max(best, endingHere);
        }
        return best;
    }
}
