import java.math.BigInteger;
import java.util.Arrays;
import java.util.OptionalInt;
import java.util.OptionalLong;
import java.util.Random;
import java.util.TreeSet;

public final class SearchChecks {
    private static int checks;
    private SearchChecks() { }
    private static void equal(Object actual, Object expected) { checks++; if (!actual.equals(expected)) throw new AssertionError(actual + " != " + expected); }
    private static int first(int[] values, int target) { for (int i = 0; i < values.length; i++) if (values[i] == target) return i; return -1; }
    private static int[] rotate(int[] sorted, int shift) {
        int[] result = new int[sorted.length]; for (int i = 0; i < result.length; i++) result[i] = sorted[(i + shift) % sorted.length]; return result;
    }
    public static void main(String[] args) {
        Random random = new Random(7701);
        for (int trial = 0; trial < 600; trial++) {
            int[] values = new int[random.nextInt(25)]; for (int i = 0; i < values.length; i++) values[i] = random.nextInt(15) - 7;
            int peak = SearchExtensions.weakPeakIndex(values);
            if (values.length == 0) equal(peak, -1);
            else { equal(peak == 0 || values[peak] >= values[peak - 1], true); equal(peak + 1 == values.length || values[peak] >= values[peak + 1], true); }
            Arrays.sort(values);
            for (int target = -9; target <= 9; target++) {
                int lower = 0, upper = 0, last = -1; for (int i = 0; i < values.length; i++) { if (values[i] < target) lower++; if (values[i] <= target) upper++; if (values[i] == target) last = i; }
                int expected = first(values, target);
                equal(SearchAlgorithms.lowerBound(values, target), lower); equal(SearchAlgorithms.upperBound(values, target), upper);
                equal(SearchExtensions.linearIndex(values, target), expected); equal(SearchExtensions.binaryFirst(values, target), expected);
                equal(SearchExtensions.recursiveBinaryFirst(values, target), expected); equal(SearchExtensions.exponentialFirst(values, target), expected);
                equal(Arrays.equals(SearchExtensions.firstLast(values, target), new int[]{expected, last}), true);
            }
            TreeSet<Integer> distinct = new TreeSet<>(); for (int value : values) distinct.add(value);
            int[] unique = distinct.stream().mapToInt(Integer::intValue).toArray();
            for (int shift = 0; shift < Math.max(1, values.length); shift++) {
                int[] rotated = rotate(values, shift);
                equal(SearchExtensions.minimumRotated(rotated), values.length == 0 ? OptionalInt.empty() : OptionalInt.of(values[0]));
                for (int target = -9; target <= 9; target++) equal(SearchExtensions.rotatedContainsDuplicates(rotated, target), first(rotated, target) >= 0);
            }
            for (int shift = 0; shift < Math.max(1, unique.length); shift++) {
                int[] rotated = rotate(unique, shift);
                for (int target = -9; target <= 9; target++) equal(SearchExtensions.rotatedIndexDistinct(rotated, target), first(rotated, target));
            }
            int length = 1 + random.nextInt(40), plateau = 1 + random.nextInt(length), start = random.nextInt(length - plateau + 1);
            int[] mountain = new int[length];
            for (int i = 0; i < length; i++) mountain[i] = i < start ? i - start : i < start + plateau ? 0 : start + plateau - 1 - i;
            equal(mountain[SearchExtensions.ternaryMaximumIndex(mountain)], 0);
        }
        for (int threshold = 0; threshold <= 300; threshold++) {
            int boundary = threshold;
            equal(SearchExtensions.firstFeasible(0, 300, value -> value >= boundary), OptionalLong.of(threshold));
            equal(SearchExtensions.lastFeasible(0, 300, value -> value <= boundary), OptionalLong.of(threshold));
        }
        equal(SearchExtensions.firstFeasible(0, Long.MAX_VALUE, value -> value == Long.MAX_VALUE), OptionalLong.of(Long.MAX_VALUE));
        equal(SearchExtensions.lastFeasible(0, Long.MAX_VALUE, value -> value < Long.MAX_VALUE), OptionalLong.of(Long.MAX_VALUE - 1));
        equal(SearchExtensions.firstFeasible(0, 100, value -> false), OptionalLong.empty());
        equal(SearchExtensions.lastFeasible(0, 100, value -> false), OptionalLong.empty());
        equal(SearchExtensions.firstFeasible(5, 5, value -> true), OptionalLong.of(5));
        equal(SearchExtensions.lastFeasible(5, 5, value -> true), OptionalLong.of(5));
        for (int i = 0; i < 2000; i++) {
            long value = i == 0 ? Long.MAX_VALUE : random.nextLong() & Long.MAX_VALUE, root = SearchExtensions.floorSqrt(value);
            BigInteger n = BigInteger.valueOf(value), r = BigInteger.valueOf(root);
            equal(r.multiply(r).compareTo(n) <= 0, true); equal(r.add(BigInteger.ONE).pow(2).compareTo(n) > 0, true);
        }
        equal(SearchExtensions.floorSqrt(0), 0L); equal(SearchExtensions.floorSqrt(1), 1L);
        int[] extremes = {Integer.MIN_VALUE, 0, Integer.MAX_VALUE};
        equal(SearchExtensions.exponentialFirst(extremes, Integer.MAX_VALUE), 2);
        equal(SearchExtensions.recursiveBinaryFirst(extremes, Integer.MIN_VALUE), 0);
        equal(SearchExtensions.rotatedIndexDistinct(new int[]{Integer.MAX_VALUE, Integer.MIN_VALUE, 0}, Integer.MIN_VALUE), 1);
        equal(SearchExtensions.ternaryMaximumIndex(new int[]{}), -1);
        try { SearchExtensions.floorSqrt(-1); throw new AssertionError(); } catch (IllegalArgumentException expected) { checks++; }
        try { SearchExtensions.firstFeasible(-1, 2, value -> true); throw new AssertionError(); } catch (IllegalArgumentException expected) { checks++; }
        System.out.println("Search bound / rotated / peak / predicate / sqrt oracle checks passed: " + checks);
    }
}
