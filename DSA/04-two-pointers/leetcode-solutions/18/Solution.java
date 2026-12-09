import java.util.*;
class Solution {
    public List<List<Integer>> fourSum(int[] nums,int target) { return h_kSum(nums,4,target); }
    public static List<List<Integer>> h_kSum(int[] values, int k, long target) {
        if (k < 2) throw new IllegalArgumentException("k must be at least 2");
        if (k > values.length) return List.of();
        int[] sorted = values.clone(); Arrays.sort(sorted);
        List<List<Integer>> result = new ArrayList<>(); h_search(sorted, 0, k, target, new ArrayList<>(), result);
        return List.copyOf(result);
    }
    private static void h_search(int[] sorted, int start, int k, long target, List<Integer> path, List<List<Integer>> result) {
        if (sorted.length - start < k) return;
        long minimum = 0, maximum = 0;
        for (int offset = 0; offset < k; offset++) { minimum += sorted[start + offset]; maximum += sorted[sorted.length - 1 - offset]; }
        if (target < minimum || target > maximum) return;
        if (k == 2) {
            int left = start, right = sorted.length - 1;
            while (left < right) {
                long sum = (long) sorted[left] + sorted[right];
                if (sum < target) left++;
                else if (sum > target) right--;
                else {
                    List<Integer> tuple = new ArrayList<>(path); tuple.add(sorted[left]); tuple.add(sorted[right]); result.add(List.copyOf(tuple));
                    int low = sorted[left], high = sorted[right];
                    while (left < right && sorted[left] == low) left++;
                    while (left < right && sorted[right] == high) right--;
                }
            }
            return;
        }
        for (int i = start; i <= sorted.length - k; i++) {
            if (i > start && sorted[i] == sorted[i - 1]) continue;
            path.add(sorted[i]); h_search(sorted, i + 1, k - 1, target - sorted[i], path, result); path.remove(path.size() - 1);
        }
    }
}
