import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;

/** Window algorithms with explicit monotonicity, alphabet and arithmetic contracts. */
public final class WindowApplications {
    private WindowApplications() { }
    /** Nonnegative values; target<=0 allows empty length0; no positive-target answer also returns0. */
    public static int minimumLengthNonnegative(int[] values, long target) {
        for (int value : values) if (value < 0) throw new IllegalArgumentException("nonnegative values required");
        if (target <= 0) return 0;
        long sum = 0; int left = 0, best = 0;
        for (int right = 0; right < values.length; right++) {
            sum += values[right];
            while (sum >= target) { int length = right - left + 1; best = best == 0 ? length : Math.min(best, length); sum -= values[left++]; }
        }
        return best;
    }
    /** Counts nonempty ranges; a negative distinct bound has zero qualifying ranges. */
    public static long countAtMostDistinct(int[] values, int bound) {
        if (bound < 0) return 0;
        Map<Integer,Integer> counts = new HashMap<>(); int left = 0; long answer = 0;
        for (int right = 0; right < values.length; right++) {
            counts.merge(values[right], 1, Integer::sum);
            while (counts.size() > bound) {
                int value = values[left++], next = counts.get(value) - 1;
                if (next == 0) counts.remove(value); else counts.put(value, next);
            }
            answer += right - left + 1;
        }
        return answer;
    }
    public static long countExactlyDistinct(int[] values, int distinct) {
        return distinct <= 0 ? 0 : countAtMostDistinct(values, distinct) - countAtMostDistinct(values, distinct - 1);
    }
    /** Strictly positive ints; count products < threshold without overflowing a long. */
    public static long countProductLessThan(int[] values, long threshold) {
        for (int value : values) if (value <= 0) throw new IllegalArgumentException("strictly positive values required");
        if (threshold <= 1) return 0;
        long product = 1, answer = 0; int left = 0;
        for (int right = 0; right < values.length; right++) {
            int value = values[right];
            if (value >= threshold) { product = 1; left = right + 1; continue; }
            while (left < right && product > (threshold - 1) / value) product /= values[left++];
            product *= value; // The predivision guard proves product <= threshold-1 <= Long.MAX_VALUE.
            answer += right - left + 1;
        }
        return answer;
    }
    /** Some fixed-size unit window is a permutation; empty pattern matches a boundary. */
    public static boolean containsPermutation(String pattern, String text) {
        return visitPermutationStarts(pattern, text, ignored -> true);
    }
    public static java.util.List<Integer> permutationStarts(String pattern, String text) {
        java.util.List<Integer> starts = new java.util.ArrayList<>();
        visitPermutationStarts(pattern, text, index -> { starts.add(index); return false; });
        return java.util.List.copyOf(starts);
    }
    /** Returns true only if the visitor requested early termination. */
    private static boolean visitPermutationStarts(String pattern, String text, java.util.function.IntPredicate visitor) {
        if (pattern.isEmpty()) {
            for (int i = 0; i <= text.length(); i++) if (visitor.test(i)) return true;
            return false;
        }
        if (pattern.length() > text.length()) return false;
        int[] need = new int[Character.MAX_VALUE + 1];
        for (int i = 0; i < pattern.length(); i++) need[pattern.charAt(i)]++;
        int left = 0, remaining = pattern.length();
        for (int right = 0; right < text.length(); right++) {
            char incoming = text.charAt(right);
            if (need[incoming] > 0) remaining--;
            need[incoming]--;
            if (right - left + 1 > pattern.length()) {
                char outgoing = text.charAt(left++);
                if (++need[outgoing] > 0) remaining++;
            }
            if (remaining == 0 && right - left + 1 == pattern.length() && visitor.test(left)) return true;
        }
        return false;
    }
    public static int[] windowMax(int[] values, int window) { return extrema(values, window, true); }
    public static int[] windowMin(int[] values, int window) { return extrema(values, window, false); }
    private static int[] extrema(int[] values, int window, boolean maximum) {
        if (window <= 0 || window > values.length) throw new IllegalArgumentException("invalid window size");
        int[] answer = new int[values.length - window + 1]; Deque<Integer> candidates = new ArrayDeque<>();
        for (int right = 0; right < values.length; right++) {
            while (!candidates.isEmpty() && candidates.peekFirst() <= right - window) candidates.removeFirst();
            while (!candidates.isEmpty() && (maximum ? values[candidates.peekLast()] <= values[right] : values[candidates.peekLast()] >= values[right])) candidates.removeLast();
            candidates.addLast(right);
            if (right >= window - 1) answer[right - window + 1] = values[candidates.peekFirst()];
        }
        return answer;
    }
    /** Arbitrary signed ints, nonempty ranges; no qualifying range returns0. */
    public static int shortestSignedAtLeast(int[] values, long target) {
        long[] prefix = new long[Math.addExact(values.length, 1)];
        for (int i = 0; i < values.length; i++) prefix[i + 1] = prefix[i] + values[i];
        Deque<Integer> candidates = new ArrayDeque<>(); int best = 0;
        for (int end = 0; end < prefix.length; end++) {
            while (!candidates.isEmpty() && prefix[end] - prefix[candidates.peekFirst()] >= target) {
                int length = end - candidates.removeFirst(); best = best == 0 ? length : Math.min(best, length);
            }
            while (!candidates.isEmpty() && prefix[candidates.peekLast()] >= prefix[end]) candidates.removeLast();
            candidates.addLast(end);
        }
        return best;
    }
    public static void main(String[] args) {
        System.out.println(minimumLengthNonnegative(new int[]{2, 3, 1, 2, 4, 3}, 7));
        System.out.println(countExactlyDistinct(new int[]{1, 2, 1}, 2));
        System.out.println(countProductLessThan(new int[]{10, 5, 2, 6}, 100));
        System.out.println(containsPermutation("ab", "eidbaooo"));
        System.out.println(java.util.Arrays.toString(windowMax(new int[]{1, 3, -1, -3, 5, 3, 6, 7}, 3)));
        System.out.println(shortestSignedAtLeast(new int[]{1, -1, 5}, 5));
    }
}
