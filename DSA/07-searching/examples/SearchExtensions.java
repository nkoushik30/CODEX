import java.util.Arrays;
import java.util.OptionalInt;
import java.util.OptionalLong;
import java.util.function.LongPredicate;

/** Search contracts separate sortedness, monotone feasibility and strict unimodality. */
public final class SearchExtensions {
    private SearchExtensions() { }
    public static int linearIndex(int[] values, int target) {
        for (int i = 0; i < values.length; i++) if (values[i] == target) return i;
        return -1;
    }
    public static int binaryFirst(int[] sorted, int target) {
        int index = SearchAlgorithms.lowerBound(sorted, target);
        return index < sorted.length && sorted[index] == target ? index : -1;
    }
    public static int recursiveBinaryFirst(int[] sorted, int target) {
        int index = recursiveLower(sorted, target, 0, sorted.length);
        return index < sorted.length && sorted[index] == target ? index : -1;
    }
    private static int recursiveLower(int[] sorted, int target, int low, int high) {
        if (low == high) return low;
        int middle = low + (high - low) / 2;
        return sorted[middle] < target ? recursiveLower(sorted, target, middle + 1, high) : recursiveLower(sorted, target, low, middle);
    }
    public static int[] firstLast(int[] sorted, int target) {
        int first = binaryFirst(sorted, target);
        return first < 0 ? new int[]{-1, -1} : new int[]{first, SearchAlgorithms.upperBound(sorted, target) - 1};
    }
    /** Trusted rotation of a strictly increasing array; returns its index or -1. */
    public static int rotatedIndexDistinct(int[] rotated, int target) {
        int left = 0, right = rotated.length - 1;
        while (left <= right) {
            int middle = left + (right - left) / 2;
            if (rotated[middle] == target) return middle;
            if (rotated[left] <= rotated[middle]) {
                if (rotated[left] <= target && target < rotated[middle]) right = middle - 1; else left = middle + 1;
            } else {
                if (rotated[middle] < target && target <= rotated[right]) left = middle + 1; else right = middle - 1;
            }
        }
        return -1;
    }
    public static boolean rotatedContainsDuplicates(int[] rotated, int target) {
        int left = 0, right = rotated.length - 1;
        while (left <= right) {
            int middle = left + (right - left) / 2;
            if (rotated[middle] == target) return true;
            if (rotated[left] == rotated[middle] && rotated[middle] == rotated[right]) { left++; right--; }
            else if (rotated[left] <= rotated[middle]) {
                if (rotated[left] <= target && target < rotated[middle]) right = middle - 1; else left = middle + 1;
            } else {
                if (rotated[middle] < target && target <= rotated[right]) left = middle + 1; else right = middle - 1;
            }
        }
        return false;
    }
    public static OptionalInt minimumRotated(int[] rotated) {
        if (rotated.length == 0) return OptionalInt.empty();
        int left = 0, right = rotated.length - 1;
        while (left < right) {
            int middle = left + (right - left) / 2;
            if (rotated[middle] > rotated[right]) left = middle + 1;
            else if (rotated[middle] < rotated[right]) right = middle;
            else right--;
        }
        return OptionalInt.of(rotated[left]);
    }
    /** Returns a weak local peak (>= existing neighbors); empty returns -1. */
    public static int weakPeakIndex(int[] values) {
        if (values.length == 0) return -1;
        int left = 0, right = values.length - 1;
        while (left < right) {
            int middle = left + (right - left) / 2;
            if (values[middle] < values[middle + 1]) left = middle + 1; else right = middle;
        }
        return left;
    }
    /** Nonnegative integer floor sqrt; division avoids squaring overflow. */
    public static long floorSqrt(long value) {
        if (value < 0) throw new IllegalArgumentException("negative square root");
        long low = 0, high = Math.min(value, 3037000499L);
        while (low < high) {
            long middle = low + (high - low + 1) / 2;
            if (middle <= value / middle) low = middle; else high = middle - 1;
        }
        return low;
    }
    /** Pure false->true predicate on inclusive nonnegative [low,high]. */
    public static OptionalLong firstFeasible(long low, long high, LongPredicate feasible) {
        if (low < 0 || high < low) throw new IllegalArgumentException("invalid nonnegative bounds");
        java.util.Objects.requireNonNull(feasible);
        if (!feasible.test(high)) return OptionalLong.empty();
        while (low < high) {
            long middle = low + (high - low) / 2;
            if (feasible.test(middle)) high = middle; else low = middle + 1;
        }
        return OptionalLong.of(low);
    }
    /** Pure true->false predicate on inclusive nonnegative [low,high]. */
    public static OptionalLong lastFeasible(long low, long high, LongPredicate feasible) {
        if (low < 0 || high < low) throw new IllegalArgumentException("invalid nonnegative bounds");
        java.util.Objects.requireNonNull(feasible);
        if (!feasible.test(low)) return OptionalLong.empty();
        while (low < high) {
            long difference = high - low, middle = low + difference / 2 + difference % 2;
            if (feasible.test(middle)) low = middle; else high = middle - 1;
        }
        return OptionalLong.of(low);
    }
    /** Place count>=2 objects at distinct input positions; duplicate coordinates allow optimum0. */
    public static long maximumMinimumDistance(int[] positions, int count) {
        if (count < 2 || count > positions.length) throw new IllegalArgumentException("invalid object count");
        int[] sorted = positions.clone(); Arrays.sort(sorted);
        long width = (long) sorted[sorted.length - 1] - sorted[0];
        return lastFeasible(0, width, distance -> canPlace(sorted, count, distance)).orElseThrow();
    }
    private static boolean canPlace(int[] sorted, int count, long distance) {
        int placed = 1, last = sorted[0];
        for (int i = 1; i < sorted.length; i++) if ((long) sorted[i] - last >= distance) {
            placed++; last = sorted[i]; if (placed >= count) return true;
        }
        return false;
    }
    /** Finite random-access sorted array; exponential bracketing followed by lower_bound. */
    public static int exponentialFirst(int[] sorted, int target) {
        if (sorted.length == 0) return -1;
        int bound = 1;
        while (bound < sorted.length && sorted[bound] < target) bound = bound > sorted.length / 2 ? sorted.length : bound * 2;
        int low = bound / 2, high = bound >= sorted.length ? sorted.length : bound + 1;
        while (low < high) {
            int middle = low + (high - low) / 2;
            if (sorted[middle] < target) low = middle + 1; else high = middle;
        }
        return low < sorted.length && sorted[low] == target ? low : -1;
    }
    /** Trusted strict increase, optional maximum plateau, strict decrease; returns any maximum. */
    public static int ternaryMaximumIndex(int[] values) {
        if (values.length == 0) return -1;
        int left = 0, right = values.length - 1;
        while (right - left > 3) {
            int third = (right - left) / 3, first = left + third, second = right - third;
            if (values[first] < values[second]) left = first + 1;
            else if (values[first] > values[second]) right = second - 1;
            else { left = first; right = second; }
        }
        int best = left; for (int i = left + 1; i <= right; i++) if (values[i] > values[best]) best = i;
        return best;
    }
    public static void main(String[] args) {
        System.out.println(Arrays.toString(firstLast(new int[]{1, 2, 2, 2, 5}, 2)));
        System.out.println(rotatedIndexDistinct(new int[]{4, 5, 6, 7, 0, 1, 2}, 0));
        System.out.println(minimumRotated(new int[]{2, 2, 2, 0, 1}));
        System.out.println(floorSqrt(Long.MAX_VALUE));
        System.out.println(maximumMinimumDistance(new int[]{1, 2, 3, 4, 7}, 3));
        System.out.println(exponentialFirst(new int[]{1, 2, 2, 5, 9}, 2));
        System.out.println(ternaryMaximumIndex(new int[]{1, 3, 7, 9, 8, 4, 0}));
    }
}
