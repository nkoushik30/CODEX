import java.util.Arrays;
import java.util.Random;

public final class PartitionPairChecks {
    private static int checks;
    private PartitionPairChecks() { }
    private static void equal(Object actual, Object expected) { checks++; if (!actual.equals(expected)) throw new AssertionError(actual + " != " + expected); }
    private static void permutationAndOutside(int[] actual, int[] original, int low, int high) {
        int[] expected = original.clone(), sorted = actual.clone(); Arrays.sort(expected); Arrays.sort(sorted); equal(Arrays.equals(sorted, expected), true);
        for (int i = 0; i < low; i++) equal(actual[i], original[i]); for (int i = high + 1; i < actual.length; i++) equal(actual[i], original[i]);
    }
    public static void main(String[] args) {
        Random random = new Random(7802);
        for (int trial = 0; trial < 1000; trial++) {
            int[] input = new int[random.nextInt(20)]; for (int i = 0; i < input.length; i++) input[i] = random.nextInt(31) - 15;
            long inversions = 0, reverse = 0;
            for (int i = 0; i < input.length; i++) for (int j = i + 1; j < input.length; j++) { if (input[i] > input[j]) inversions++; if ((long) input[i] > 2L * input[j]) reverse++; }
            int[] saved = input.clone(); equal(OrderPairCounts.inversions(input), inversions); equal(OrderPairCounts.reversePairs(input), reverse); equal(Arrays.equals(input, saved), true);
            if (input.length == 0) continue;
            int low = random.nextInt(input.length), high = low + random.nextInt(input.length - low), pivot = input[high];
            int[] actual = input.clone(); int split = PartitionSorts.lomutoPartition(actual, low, high);
            equal(actual[split], pivot); for (int i = low; i < split; i++) equal(actual[i] <= pivot, true); for (int i = split + 1; i <= high; i++) equal(actual[i] > pivot, true);
            permutationAndOutside(actual, input, low, high);
            actual = input.clone(); pivot = input[low + (high - low) / 2]; split = PartitionSorts.hoarePartition(actual, low, high);
            equal(split >= low && (low == high ? split == high : split < high), true);
            for (int i = low; i <= split; i++) equal(actual[i] <= pivot, true); for (int i = split + 1; i <= high; i++) equal(actual[i] >= pivot, true);
            permutationAndOutside(actual, input, low, high);
            actual = input.clone(); pivot = random.nextInt(41) - 20; PartitionSorts.EqualRegion equalRegion = PartitionSorts.threeWayPartition(actual, low, high, pivot);
            for (int i = low; i < equalRegion.left(); i++) equal(actual[i] < pivot, true);
            for (int i = equalRegion.left(); i <= equalRegion.right(); i++) equal(actual[i], pivot);
            for (int i = equalRegion.right() + 1; i <= high; i++) equal(actual[i] > pivot, true);
            permutationAndOutside(actual, input, low, high);
        }
        equal(OrderPairCounts.reversePairs(new int[]{-4, -3}), 1L); equal(OrderPairCounts.inversions(new int[]{-4, -3}), 0L);
        int[] extremes = {Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE};
        long expected = 0; for (int i = 0; i < extremes.length; i++) for (int j = i + 1; j < extremes.length; j++) if ((long) extremes[i] > 2L * extremes[j]) expected++;
        equal(OrderPairCounts.reversePairs(extremes), expected);
        try { PartitionSorts.hoarePartition(new int[]{}, 0, -1); throw new AssertionError(); } catch (IndexOutOfBoundsException expectedFailure) { checks++; }
        System.out.println("Partition invariants / inversion / reverse-pair oracle checks passed: " + checks);
    }
}
