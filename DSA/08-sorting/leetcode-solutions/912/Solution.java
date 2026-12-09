import java.util.*;
class Solution {
    public int[] sortArray(int[] nums) { h_heapSort(nums); return nums; }
    public static void h_heapSort(int[] values) {
        for (int root = values.length / 2 - 1; root >= 0; root--) h_sift(values, root, values.length);
        for (int end = values.length - 1; end > 0; end--) { h_swap(values, 0, end); h_sift(values, 0, end); }
    }
    private static void h_sift(int[] values, int root, int size) {
        while (root < size / 2) {
            int child = root * 2 + 1;
            if (child + 1 < size && values[child + 1] > values[child]) child++;
            if (values[root] >= values[child]) return;
            h_swap(values, root, child); root = child;
        }
    }
    private static void h_swap(int[] values, int a, int b) { int saved = values[a]; values[a] = values[b]; values[b] = saved; }
}
