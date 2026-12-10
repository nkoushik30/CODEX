import java.util.*;
/** Generated without execution checks at user request. */
public final class Solution {
public int[] singleNumber(int[] nums){return twoSingles(nums);}
    public static int[] twoSingles(int[] values){int all=0;for(int value:values)all^=value;if(all==0)throw new IllegalArgumentException("distinct exceptional XOR required");int low=all&-all,a=0,b=0;for(int value:values)if((value&low)==0)a^=value;else b^=value;return new int[]{Math.min(a,b),Math.max(a,b)};}
}
