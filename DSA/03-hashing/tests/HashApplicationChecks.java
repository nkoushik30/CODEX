import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;

public final class HashApplicationChecks {
    private static int checks;
    private HashApplicationChecks() { }
    private static void equal(Object actual, Object expected) {
        checks++; if (!actual.equals(expected)) throw new AssertionError(actual + " != " + expected);
    }
    private static void check(int[] values, long target) {
        long pairs = 0, subarrays = 0; Set<HashApplications.Triple> triples = new HashSet<>();
        for (int i = 0; i < values.length; i++) {
            long sum = 0;
            for (int j = i; j < values.length; j++) { sum += values[j]; if (sum == target) subarrays++; }
            for (int j = i + 1; j < values.length; j++) {
                if ((long) values[i] + values[j] == target) pairs++;
                for (int k = j + 1; k < values.length; k++) if ((long) values[i] + values[j] + values[k] == target) {
                    int[] sorted = {values[i], values[j], values[k]}; Arrays.sort(sorted);
                    triples.add(new HashApplications.Triple(sorted[0], sorted[1], sorted[2]));
                }
            }
        }
        equal(HashApplications.pairCount(values, target), pairs);
        equal(HashApplications.countSubarrays(values, target), subarrays);
        equal(new HashSet<>(HashApplications.triplets(values, target)), triples);
        List<HashApplications.Triple> sorted = new ArrayList<>(triples);
        sorted.sort(Comparator.comparingInt(HashApplications.Triple::first).thenComparingInt(HashApplications.Triple::second).thenComparingInt(HashApplications.Triple::third));
        equal(HashApplications.triplets(values, target), sorted);
        if (target >= Integer.MIN_VALUE && target <= Integer.MAX_VALUE) {
            int[] pair = HashPatterns.twoSum(values, (int) target);
            equal(pair.length == 0, pairs == 0);
            if (pair.length != 0) { equal(pair[0] < pair[1], true); equal((long) values[pair[0]] + values[pair[1]], target); }
        }
        int best = 0;
        for (int value : values) {
            long next = value; int length = 0;
            while (next <= Integer.MAX_VALUE) {
                boolean found = false; for (int candidate : values) found |= candidate == next;
                if (!found) break; length++; next++;
            }
            best = Math.max(best, length);
        }
        equal(HashPatterns.longestConsecutive(values), best);
    }
    public static void main(String[] args) {
        Random random = new Random(7302);
        for (int trial = 0; trial < 1200; trial++) {
            int[] values = new int[random.nextInt(11)];
            for (int i = 0; i < values.length; i++) values[i] = random.nextInt(11) - 5;
            check(values, random.nextInt(21) - 10);
            int[] bits = new int[random.nextInt(12)]; for (int i = 0; i < bits.length; i++) bits[i] = random.nextInt(2);
            int best = 0;
            for (int left = 0; left < bits.length; left++) {
                int zeros = 0, ones = 0;
                for (int right = left; right < bits.length; right++) {
                    if (bits[right] == 0) zeros++; else ones++;
                    if (zeros == ones) best = Math.max(best, right - left + 1);
                }
            }
            equal(HashApplications.longestEqualZeroOne(bits), best);
        }
        for (long target : new long[]{Long.MIN_VALUE, Long.MAX_VALUE, -1, 0, 1, 2L * Integer.MAX_VALUE, 2L * Integer.MIN_VALUE})
            check(new int[]{Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE + 1, 0, 1}, target);
        equal(HashApplications.pairCount(new int[]{3, 3, 3}, 6), 3L);
        equal(HashApplications.countSubarrays(new int[]{0, 0, 0}, 0), 6L);
        equal(HashApplications.countSubarrays(new int[]{1, -1, 1}, 1), 3L);
        equal(HashApplications.groupLowercaseAnagrams(List.of("eat", "tea", "tan", "ate", "nat", "bat", "", "")),
            List.of(List.of("eat", "tea", "ate"), List.of("tan", "nat"), List.of("bat"), List.of("", "")));
        for (int trial = 0; trial < 200; trial++) {
            List<String> words = new ArrayList<>(); Map<String,List<String>> oracle = new java.util.LinkedHashMap<>();
            for (int word = 0; word < 20; word++) {
                StringBuilder text = new StringBuilder(); for (int i = random.nextInt(8); i > 0; i--) text.append((char) ('a' + random.nextInt(4)));
                String value = text.toString(); words.add(value); char[] sorted = value.toCharArray(); Arrays.sort(sorted);
                oracle.computeIfAbsent(new String(sorted), ignored -> new ArrayList<>()).add(value);
            }
            equal(HashApplications.groupLowercaseAnagrams(words), new ArrayList<>(oracle.values()));
        }
        equal(new ArrayList<>(HashApplications.frequencies(new int[]{2, 1, 2}).keySet()), List.of(2, 1));
        try { HashApplications.groupLowercaseAnagrams(List.of("A")); throw new AssertionError(); }
        catch (IllegalArgumentException expected) { checks++; }
        try { HashApplications.longestEqualZeroOne(new int[]{2}); throw new AssertionError(); }
        catch (IllegalArgumentException expected) { checks++; }
        System.out.println("Hash application brute-force oracle checks passed: " + checks);
    }
}
