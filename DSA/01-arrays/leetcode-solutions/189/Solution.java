import java.util.*;

class Solution {
    public void rotate(int[] nums,int k) { rotateRight(nums,k); }

    public static void rotateRight(int[] values, int distance) {
        if (values.length == 0) return;
        int shift = Math.floorMod(distance, values.length);
        if (shift == 0) return;
        reverse(values);
        reverseRange(values, 0, shift - 1);
        reverseRange(values, shift, values.length - 1);
    }

    public static void reverse(int[] values) {
        for (int left = 0, right = values.length - 1; left < right; left++, right--) {
            int temporary = values[left];
            values[left] = values[right];
            values[right] = temporary;
        }
    }

    private static void reverseRange(int[] values, int left, int right) {
        while (left < right) {
            int temporary = values[left];
            values[left++] = values[right];
            values[right--] = temporary;
        }
    }
}
