import java.util.*;
import java.util.function.LongPredicate;
class Solution {
    public int findMin(int[] nums) { return h_minimumRotated(nums).orElseThrow(); }
    public static OptionalInt h_minimumRotated(int[] rotated) {
        if (rotated.length == 0) return OptionalInt.empty();
        int left = 0, right = rotated.length - 1;
        while (left < right) {
            int middle = left + (right - left) / 2;
            if (rotated[middle] > rotated[right]) left = middle + 1;
            else if (rotated[middle] < rotated[right]) right = middle;
            else right--;
        }
        return OptionalInt.of(rotated[left]);
    }
}
