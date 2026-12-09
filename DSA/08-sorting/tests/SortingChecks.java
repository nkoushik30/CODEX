import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.function.Consumer;

public final class SortingChecks {
    private static int checks;
    private SortingChecks() { }
    private static void equal(Object actual, Object expected) { checks++; if (!actual.equals(expected)) throw new AssertionError(actual + " != " + expected); }
    private static final Map<String,Consumer<int[]>> SORTS = new LinkedHashMap<>();
    static {
        SORTS.put("bubble", SortingAlgorithms::bubbleSort); SORTS.put("selection", SortingAlgorithms::selectionSort);
        SORTS.put("insertion", SortingAlgorithms::insertionSort); SORTS.put("Shell", SortingAlgorithms::shellSort);
        SORTS.put("merge", SortingAlgorithms::mergeSort); SORTS.put("heap", SortingAlgorithms::heapSort);
        SORTS.put("Lomuto", PartitionSorts::quickSortLomuto); SORTS.put("Hoare", PartitionSorts::quickSortHoare);
        SORTS.put("random3way", values -> PartitionSorts.randomizedQuickSort(values, 42));
        SORTS.put("signedRadix", DistributionSorts::signedRadixSort);
    }
    private static void checkAll(int[] input, boolean counting) {
        int[] expected = input.clone(); Arrays.sort(expected);
        for (var sort : SORTS.entrySet()) {
            int[] actual = input.clone(); sort.getValue().accept(actual);
            checks++; if (!Arrays.equals(actual, expected)) throw new AssertionError(sort.getKey() + ": " + Arrays.toString(actual));
        }
        if (counting) { int[] actual = input.clone(); DistributionSorts.countingSort(actual, 1024); equal(Arrays.equals(actual, expected), true); }
    }
    public static void main(String[] args) {
        Random random = new Random(7801); Comparator<JavaSortLab.Entry> byKey = Comparator.comparingInt(JavaSortLab.Entry::key);
        for (int trial = 0; trial < 800; trial++) {
            int[] values = new int[random.nextInt(65)]; for (int i = 0; i < values.length; i++) values[i] = random.nextInt(41) - 20;
            checkAll(values, true);
            JavaSortLab.Entry[] objects = new JavaSortLab.Entry[values.length];
            for (int i = 0; i < values.length; i++) objects[i] = new JavaSortLab.Entry(values[i], i);
            JavaSortLab.Entry[] actual = objects.clone(), expected = objects.clone(); Arrays.sort(expected, byKey); SortingAlgorithms.stableMerge(actual, byKey);
            equal(Arrays.equals(actual, expected), true);
            for (int i = 1; i < actual.length; i++) if (actual[i - 1].key() == actual[i].key()) equal(actual[i - 1].originalOrder() < actual[i].originalOrder(), true);
            List<JavaSortLab.Entry> list = new ArrayList<>(List.of(objects)); Collections.sort(list, byKey); equal(list, List.of(expected));
            double[] fractions = new double[random.nextInt(65)]; for (int i = 0; i < fractions.length; i++) fractions[i] = random.nextDouble();
            double[] wanted = fractions.clone(); Arrays.sort(wanted); DistributionSorts.bucketSort(fractions, Math.max(1, fractions.length)); equal(Arrays.equals(fractions, wanted), true);
        }
        for (int[] fixture : new int[][]{{}, {1}, {4, 3, 2, 1}, {1, 2, 3, 4}, {2, 2, 2, 2}, {Integer.MAX_VALUE, Integer.MIN_VALUE, 0, -1, 1}}) checkAll(fixture, fixture.length == 0 || (long) Arrays.stream(fixture).max().orElse(0) - Arrays.stream(fixture).min().orElse(0) < 1024);
        for (int trial = 0; trial < 200; trial++) {
            int[] arbitrary = new int[random.nextInt(65)]; for (int i = 0; i < arbitrary.length; i++) arbitrary[i] = random.nextInt(); checkAll(arbitrary, false);
        }
        double[] zeros = {0.0, -0.0, Math.nextDown(1.0), .5}; double[] wanted = zeros.clone(); Arrays.sort(wanted); DistributionSorts.bucketSort(zeros, 4); equal(Arrays.equals(zeros, wanted), true);
        for (double bad : new double[]{-1, 1, Double.NaN, Double.POSITIVE_INFINITY}) {
            try { DistributionSorts.bucketSort(new double[]{bad}, 1); throw new AssertionError(); } catch (IllegalArgumentException expected) { checks++; }
        }
        int[] extreme = {Integer.MIN_VALUE, Integer.MAX_VALUE}, saved = extreme.clone();
        try { DistributionSorts.countingSort(extreme, 1024); throw new AssertionError(); } catch (IllegalArgumentException expected) { checks++; }
        equal(Arrays.equals(extreme, saved), true);
        JavaSortLab.Entry[] ordered = new JavaSortLab.Entry[4096]; for (int i = 0; i < ordered.length; i++) ordered[i] = new JavaSortLab.Entry(i, i);
        int[] comparisons = {0}; SortingAlgorithms.stableMerge(ordered, (a, b) -> { comparisons[0]++; return Integer.compare(a.key(), b.key()); });
        equal(comparisons[0] <= 2 * ordered.length, true); // Observable linear-comparison adaptation on already sorted input.
        List<Integer> fixed = Arrays.asList(3, 1, 2); Collections.sort(fixed); equal(fixed, List.of(1, 2, 3));
        try { Collections.sort(List.of(3, 1, 2)); throw new AssertionError(); } catch (UnsupportedOperationException expected) { checks++; }
        int[] longEqual = new int[100000]; Arrays.fill(longEqual, 7); PartitionSorts.randomizedQuickSort(longEqual, 42); equal(longEqual[99999], 7);
        int[] orderedInts = new int[3000]; for (int i = 0; i < orderedInts.length; i++) orderedInts[i] = i;
        PartitionSorts.quickSortLomuto(orderedInts); equal(orderedInts[2999], 2999); // Worst pivot pattern with bounded recursion.
        System.out.println("Sorting / observable stability / library contract checks passed: " + checks);
    }
}
