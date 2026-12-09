import java.util.*;
class Solution {
    public int removeDuplicates(int[] nums) { return h_keepAtMost(nums,2); }
    public static int h_keepAtMost(int[] sorted, int limit) {
        if (limit < 0) throw new IllegalArgumentException("negative repetition limit");
        if (limit == 0) return 0;
        int write = 0;
        for (int value : sorted) if (write < limit || value != sorted[write - limit]) sorted[write++] = value;
        return write;
    }
}
