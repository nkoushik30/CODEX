import java.util.*;
class Solution {
    public int largestRectangleArea(int[] heights) {return Math.toIntExact(histogram(heights));}
    public static long histogram(int[] heights) {
        for (int height : heights) if (height < 0) throw new IllegalArgumentException("negative height");
        ArrayDeque<Integer> increasing = new ArrayDeque<>();
        long best = 0;
        for (int i = 0; i <= heights.length; i++) {
            while (!increasing.isEmpty() && (i == heights.length || heights[increasing.peek()] >= heights[i])) {
                int height = heights[increasing.pop()];
                int left = increasing.isEmpty() ? -1 : increasing.peek();
                best = Math.max(best, (long) height * (i - left - 1));
            }
            if (i < heights.length) increasing.push(i);
        }
        return best;
    }
}
