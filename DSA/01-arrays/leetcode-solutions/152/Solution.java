import java.util.*;

class Solution {
    public int maxProduct(int[] nums) { return Math.toIntExact(maxProductSubarray(nums)); }

    public static long maxProductSubarray(int[] values){
        if(values.length==0)throw new IllegalArgumentException();long maximum=values[0],minimum=values[0],best=values[0];
        for(int i=1;i<values.length;i++){
            long a=Math.multiplyExact(maximum,values[i]),b=Math.multiplyExact(minimum,values[i]);
            maximum=Math.max(values[i],Math.max(a,b));minimum=Math.min(values[i],Math.min(a,b));best=Math.max(best,maximum);
        }
        return best;
    }
}
