import java.util.Arrays;

/** Java 17 examples for several array invariants. Run with `java ArrayAlgorithms`. */
public final class ArrayAlgorithms {
    private ArrayAlgorithms() { }

    public static void reverse(int[] values) {
        for (int left = 0, right = values.length - 1; left < right; left++, right--) {
            int temporary = values[left];
            values[left] = values[right];
            values[right] = temporary;
        }
    }

    /** Rotates right in-place in O(n) time and O(1) extra space. */
    public static void rotateRight(int[] values, int distance) {
        if (values.length == 0) return;
        int shift = Math.floorMod(distance, values.length);
        reverse(values);
        reverseRange(values, 0, shift - 1);
        reverseRange(values, shift, values.length - 1);
    }

    private static void reverseRange(int[] values, int left, int right) {
        while (left < right) {
            int temporary = values[left];
            values[left++] = values[right];
            values[right--] = temporary;
        }
    }

    /** Kadane's algorithm; long avoids int overflow for sum. Empty input is rejected. */
    public static long maxSubarraySum(int[] values) {
        if (values.length == 0) throw new IllegalArgumentException("array must not be empty");
        long endingHere = values[0];
        long best = endingHere;
        for (int i = 1; i < values.length; i++) {
            endingHere = Math.max(values[i], endingHere + values[i]);
            best = Math.max(best, endingHere);
        }
        return best;
    }

    /** Dutch National Flag; values must be only 0, 1 or 2. */
    public static void sortColors(int[] values) {
        int low = 0, scan = 0, high = values.length - 1;
        while (scan <= high) {
            if (values[scan] == 0) {
                swap(values, low++, scan++);
            } else if (values[scan] == 1) {
                scan++;
            } else if (values[scan] == 2) {
                swap(values, scan, high--);
            } else {
                throw new IllegalArgumentException("expected only 0, 1, 2");
            }
        }
    }

    /** Product-except-self without division. Throws on long overflow. */
    public static long[] productExceptSelf(int[] values) {
        long[] result = new long[values.length];
        Arrays.fill(result, 1L);
        long prefix = 1L;
        for (int i = 0; i < values.length; i++) {
            result[i] = prefix;
            prefix = Math.multiplyExact(prefix, values[i]);
        }
        long suffix = 1L;
        for (int i = values.length - 1; i >= 0; i--) {
            result[i] = Math.multiplyExact(result[i], suffix);
            suffix = Math.multiplyExact(suffix, values[i]);
        }
        return result;
    }

    /** Returns the zero-based kth smallest value, mutating the array. */
    public static int quickselect(int[] values, int k) {
        if (k < 0 || k >= values.length) throw new IllegalArgumentException("k out of range");
        int left = 0, right = values.length - 1;
        while (left <= right) {
            int pivot = values[left + (right - left) / 2];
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

    public static void main(String[] args) {
        int[] rotated = {1, 2, 3, 4, 5}; rotateRight(rotated, 2);
        if (!Arrays.equals(rotated, new int[]{4, 5, 1, 2, 3})) throw new AssertionError();
        if (maxSubarraySum(new int[]{-8, -2, -5}) != -2) throw new AssertionError();
        int[] colors = {2, 0, 1, 2, 1, 0}; sortColors(colors);
        if (!Arrays.equals(colors, new int[]{0, 0, 1, 1, 2, 2})) throw new AssertionError();
        if (!Arrays.equals(productExceptSelf(new int[]{1, 2, 3, 4}), new long[]{24, 12, 8, 6})) throw new AssertionError();
        if (quickselect(new int[]{7, 2, 5, 2, 9}, 2) != 5) throw new AssertionError();
        System.out.println("ArrayAlgorithms checks passed");
    }
}
