import java.util.*;
class Solution {
    public List<List<Integer>> subsets(int[] nums) {return h_subsets(nums,1048576);}
    private static void h_outputBudget(int length, int maximumResults) {
        if (maximumResults < 1) throw new IllegalArgumentException("budget must include the empty result");
        int count = 1;
        for (int i = 0; i < length; i++) {
            if (count > maximumResults / 2) throw new IllegalArgumentException("positional output exceeds budget"); count *= 2;
        }
    }
    public static List<List<Integer>> h_subsets(int[] values, int maximumResults) {
        h_outputBudget(values.length, maximumResults); List<List<Integer>> result = new ArrayList<>();
        h_subsetsAt(values, 0, new ArrayList<>(), result); return List.copyOf(result);
    }
    private static void h_subsetsAt(int[] values, int index, List<Integer> path, List<List<Integer>> result) {
        if (index == values.length) { result.add(List.copyOf(path)); return; }
        h_subsetsAt(values, index + 1, path, result);
        path.add(values[index]); h_subsetsAt(values, index + 1, path, result); path.remove(path.size() - 1);
    }
}
