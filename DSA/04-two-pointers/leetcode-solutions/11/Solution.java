import java.util.*;
class Solution {
    public int maxArea(int[] height) { return Math.toIntExact(h_maxContainer(height)); }
    public static long h_maxContainer(int[] heights) {
        for (int height : heights) if (height < 0) throw new IllegalArgumentException("negative height");
        int left = 0, right = heights.length - 1; long best = 0;
        while (left < right) {
            best = Math.max(best, (long) (right - left) * Math.min(heights[left], heights[right]));
            if (heights[left] <= heights[right]) left++; else right--;
        }
        return best;
    }
}
