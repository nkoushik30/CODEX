import java.util.*;

class Solution {
    public boolean containsDuplicate(int[] nums) { return hasDuplicate(nums); }

    public static boolean hasDuplicate(int[] values){
        Set<Integer> seen=new HashSet<>();for(int value:values)if(!seen.add(value))return true;return false;
    }
}
