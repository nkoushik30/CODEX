import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

public final class PointerApplicationsChecks {
    private static int checks;
    private PointerApplicationsChecks() { }
    private static void equal(Object actual, Object expected) {
        checks++; if (!actual.equals(expected)) throw new AssertionError(actual + " != " + expected);
    }
    private static int compare(List<Integer> a, List<Integer> b) {
        for (int i = 0; i < a.size(); i++) { int compared = Integer.compare(a.get(i), b.get(i)); if (compared != 0) return compared; }
        return 0;
    }
    private static List<List<Integer>> bruteKSum(int[] values, int k, long target) {
        Set<List<Integer>> result = new HashSet<>();
        for (int mask = 0; mask < 1 << values.length; mask++) if (Integer.bitCount(mask) == k) {
            List<Integer> tuple = new ArrayList<>(); long sum = 0;
            for (int i = 0; i < values.length; i++) if ((mask & 1 << i) != 0) { tuple.add(values[i]); sum += values[i]; }
            if (sum == target) { tuple.sort(Comparator.naturalOrder()); result.add(List.copyOf(tuple)); }
        }
        List<List<Integer>> sorted = new ArrayList<>(result); sorted.sort(PointerApplicationsChecks::compare); return sorted;
    }
    public static void main(String[] args) {
        Random random = new Random(7401);
        for (int trial = 0; trial < 900; trial++) {
            int[] values = new int[random.nextInt(11)]; for (int i = 0; i < values.length; i++) values[i] = random.nextInt(11) - 5;
            int[] original = values.clone(); long target = random.nextInt(21) - 10;
            for (int k = 2; k <= 5; k++) equal(PointerApplications.kSum(values, k, target), bruteKSum(values, k, target));
            equal(Arrays.equals(values, original), true);
            int[] sorted = values.clone(); Arrays.sort(sorted);
            boolean pair = !bruteKSum(values, 2, target).isEmpty(); equal(TwoPointerPatterns.hasPairSumSorted(sorted, target), pair);
            for (int limit = 0; limit <= 4; limit++) {
                List<Integer> expected = new ArrayList<>();
                for (int i = 0; i < sorted.length; i++) {
                    int occurrence = 0; for (int j = 0; j <= i; j++) if (sorted[j] == sorted[i]) occurrence++;
                    if (occurrence <= limit) expected.add(sorted[i]);
                }
                int[] compacted = sorted.clone(); int length = PointerApplications.keepAtMost(compacted, limit);
                equal(Arrays.stream(Arrays.copyOf(compacted, length)).boxed().toList(), expected);
            }
            int[] unique = sorted.clone(); int length = TwoPointerPatterns.removeDuplicatesSorted(unique);
            equal(Arrays.equals(Arrays.copyOf(unique, length), Arrays.stream(sorted).distinct().toArray()), true);
            int[] other = new int[random.nextInt(10)]; for (int i = 0; i < other.length; i++) other[i] = random.nextInt(20) - 10; Arrays.sort(other);
            int[] expected = new int[sorted.length + other.length]; System.arraycopy(sorted, 0, expected, 0, sorted.length); System.arraycopy(other, 0, expected, sorted.length, other.length); Arrays.sort(expected);
            equal(Arrays.equals(PointerApplications.mergeSorted(sorted, other), expected), true);
            int[] destination = Arrays.copyOf(sorted, expected.length); PointerApplications.mergeIntoFirst(destination, sorted.length, other, other.length);
            equal(Arrays.equals(destination, expected), true);
            int[] heights = new int[random.nextInt(15)]; for (int i = 0; i < heights.length; i++) heights[i] = random.nextInt(30);
            long area = 0;
            for (int a = 0; a < heights.length; a++) for (int b = a + 1; b < heights.length; b++) area = Math.max(area, (long) (b - a) * Math.min(heights[a], heights[b]));
            equal(PointerApplications.maxContainer(heights), area);
        }
        int[] extremes = {Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE, 0, 1};
        for (long target : new long[]{-2, -1, 0, Long.MIN_VALUE, Long.MAX_VALUE, 2L * Integer.MAX_VALUE})
            for (int k = 2; k <= 5; k++) equal(PointerApplications.kSum(extremes, k, target), bruteKSum(extremes, k, target));
        equal(PointerApplications.maxContainer(new int[]{Integer.MAX_VALUE, 0, Integer.MAX_VALUE}), 4294967294L);
        equal(PointerApplications.maxContainer(new int[]{}), 0L);
        try { PointerApplications.maxContainer(new int[]{-1}); throw new AssertionError(); } catch (IllegalArgumentException expected) { checks++; }
        try { PointerApplications.kSum(new int[]{1}, 1, 1); throw new AssertionError(); } catch (IllegalArgumentException expected) { checks++; }
        try { PointerApplications.keepAtMost(new int[]{1}, -1); throw new AssertionError(); } catch (IllegalArgumentException expected) { checks++; }
        int[] alias = {1, 0};
        try { PointerApplications.mergeIntoFirst(alias, 1, alias, 1); throw new AssertionError(); } catch (IllegalArgumentException expected) { checks++; }
        System.out.println("Two-pointer sum / compaction / merge / area oracle checks passed: " + checks);
    }
}
