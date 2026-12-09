import java.math.BigInteger;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Random;
import java.util.Set;

public final class WindowChecks {
    private static int checks;
    private WindowChecks() { }
    private static void equal(Object actual, Object expected) { checks++; if (!actual.equals(expected)) throw new AssertionError(actual + " != " + expected); }
    private static long productOracle(int[] values, long target) {
        long count = 0; BigInteger bound = BigInteger.valueOf(target);
        for (int left = 0; left < values.length; left++) {
            BigInteger product = BigInteger.ONE;
            for (int right = left; right < values.length; right++) {
                product = product.multiply(BigInteger.valueOf(values[right])); if (product.compareTo(bound) < 0) count++;
            }
        }
        return count;
    }
    private static boolean permutationOracle(String pattern, String text) {
        char[] wanted = pattern.toCharArray(); Arrays.sort(wanted);
        for (int start = 0; start <= text.length() - pattern.length(); start++) {
            char[] candidate = text.substring(start, start + pattern.length()).toCharArray(); Arrays.sort(candidate);
            if (Arrays.equals(candidate, wanted)) return true;
        }
        return false;
    }
    private static int signedOracle(int[] values, long target) {
        int best = Integer.MAX_VALUE;
        for (int left = 0; left < values.length; left++) {
            long sum = 0;
            for (int right = left; right < values.length; right++) { sum += values[right]; if (sum >= target) best = Math.min(best, right - left + 1); }
        }
        return best == Integer.MAX_VALUE ? 0 : best;
    }
    public static void main(String[] args) {
        Random random = new Random(7501); char[] alphabet = {'a', 'b', '#', '\0', '\uD83D', '\uDE00'};
        for (int trial = 0; trial < 800; trial++) {
            int[] values = new int[random.nextInt(13)], nonnegative = new int[values.length], positive = new int[values.length];
            for (int i = 0; i < values.length; i++) { values[i] = random.nextInt(15) - 7; nonnegative[i] = random.nextInt(8); positive[i] = 1 + random.nextInt(10); }
            long target = random.nextInt(25) - 5;
            equal(WindowApplications.shortestSignedAtLeast(values, target), signedOracle(values, target));
            equal(WindowApplications.minimumLengthNonnegative(nonnegative, target), target <= 0 ? 0 : signedOracle(nonnegative, target));
            equal(WindowApplications.countProductLessThan(positive, target), productOracle(positive, target));
            for (int k = -1; k <= 5; k++) {
                long atMost = 0, exactly = 0;
                for (int left = 0; left < values.length; left++) {
                    Set<Integer> seen = new HashSet<>();
                    for (int right = left; right < values.length; right++) { seen.add(values[right]); if (seen.size() <= k) atMost++; if (seen.size() == k) exactly++; }
                }
                equal(WindowApplications.countAtMostDistinct(values, k), atMost);
                equal(WindowApplications.countExactlyDistinct(values, k), exactly);
            }
            for (int window = 1; window <= values.length; window++) {
                int[] minima = new int[values.length - window + 1], maxima = minima.clone(); long maxSum = Long.MIN_VALUE;
                for (int start = 0; start < minima.length; start++) {
                    minima[start] = Integer.MAX_VALUE; maxima[start] = Integer.MIN_VALUE; long sum = 0;
                    for (int j = start; j < start + window; j++) { minima[start] = Math.min(minima[start], values[j]); maxima[start] = Math.max(maxima[start], values[j]); sum += values[j]; }
                    maxSum = Math.max(maxSum, sum);
                }
                equal(Arrays.equals(WindowApplications.windowMin(values, window), minima), true);
                equal(Arrays.equals(WindowApplications.windowMax(values, window), maxima), true);
                equal(WindowPatterns.maxFixedWindowSum(values, window), maxSum);
            }
            StringBuilder text = new StringBuilder(), pattern = new StringBuilder();
            for (int i = random.nextInt(12); i > 0; i--) text.append(alphabet[random.nextInt(alphabet.length)]);
            for (int i = random.nextInt(6); i > 0; i--) pattern.append(alphabet[random.nextInt(alphabet.length)]);
            equal(WindowApplications.containsPermutation(pattern.toString(), text.toString()), permutationOracle(pattern.toString(), text.toString()));
            java.util.List<Integer> starts = new java.util.ArrayList<>();
            for (int start = 0; start <= text.length() - pattern.length(); start++)
                if (permutationOracle(pattern.toString(), text.substring(start, start + pattern.length()))) starts.add(start);
            equal(WindowApplications.permutationStarts(pattern.toString(), text.toString()), starts);
            int bound = random.nextInt(5), longest = 0;
            for (int left = 0; left < text.length(); left++) {
                Set<Character> seen = new HashSet<>();
                for (int right = left; right < text.length(); right++) { seen.add(text.charAt(right)); if (seen.size() <= bound) longest = Math.max(longest, right - left + 1); }
            }
            equal(WindowPatterns.longestAtMostKDistinct(text.toString(), bound), longest);
        }
        int[] large = {Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, 1, 2};
        for (long target : new long[]{Long.MIN_VALUE, 0, 1, 2, 100, 4294967294L, Long.MAX_VALUE}) {
            equal(WindowApplications.countProductLessThan(large, target), productOracle(large, target));
            equal(WindowApplications.shortestSignedAtLeast(new int[]{Integer.MIN_VALUE, Integer.MAX_VALUE, 1}, target), signedOracle(new int[]{Integer.MIN_VALUE, Integer.MAX_VALUE, 1}, target));
        }
        equal(WindowApplications.countProductLessThan(new int[]{10, 5, 2, 6}, 100), 8L);
        equal(WindowApplications.shortestSignedAtLeast(new int[]{1, -1, 5}, 5), 1);
        equal(WindowApplications.containsPermutation("", ""), true);
        equal(WindowApplications.containsPermutation("ab", "eidboaoo"), false);
        equal(WindowApplications.countExactlyDistinct(new int[]{1, 1}, 1), 3L);
        equal(WindowPatterns.maxFixedWindowSum(new int[]{-5, -2, -3}, 2), -5L);
        try { WindowApplications.countProductLessThan(new int[]{0}, 100); throw new AssertionError(); } catch (IllegalArgumentException expected) { checks++; }
        try { WindowApplications.minimumLengthNonnegative(new int[]{-1}, 5); throw new AssertionError(); } catch (IllegalArgumentException expected) { checks++; }
        try { WindowApplications.windowMax(new int[]{}, 1); throw new AssertionError(); } catch (IllegalArgumentException expected) { checks++; }
        try { WindowApplications.windowMin(new int[]{1}, 0); throw new AssertionError(); } catch (IllegalArgumentException expected) { checks++; }
        System.out.println("Sliding-window / prefix-deque independent oracle checks passed: " + checks);
    }
}
