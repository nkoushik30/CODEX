import java.util.SplittableRandom;

/** Partition result conventions differ; all quicksorts recurse only into the smaller side. */
public final class PartitionSorts {
    private PartitionSorts() { }
    private static void swap(int[] values, int a, int b) { int saved = values[a]; values[a] = values[b]; values[b] = saved; }
    private static void checkRange(int[] values, int low, int high) {
        if (low < 0 || high < low || high >= values.length) throw new IndexOutOfBoundsException();
    }
    /** Final pivot index; left <= pivot, right > pivot. */
    public static int lomutoPartition(int[] values, int low, int high) {
        checkRange(values, low, high); int pivot = values[high], boundary = low;
        for (int scan = low; scan < high; scan++) if (values[scan] <= pivot) swap(values, boundary++, scan);
        swap(values, boundary, high); return boundary;
    }
    /** Split boundary, NOT a final pivot index; nontrivial range returns low<=split<high. */
    public static int hoarePartition(int[] values, int low, int high) {
        checkRange(values, low, high); int pivot = values[low + (high - low) / 2], a = low - 1, b = high + 1;
        while (true) {
            do { a++; } while (values[a] < pivot);
            do { b--; } while (values[b] > pivot);
            if (a >= b) return b;
            swap(values, a, b);
        }
    }
    /** Inclusive equal region; it may be empty if pivot value does not occur. */
    public record EqualRegion(int left, int right) { }
    public static EqualRegion threeWayPartition(int[] values, int low, int high, int pivot) {
        checkRange(values, low, high); int less = low, scan = low, greater = high;
        while (scan <= greater) {
            if (values[scan] < pivot) swap(values, less++, scan++);
            else if (values[scan] > pivot) swap(values, scan, greater--);
            else scan++;
        }
        return new EqualRegion(less, greater);
    }
    public static void quickSortLomuto(int[] values) { lomutoSort(values, 0, values.length - 1); }
    private static void lomutoSort(int[] values, int low, int high) {
        while (low < high) {
            int pivot = lomutoPartition(values, low, high);
            if (pivot - low < high - pivot) { lomutoSort(values, low, pivot - 1); low = pivot + 1; }
            else { lomutoSort(values, pivot + 1, high); high = pivot - 1; }
        }
    }
    public static void quickSortHoare(int[] values) { hoareSort(values, 0, values.length - 1); }
    private static void hoareSort(int[] values, int low, int high) {
        while (low < high) {
            int split = hoarePartition(values, low, high);
            if (split - low < high - split - 1) { hoareSort(values, low, split); low = split + 1; }
            else { hoareSort(values, split + 1, high); high = split; }
        }
    }
    public static void randomizedQuickSort(int[] values, long seed) { randomSort(values, 0, values.length - 1, new SplittableRandom(seed)); }
    private static void randomSort(int[] values, int low, int high, SplittableRandom random) {
        while (low < high) {
            int pivot = values[random.nextInt(low, high + 1)]; EqualRegion equal = threeWayPartition(values, low, high, pivot);
            if (equal.left() - low < high - equal.right()) { randomSort(values, low, equal.left() - 1, random); low = equal.right() + 1; }
            else { randomSort(values, equal.right() + 1, high, random); high = equal.left() - 1; }
        }
    }
    public static void main(String[] args) {
        int[] values = {3, 1, 3, 2, 3, 0}; randomizedQuickSort(values, 42); System.out.println(java.util.Arrays.toString(values));
        int[] partition = {4, 2, 5, 1, 3}; System.out.println(lomutoPartition(partition, 0, partition.length - 1));
        System.out.println(java.util.Arrays.toString(partition));
    }
}
