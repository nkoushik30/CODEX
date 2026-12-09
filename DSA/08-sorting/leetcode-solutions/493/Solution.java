import java.util.*;
class Solution {
    public int reversePairs(int[] nums) { return Math.toIntExact(h_reversePairs(nums)); }
    public static long h_reversePairs(int[] input) { int[] values = input.clone(); return h_count(values, new int[values.length], 0, values.length, true); }
    private static long h_count(int[] values, int[] buffer, int low, int high, boolean reverse) {
        if (high - low < 2) return 0;
        int middle = low + (high - low) / 2;
        long answer = h_count(values, buffer, low, middle, reverse) + h_count(values, buffer, middle, high, reverse);
        int right = middle;
        for (int left = low; left < middle; left++) {
            while (right < high && (reverse ? (long) values[left] > 2L * values[right] : values[left] > values[right])) right++;
            answer += right - middle;
        }
        // Count first: sorted concatenation can STILL contain reverse pairs when values are negative.
        if (values[middle - 1] > values[middle]) h_merge(values, buffer, low, middle, high);
        return answer;
    }
    public static void h_merge(int[] values, int[] buffer, int low, int middle, int high) {
        int a = low, b = middle, write = low;
        while (a < middle && b < high) buffer[write++] = values[a] <= values[b] ? values[a++] : values[b++];
        while (a < middle) buffer[write++] = values[a++]; while (b < high) buffer[write++] = values[b++];
        System.arraycopy(buffer, low, values, low, high - low);
    }
}
