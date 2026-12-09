/** Counts original index pairs without mutating input; cross arithmetic promoted before comparison. */
public final class OrderPairCounts {
    private OrderPairCounts() { }
    public static long inversions(int[] input) { int[] values = input.clone(); return count(values, new int[values.length], 0, values.length, false); }
    public static long reversePairs(int[] input) { int[] values = input.clone(); return count(values, new int[values.length], 0, values.length, true); }
    private static long count(int[] values, int[] buffer, int low, int high, boolean reverse) {
        if (high - low < 2) return 0;
        int middle = low + (high - low) / 2;
        long answer = count(values, buffer, low, middle, reverse) + count(values, buffer, middle, high, reverse);
        int right = middle;
        for (int left = low; left < middle; left++) {
            while (right < high && (reverse ? (long) values[left] > 2L * values[right] : values[left] > values[right])) right++;
            answer += right - middle;
        }
        // Count first: sorted concatenation can STILL contain reverse pairs when values are negative.
        if (values[middle - 1] > values[middle]) SortingAlgorithms.merge(values, buffer, low, middle, high);
        return answer;
    }
    public static void main(String[] args) {
        System.out.println(inversions(new int[]{2, 4, 1, 3, 5}));
        System.out.println(reversePairs(new int[]{1, 3, 2, 3, 1}));
        System.out.println(reversePairs(new int[]{-4, -3}));
    }
}
