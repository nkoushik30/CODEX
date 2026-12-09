import java.util.*;
class Solution {
    public int subarraysWithKDistinct(int[] nums,int k) { return Math.toIntExact(h_countExactlyDistinct(nums,k)); }
    public static long h_countAtMostDistinct(int[] values, int bound) {
        if (bound < 0) return 0;
        Map<Integer,Integer> counts = new HashMap<>(); int left = 0; long answer = 0;
        for (int right = 0; right < values.length; right++) {
            counts.merge(values[right], 1, Integer::sum);
            while (counts.size() > bound) {
                int value = values[left++], next = counts.get(value) - 1;
                if (next == 0) counts.remove(value); else counts.put(value, next);
            }
            answer += right - left + 1;
        }
        return answer;
    }
    public static long h_countExactlyDistinct(int[] values, int distinct) {
        return distinct <= 0 ? 0 : h_countAtMostDistinct(values, distinct) - h_countAtMostDistinct(values, distinct - 1);
    }
}
