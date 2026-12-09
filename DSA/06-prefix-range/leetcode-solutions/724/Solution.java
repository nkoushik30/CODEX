import java.util.*;
class Solution {
    public int pivotIndex(int[] nums) { List<Integer> indices=h_equilibriumIndices(nums); return indices.isEmpty()?-1:indices.get(0); }
    public static List<Integer> h_equilibriumIndices(int[] values) {
        long total = 0, left = 0; for (int value : values) total += value;
        List<Integer> indices = new ArrayList<>();
        for (int i = 0; i < values.length; i++) {
            if (left == total - left - values[i]) indices.add(i);
            left += values[i];
        }
        return List.copyOf(indices);
    }
}
