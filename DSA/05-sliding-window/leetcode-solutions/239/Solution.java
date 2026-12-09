import java.util.*;
class Solution {
    public int[] maxSlidingWindow(int[] nums,int k) { return h_extrema(nums,k,true); }
    public static int[] windowMax(int[] values, int window) { return h_extrema(values, window, true); }
    public static int[] windowMin(int[] values, int window) { return h_extrema(values, window, false); }
    private static int[] h_extrema(int[] values, int window, boolean maximum) {
        if (window <= 0 || window > values.length) throw new IllegalArgumentException("invalid window size");
        int[] answer = new int[values.length - window + 1]; Deque<Integer> candidates = new ArrayDeque<>();
        for (int right = 0; right < values.length; right++) {
            while (!candidates.isEmpty() && candidates.peekFirst() <= right - window) candidates.removeFirst();
            while (!candidates.isEmpty() && (maximum ? values[candidates.peekLast()] <= values[right] : values[candidates.peekLast()] >= values[right])) candidates.removeLast();
            candidates.addLast(right);
            if (right >= window - 1) answer[right - window + 1] = values[candidates.peekFirst()];
        }
        return answer;
    }
}
