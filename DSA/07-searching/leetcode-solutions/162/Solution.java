import java.util.*;
import java.util.function.LongPredicate;
class Solution {
    public int findPeakElement(int[] nums) { return h_weakPeakIndex(nums); }
    public static int h_weakPeakIndex(int[] values) {
        if (values.length == 0) return -1;
        int left = 0, right = values.length - 1;
        while (left < right) {
            int middle = left + (right - left) / 2;
            if (values[middle] < values[middle + 1]) left = middle + 1; else right = middle;
        }
        return left;
    }
}
