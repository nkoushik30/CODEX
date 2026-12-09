import java.util.*;
import java.util.function.LongPredicate;
class Solution {
    public int maxDistance(int[] position,int m) { return Math.toIntExact(h_maximumMinimumDistance(position,m)); }
    public static OptionalLong h_lastFeasible(long low, long high, LongPredicate feasible) {
        if (low < 0 || high < low) throw new IllegalArgumentException("invalid nonnegative bounds");
        java.util.Objects.requireNonNull(feasible);
        if (!feasible.test(low)) return OptionalLong.empty();
        while (low < high) {
            long difference = high - low, middle = low + difference / 2 + difference % 2;
            if (feasible.test(middle)) low = middle; else high = middle - 1;
        }
        return OptionalLong.of(low);
    }
    public static long h_maximumMinimumDistance(int[] positions, int count) {
        if (count < 2 || count > positions.length) throw new IllegalArgumentException("invalid object count");
        int[] sorted = positions.clone(); Arrays.sort(sorted);
        long width = (long) sorted[sorted.length - 1] - sorted[0];
        return h_lastFeasible(0, width, distance -> h_canPlace(sorted, count, distance)).orElseThrow();
    }
    private static boolean h_canPlace(int[] sorted, int count, long distance) {
        int placed = 1, last = sorted[0];
        for (int i = 1; i < sorted.length; i++) if ((long) sorted[i] - last >= distance) {
            placed++; last = sorted[i]; if (placed >= count) return true;
        }
        return false;
    }
}
