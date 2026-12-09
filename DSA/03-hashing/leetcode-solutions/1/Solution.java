import java.util.*;
class Solution {
    public int[] twoSum(int[] nums,int target) { return h_twoSum(nums,target); }
    public static int[] h_twoSum(int[] values,int target) {
        Map<Integer,Integer> firstIndex=new HashMap<>();
        for(int i=0;i<values.length;i++) {
            long need=(long)target-values[i];
            if(need>=Integer.MIN_VALUE&&need<=Integer.MAX_VALUE&&firstIndex.containsKey((int)need))
                return new int[]{firstIndex.get((int)need),i};
            firstIndex.putIfAbsent(values[i],i);
        }
        return new int[0];
    }
}
