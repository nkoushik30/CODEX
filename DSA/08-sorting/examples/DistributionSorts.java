import java.util.ArrayList;
import java.util.List;

/** Non-comparison sorts require explicit domain/memory assumptions. */
public final class DistributionSorts {
    private DistributionSorts() { }
    public static void countingSort(int[] values, int maximumRange) {
        if (maximumRange <= 0) throw new IllegalArgumentException("positive range budget required");
        if (values.length == 0) return;
        int minimum = values[0], maximum = values[0];
        for (int value : values) { minimum = Math.min(minimum, value); maximum = Math.max(maximum, value); }
        long range = (long) maximum - minimum + 1;
        if (range > maximumRange) throw new IllegalArgumentException("key range exceeds caller memory budget");
        int[] offsets = new int[(int) range], output = new int[values.length];
        for (int value : values) offsets[value - minimum]++;
        int total = 0;
        for (int i = 0; i < offsets.length; i++) { int count = offsets[i]; offsets[i] = total; total += count; }
        for (int value : values) output[offsets[value - minimum]++] = value;
        System.arraycopy(output, 0, values, 0, values.length);
    }
    public static void signedRadixSort(int[] values) {
        int[] buffer = new int[values.length], source = values, destination = buffer;
        for (int shift = 0; shift < 32; shift += 8) {
            int[] offsets = new int[256];
            for (int value : source) offsets[((value ^ Integer.MIN_VALUE) >>> shift) & 255]++;
            int total = 0;
            for (int i = 0; i < offsets.length; i++) { int count = offsets[i]; offsets[i] = total; total += count; }
            for (int value : source) destination[offsets[((value ^ Integer.MIN_VALUE) >>> shift) & 255]++] = value;
            int[] swap = source; source = destination; destination = swap;
        }
        if (source != values) System.arraycopy(source, 0, values, 0, values.length);
    }
    /** Java Double.compare order over finite [-0.0,1); bucket count is a caller-selected memory cost. */
    public static void bucketSort(double[] values, int bucketCount) {
        if (bucketCount <= 0) throw new IllegalArgumentException("positive bucket count required");
        for (double value : values) if (!Double.isFinite(value) || value < 0 || value >= 1) throw new IllegalArgumentException("finite 0<=value<1 required");
        List<List<Double>> buckets = new ArrayList<>(bucketCount);
        for (int i = 0; i < bucketCount; i++) buckets.add(new ArrayList<>());
        for (double value : values) buckets.get(Math.min(bucketCount - 1, (int) (value * bucketCount))).add(value);
        int write = 0;
        for (List<Double> bucket : buckets) {
            for (int i = 1; i < bucket.size(); i++) {
                double held = bucket.get(i); int hole = i;
                while (hole > 0 && Double.compare(bucket.get(hole - 1), held) > 0) { bucket.set(hole, bucket.get(hole - 1)); hole--; }
                bucket.set(hole, held);
            }
            for (double value : bucket) values[write++] = value;
        }
    }
    public static void main(String[] args) {
        int[] values = {Integer.MAX_VALUE, -1, 0, Integer.MIN_VALUE, 2}; signedRadixSort(values);
        System.out.println(java.util.Arrays.toString(values));
        double[] fractions = {.78, .17, .39, .26, .72}; bucketSort(fractions, 5); System.out.println(java.util.Arrays.toString(fractions));
    }
}
