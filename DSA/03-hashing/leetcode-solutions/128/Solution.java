import java.util.*;
class Solution {
    public int longestConsecutive(int[] nums) { return h_longestConsecutive(nums); }
    public static int h_longestConsecutive(int[] values) {
        Set<Integer> set=new HashSet<>(); for(int v:values)set.add(v);
        int best=0;
        for(int v:set) {
            if(v!=Integer.MIN_VALUE&&set.contains(v-1)) continue;
            int length=1, x=v;
            while(x!=Integer.MAX_VALUE&&set.contains(x+1)){x++;length++;}
            best=Math.max(best,length);
        }
        return best;
    }
}
