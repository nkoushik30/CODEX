import java.util.*;

class Solution {
    public void sortColors(int[] nums) { sortColorsChecked(nums); }

    public static void sortColorsChecked(int[] values) {
        for (int value : values) if (value < 0 || value > 2)
            throw new IllegalArgumentException("expected only 0, 1, 2");
        int low = 0, scan = 0, high = values.length - 1;
        while (scan <= high) {
            if (values[scan] == 0) {
                swap(values, low++, scan++);
            } else if (values[scan] == 1) {
                scan++;
            } else {
                swap(values, scan, high--);
            }
        }
    }

    private static void swap(int[] values, int a, int b) {
        int t = values[a]; values[a] = values[b]; values[b] = t;
    }
}
