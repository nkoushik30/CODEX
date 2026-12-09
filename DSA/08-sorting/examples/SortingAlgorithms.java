import java.util.Comparator;

/** Original mutable int sorts; mutation does not imply constant auxiliary memory. */
public final class SortingAlgorithms {
    private SortingAlgorithms() { }
    private static void swap(int[] values, int a, int b) { int saved = values[a]; values[a] = values[b]; values[b] = saved; }
    public static void bubbleSort(int[] values) {
        for (int end = values.length - 1; end > 0; end--) {
            boolean changed = false;
            for (int i = 0; i < end; i++) if (values[i] > values[i + 1]) { swap(values, i, i + 1); changed = true; }
            if (!changed) return;
        }
    }
    public static void selectionSort(int[] values) {
        for (int start = 0; start < values.length; start++) {
            int smallest = start;
            for (int i = start + 1; i < values.length; i++) if (values[i] < values[smallest]) smallest = i;
            swap(values, start, smallest);
        }
    }
    public static void insertionSort(int[] values) {
        for (int i = 1; i < values.length; i++) {
            int held = values[i], hole = i;
            while (hole > 0 && values[hole - 1] > held) { values[hole] = values[hole - 1]; hole--; }
            values[hole] = held;
        }
    }
    /** Halving-gap Shell variant; gap sequence determines its complexity. */
    public static void shellSort(int[] values) {
        for (int gap = values.length / 2; gap > 0; gap /= 2) for (int i = gap; i < values.length; i++) {
            int held = values[i], hole = i;
            while (hole >= gap && values[hole - gap] > held) { values[hole] = values[hole - gap]; hole -= gap; }
            values[hole] = held;
        }
    }
    public static void mergeSort(int[] values) { mergeRange(values, new int[values.length], 0, values.length); }
    private static void mergeRange(int[] values, int[] buffer, int low, int high) {
        if (high - low < 2) return;
        int middle = low + (high - low) / 2;
        mergeRange(values, buffer, low, middle); mergeRange(values, buffer, middle, high);
        if (values[middle - 1] <= values[middle]) return;
        merge(values, buffer, low, middle, high);
    }
    public static void merge(int[] values, int[] buffer, int low, int middle, int high) {
        int a = low, b = middle, write = low;
        while (a < middle && b < high) buffer[write++] = values[a] <= values[b] ? values[a++] : values[b++];
        while (a < middle) buffer[write++] = values[a++]; while (b < high) buffer[write++] = values[b++];
        System.arraycopy(buffer, low, values, low, high - low);
    }
    public static <T> void stableMerge(T[] values, Comparator<? super T> comparator) {
        java.util.Objects.requireNonNull(comparator); stableRange(values, values.clone(), 0, values.length, comparator);
    }
    private static <T> void stableRange(T[] values, T[] buffer, int low, int high, Comparator<? super T> order) {
        if (high - low < 2) return;
        int middle = low + (high - low) / 2;
        stableRange(values, buffer, low, middle, order); stableRange(values, buffer, middle, high, order);
        if (order.compare(values[middle - 1], values[middle]) <= 0) return;
        int a = low, b = middle, write = low;
        while (a < middle && b < high) buffer[write++] = order.compare(values[a], values[b]) <= 0 ? values[a++] : values[b++];
        while (a < middle) buffer[write++] = values[a++]; while (b < high) buffer[write++] = values[b++];
        System.arraycopy(buffer, low, values, low, high - low);
    }
    public static void heapSort(int[] values) {
        for (int root = values.length / 2 - 1; root >= 0; root--) sift(values, root, values.length);
        for (int end = values.length - 1; end > 0; end--) { swap(values, 0, end); sift(values, 0, end); }
    }
    private static void sift(int[] values, int root, int size) {
        while (root < size / 2) {
            int child = root * 2 + 1;
            if (child + 1 < size && values[child + 1] > values[child]) child++;
            if (values[root] >= values[child]) return;
            swap(values, root, child); root = child;
        }
    }
    public static void main(String[] args) {
        int[] values = {4, 1, 3, 1}; mergeSort(values); System.out.println(java.util.Arrays.toString(values));
        Integer[] objects = {3, 1, 2}; stableMerge(objects, Comparator.naturalOrder()); System.out.println(java.util.Arrays.toString(objects));
    }
}
