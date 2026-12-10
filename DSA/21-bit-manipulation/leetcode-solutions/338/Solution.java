import java.util.*;
/** Generated without execution checks at user request. */
public final class Solution {
public int[] countBits(int n){return bitCounts(n);}
    public static int[] bitCounts(int n){if(n<0)throw new IllegalArgumentException("nonnegative n");if(n>1_000_000)throw new IllegalStateException("count-table limit");int[] counts=new int[n+1];for(int i=1;i<=n;i++)counts[i]=counts[i>>>1]+(i&1);return counts;}
}
