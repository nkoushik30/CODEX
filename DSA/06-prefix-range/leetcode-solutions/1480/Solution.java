import java.util.*;
class Solution {
    public int[] runningSum(int[] nums) { long[] sums=h_runningSums(nums); int[] result=new int[sums.length];for(int i=0;i<result.length;i++)result[i]=Math.toIntExact(sums[i]);return result; }
    public static long[] h_runningSums(int[] values) {
        long[] result = new long[values.length]; long sum = 0;
        for (int i = 0; i < values.length; i++) result[i] = sum += values[i];
        return result;
    }
}
