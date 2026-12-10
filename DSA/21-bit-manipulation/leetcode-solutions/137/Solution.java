import java.util.*;
/** Generated without execution checks at user request. */
public final class Solution {
public int singleNumber(int[] nums){return singleTriples(nums);}
    public static int singleTriples(int[] values){if(values.length==0)throw new IllegalArgumentException("nonempty occurrence model");int ones=0,twos=0;for(int value:values){ones=(ones^value)&~twos;twos=(twos^value)&~ones;}return ones;}
}
