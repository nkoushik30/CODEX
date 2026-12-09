import java.util.*;
import java.util.function.LongPredicate;
class Solution {
    public int search(int[] nums,int target) { return h_rotatedIndexDistinct(nums,target); }
    public static int h_rotatedIndexDistinct(int[] rotated, int target) {
        int left = 0, right = rotated.length - 1;
        while (left <= right) {
            int middle = left + (right - left) / 2;
            if (rotated[middle] == target) return middle;
            if (rotated[left] <= rotated[middle]) {
                if (rotated[left] <= target && target < rotated[middle]) right = middle - 1; else left = middle + 1;
            } else {
                if (rotated[middle] < target && target <= rotated[right]) left = middle + 1; else right = middle - 1;
            }
        }
        return -1;
    }
}
