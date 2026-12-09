import java.util.*;
class Solution {
    public int shortestSubarray(int[] nums,int k) { int length=h_shortestSignedAtLeast(nums,k); return length==0?-1:length; }
    public static int h_shortestSignedAtLeast(int[] values, long target) {
        long[] prefix = new long[Math.addExact(values.length, 1)];
        for (int i = 0; i < values.length; i++) prefix[i + 1] = prefix[i] + values[i];
        Deque<Integer> candidates = new ArrayDeque<>(); int best = 0;
        for (int end = 0; end < prefix.length; end++) {
            while (!candidates.isEmpty() && prefix[end] - prefix[candidates.peekFirst()] >= target) {
                int length = end - candidates.removeFirst(); best = best == 0 ? length : Math.min(best, length);
            }
            while (!candidates.isEmpty() && prefix[candidates.peekLast()] >= prefix[end]) candidates.removeLast();
            candidates.addLast(end);
        }
        return best;
    }
}
