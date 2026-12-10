import java.util.*;
/** Generated without execution checks at user request. */
public final class Solution {
public int singleNumber(int[] nums){return singlePairs(nums);}
    public static int singlePairs(int[] values){if(values.length==0)throw new IllegalArgumentException("nonempty occurrence model");int answer=0;for(int value:values)answer^=value;return answer;}
}
