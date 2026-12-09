import java.util.*;
class Solution {
    public int subarraySum(int[] nums,int k) { return Math.toIntExact(h_countSubarrays(nums,k)); }
    public static long h_countSubarrays(int[] values, long target) {
        Map<Long,Long> frequency = new HashMap<>(); frequency.put(0L, 1L);
        long prefix = 0, count = 0;
        for (int value : values) {
            prefix += value;
            try { count += frequency.getOrDefault(Math.subtractExact(prefix, target), 0L); }
            catch (ArithmeticException impossiblePrefix) { /* No stored long prefix can equal this mathematical difference. */ }
            frequency.merge(prefix, 1L, Long::sum);
        }
        return count;
    }
}
