import java.util.*;
class Solution {
    public List<List<Integer>> threeSum(int[] nums) { return h_triplets(nums,0).stream().map(t->List.of(t.first(),t.second(),t.third())).toList(); }
    public record Triple(int first,int second,int third) { }
    public static List<Triple> h_triplets(int[] values, long target) {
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
}
