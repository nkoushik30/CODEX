import java.util.*;
class Solution {
    public int numSubarrayProductLessThanK(int[] nums,int k) { return Math.toIntExact(h_countProductLessThan(nums,k)); }
    public static long h_countProductLessThan(int[] values, long threshold) {
        for (int value : values) if (value <= 0) throw new IllegalArgumentException("strictly positive values required");
        if (threshold <= 1) return 0;
        long product = 1, answer = 0; int left = 0;
        for (int right = 0; right < values.length; right++) {
            int value = values[right];
            if (value >= threshold) { product = 1; left = right + 1; continue; }
            while (left < right && product > (threshold - 1) / value) product /= values[left++];
            product *= value; // The predivision guard proves product <= threshold-1 <= Long.MAX_VALUE.
            answer += right - left + 1;
        }
        return answer;
    }
}
