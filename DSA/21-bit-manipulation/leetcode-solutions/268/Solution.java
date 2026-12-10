import java.util.*;
/** Generated without execution checks at user request. */
public final class Solution {
public int missingNumber(int[] nums){return missing(nums);}
    public static int missing(int[] values){int n=values.length,answer=n;for(int i=0;i<n;i++){if(values[i]<0||values[i]>n)throw new IllegalArgumentException("values0..n");answer^=i^values[i];}return answer;}
}
