import java.util.Arrays;
import java.util.Random;

public final class AnswerSearchChecks {
    private static int checks;
    private AnswerSearchChecks() { }
    private static void equal(Object actual, Object expected) { checks++; if (!actual.equals(expected)) throw new AssertionError(actual + " != " + expected); }
    private static long bruteCapacity(int[] weights, int days) {
        long best = Long.MAX_VALUE;
        for (int cutMask = 0; cutMask < 1 << (weights.length - 1); cutMask++) if (Integer.bitCount(cutMask) + 1 <= days) {
            long largest = 0, load = 0;
            for (int i = 0; i < weights.length; i++) {
                load += weights[i];
                if (i + 1 == weights.length || (cutMask & 1 << i) != 0) { largest = Math.max(largest, load); load = 0; }
            }
            best = Math.min(best, largest);
        }
        return best;
    }
    private static long bruteDistance(int[] positions, int count) {
        long best = 0;
        for (int mask = 0; mask < 1 << positions.length; mask++) if (Integer.bitCount(mask) == count) {
            long minimum = Long.MAX_VALUE;
            for (int i = 0; i < positions.length; i++) if ((mask & 1 << i) != 0)
                for (int j = i + 1; j < positions.length; j++) if ((mask & 1 << j) != 0) minimum = Math.min(minimum, Math.abs((long) positions[i] - positions[j]));
            best = Math.max(best, minimum);
        }
        return best;
    }
    public static void main(String[] args) {
        Random random = new Random(7702);
        for (int trial = 0; trial < 500; trial++) {
            int[] weights = new int[1 + random.nextInt(9)]; for (int i = 0; i < weights.length; i++) weights[i] = 1 + random.nextInt(20);
            for (int days = 1; days <= weights.length + 2; days++) equal(SearchAlgorithms.minCapacity(weights, days), bruteCapacity(weights, days));
            int[] positions = new int[2 + random.nextInt(8)]; for (int i = 0; i < positions.length; i++) positions[i] = random.nextInt(31) - 15;
            int[] original = positions.clone();
            for (int count = 2; count <= positions.length; count++) equal(SearchExtensions.maximumMinimumDistance(positions, count), bruteDistance(positions, count));
            equal(Arrays.equals(positions, original), true);
        }
        equal(SearchExtensions.maximumMinimumDistance(new int[]{Integer.MIN_VALUE, Integer.MAX_VALUE}, 2), 4294967295L);
        equal(SearchExtensions.maximumMinimumDistance(new int[]{7, 7, 7}, 3), 0L);
        equal(SearchAlgorithms.minCapacity(new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE}, 1), 4294967294L);
        try { SearchExtensions.maximumMinimumDistance(new int[]{1, 2}, 1); throw new AssertionError(); } catch (IllegalArgumentException expected) { checks++; }
        try { SearchAlgorithms.minCapacity(new int[]{0}, 1); throw new AssertionError(); } catch (IllegalArgumentException expected) { checks++; }
        System.out.println("Greedy answer-search exhaustive partition / placement checks passed: " + checks);
    }
}
