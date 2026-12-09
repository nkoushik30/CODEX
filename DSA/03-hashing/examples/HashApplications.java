import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.HashSet;

/** Hash-based multiplicity, complements, prefix relations and canonical grouping. */
public final class HashApplications {
    private HashApplications() { }
    public static Map<Integer,Integer> frequencies(int[] values) {
        Map<Integer,Integer> result = new LinkedHashMap<>();
        for (int value : values) result.merge(value, 1, Integer::sum);
        return java.util.Collections.unmodifiableMap(result);
    }
    public static long pairCount(int[] values, long target) {
        if (target < 2L * Integer.MIN_VALUE || target > 2L * Integer.MAX_VALUE) return 0;
        Map<Integer,Integer> seen = new HashMap<>(); long count = 0;
        for (int value : values) {
            long wanted = target - value;
            if (wanted >= Integer.MIN_VALUE && wanted <= Integer.MAX_VALUE) count += seen.getOrDefault((int) wanted, 0);
            seen.merge(value, 1, Integer::sum);
        }
        return count;
    }
    public record Triple(int first, int second, int third) { }
    public static List<Triple> triplets(int[] values, long target) {
        if (target < 3L * Integer.MIN_VALUE || target > 3L * Integer.MAX_VALUE) return List.of();
        Set<Triple> found = new HashSet<>();
        for (int i = 0; i < values.length; i++) {
            Set<Integer> seen = new HashSet<>();
            for (int j = i + 1; j < values.length; j++) {
                long wanted = target - values[i] - values[j];
                if (wanted >= Integer.MIN_VALUE && wanted <= Integer.MAX_VALUE && seen.contains((int) wanted)) {
                    int[] sorted = {values[i], values[j], (int) wanted}; Arrays.sort(sorted);
                    found.add(new Triple(sorted[0], sorted[1], sorted[2]));
                }
                seen.add(values[j]);
            }
        }
        List<Triple> answer = new ArrayList<>(found);
        answer.sort(Comparator.comparingInt(Triple::first).thenComparingInt(Triple::second).thenComparingInt(Triple::third));
        return List.copyOf(answer);
    }
    public static long countSubarrays(int[] values, long target) {
        Map<Long,Long> frequency = new HashMap<>(); frequency.put(0L, 1L);
        long prefix = 0, count = 0;
        for (int value : values) {
            prefix += value;
            try { count += frequency.getOrDefault(Math.subtractExact(prefix, target), 0L); }
            catch (ArithmeticException impossiblePrefix) { /* No stored long prefix can equal this mathematical difference. */ }
            frequency.merge(prefix, 1L, Long::sum);
        }
        return count;
    }
    public static int longestEqualZeroOne(int[] bits) {
        Map<Integer,Integer> first = new HashMap<>(); first.put(0, -1); int balance = 0, best = 0;
        for (int i = 0; i < bits.length; i++) {
            if (bits[i] != 0 && bits[i] != 1) throw new IllegalArgumentException("binary values only");
            balance += bits[i] == 0 ? -1 : 1;
            Integer previous = first.putIfAbsent(balance, i);
            if (previous != null) best = Math.max(best, i - previous);
        }
        return best;
    }
    /** Lowercase a..z only, groups and members retain first-appearance order. */
    public static List<List<String>> groupLowercaseAnagrams(List<String> words) {
        Map<String,List<String>> groups = new LinkedHashMap<>();
        for (String word : words) {
            int[] counts = new int[26];
            for (int i = 0; i < word.length(); i++) {
                char symbol = word.charAt(i);
                if (symbol < 'a' || symbol > 'z') throw new IllegalArgumentException("lowercase a..z only");
                counts[symbol - 'a']++;
            }
            String canonical = Arrays.toString(counts);
            groups.computeIfAbsent(canonical, ignored -> new ArrayList<>()).add(word);
        }
        return groups.values().stream().map(List::copyOf).toList();
    }
    public static void main(String[] args) {
        System.out.println(frequencies(new int[]{2, 1, 2}));
        System.out.println(pairCount(new int[]{3, 3, 3}, 6));
        System.out.println(triplets(new int[]{-1, 0, 1, 2, -1, -4}, 0));
        System.out.println(countSubarrays(new int[]{1, -1, 1}, 1));
        System.out.println(longestEqualZeroOne(new int[]{0, 1, 0}));
        System.out.println(groupLowercaseAnagrams(List.of("eat", "tea", "tan", "ate", "nat", "bat")));
    }
}
