import java.util.*;

class Solution {
    public int findKthLargest(int[] nums,int k) { if(k<1||k>nums.length)throw new IllegalArgumentException();return quickselectRandomized(nums,nums.length-k,java.util.concurrent.ThreadLocalRandom.current().nextLong()); }

    public static int quickselectRandomized(int[] values, int k, long seed) {
        return select(values, k, new Random(seed));
    }

    private static int select(int[] values, int k, Random random) {
        if (k < 0 || k >= values.length) throw new IllegalArgumentException("k out of range");
        int left = 0, right = values.length - 1;
        while (left <= right) {
            int pivotIndex = random == null ? left + (right - left) / 2
                : left + random.nextInt(right - left + 1);
            int pivot = values[pivotIndex];
            int less = left, scan = left, greater = right;
            while (scan <= greater) {
                if (values[scan] < pivot) swap(values, less++, scan++);
                else if (values[scan] > pivot) swap(values, scan, greater--);
                else scan++;
            }
            if (k < less) right = less - 1;
            else if (k > greater) left = greater + 1;
            else return values[k];
        }
        throw new AssertionError("unreachable");
    }

    private static void swap(int[] values, int a, int b) {
        int t = values[a]; values[a] = values[b]; values[b] = t;
    }
}
