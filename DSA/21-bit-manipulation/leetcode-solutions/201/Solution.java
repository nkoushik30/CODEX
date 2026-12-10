import java.util.*;
/** Generated without execution checks at user request. */
public final class Solution {
public int rangeBitwiseAnd(int a,int b){return Math.toIntExact(rangeAnd(a,b));}
    private static void word(long value){if(value<0||value>0xffff_ffffL)throw new IllegalArgumentException("unsigned32 domain");}
    public static long rangeAnd(long low,long high){word(low);word(high);if(low>high)throw new IllegalArgumentException("ordered range");int shifts=0;while(low<high){low>>>=1;high>>>=1;shifts++;}return low<<shifts;}
}
