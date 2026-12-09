import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/** Sorted elimination, stable prefix compaction, merging and geometric endpoint bounds. */
public final class PointerApplications {
    private PointerApplications() { }
    /** Returns unique nondecreasing value tuples; sorts a copy, k>=2. */
    public static List<List<Integer>> kSum(int[] values, int k, long target) {
        if (k < 2) throw new IllegalArgumentException("k must be at least 2");
        if (k > values.length) return List.of();
        int[] sorted = values.clone(); Arrays.sort(sorted);
        List<List<Integer>> result = new ArrayList<>(); search(sorted, 0, k, target, new ArrayList<>(), result);
        return List.copyOf(result);
    }
    private static void search(int[] sorted, int start, int k, long target, List<Integer> path, List<List<Integer>> result) {
        if (sorted.length - start < k) return;
        long minimum = 0, maximum = 0;
        for (int offset = 0; offset < k; offset++) { minimum += sorted[start + offset]; maximum += sorted[sorted.length - 1 - offset]; }
        if (target < minimum || target > maximum) return;
        if (k == 2) {
            int left = start, right = sorted.length - 1;
            while (left < right) {
                long sum = (long) sorted[left] + sorted[right];
                if (sum < target) left++;
                else if (sum > target) right--;
                else {
                    List<Integer> tuple = new ArrayList<>(path); tuple.add(sorted[left]); tuple.add(sorted[right]); result.add(List.copyOf(tuple));
                    int low = sorted[left], high = sorted[right];
                    while (left < right && sorted[left] == low) left++;
                    while (left < right && sorted[right] == high) right--;
                }
            }
            return;
        }
        for (int i = start; i <= sorted.length - k; i++) {
            if (i > start && sorted[i] == sorted[i - 1]) continue;
            path.add(sorted[i]); search(sorted, i + 1, k - 1, target - sorted[i], path, result); path.remove(path.size() - 1);
        }
    }
    /** Trusted nondecreasing input; meaningful prefix retains at most limit copies per value. */
    public static int keepAtMost(int[] sorted, int limit) {
        if (limit < 0) throw new IllegalArgumentException("negative repetition limit");
        if (limit == 0) return 0;
        int write = 0;
        for (int value : sorted) if (write < limit || value != sorted[write - limit]) sorted[write++] = value;
        return write;
    }
    /** Trusted sorted inputs; returns a new sorted array, never mutates either source. */
    public static int[] mergeSorted(int[] first, int[] second) {
        int[] result = new int[Math.addExact(first.length, second.length)]; int a = 0, b = 0, write = 0;
        while (a < first.length && b < second.length) result[write++] = first[a] <= second[b] ? first[a++] : second[b++];
        while (a < first.length) result[write++] = first[a++];
        while (b < second.length) result[write++] = second[b++];
        return result;
    }
    /** Distinct arrays; sorted meaningful prefixes, enough first-array capacity; writes from the back. */
    public static void mergeIntoFirst(int[] first, int firstCount, int[] second, int secondCount) {
        if (first == second || firstCount < 0 || secondCount < 0 || secondCount > second.length || firstCount > first.length - secondCount)
            throw new IllegalArgumentException("invalid prefix lengths, capacity or alias");
        int a = firstCount - 1, b = secondCount - 1, write = firstCount + secondCount - 1;
        while (b >= 0) first[write--] = a >= 0 && first[a] > second[b] ? first[a--] : second[b--];
    }
    public static long maxContainer(int[] heights) {
        for (int height : heights) if (height < 0) throw new IllegalArgumentException("negative height");
        int left = 0, right = heights.length - 1; long best = 0;
        while (left < right) {
            best = Math.max(best, (long) (right - left) * Math.min(heights[left], heights[right]));
            if (heights[left] <= heights[right]) left++; else right--;
        }
        return best;
    }
    public static void main(String[] args) {
        System.out.println(kSum(new int[]{-1, 0, 1, 2, -1, -4}, 3, 0));
        System.out.println(kSum(new int[]{1, 0, -1, 0, -2, 2}, 4, 0));
        int[] repeated = {1, 1, 1, 2, 2, 3}; int length = keepAtMost(repeated, 2);
        System.out.println(Arrays.toString(Arrays.copyOf(repeated, length)));
        System.out.println(Arrays.toString(mergeSorted(new int[]{1, 3}, new int[]{2, 4})));
        int[] destination = {1, 3, 0, 0}; mergeIntoFirst(destination, 2, new int[]{2, 4}, 2);
        System.out.println(Arrays.toString(destination));
        System.out.println(maxContainer(new int[]{1, 8, 6, 2, 5, 4, 8, 3, 7}));
    }
}
