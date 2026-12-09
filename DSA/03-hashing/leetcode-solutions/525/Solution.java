import java.util.*;
class Solution {
    public int findMaxLength(int[] nums) { return h_longestEqualZeroOne(nums); }
    public static int h_longestEqualZeroOne(int[] bits) {
        Map<Integer,Integer> first = new HashMap<>(); first.put(0, -1); int balance = 0, best = 0;
        for (int i = 0; i < bits.length; i++) {
            if (bits[i] != 0 && bits[i] != 1) throw new IllegalArgumentException("binary values only");
            balance += bits[i] == 0 ? -1 : 1;
            Integer previous = first.putIfAbsent(balance, i);
            if (previous != null) best = Math.max(best, i - previous);
        }
        return best;
    }
}
