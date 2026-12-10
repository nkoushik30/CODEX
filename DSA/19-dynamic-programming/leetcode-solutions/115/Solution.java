import java.util.*;
import java.math.BigInteger;
public final class Solution {
public int numDistinct(String a,String b){return distinctSubsequences(a,b).intValueExact();}
public static final long MAX_CELLS=2_000_000;
    private static void cells(int n,int m){if(((long)n+1)*((long)m+1)>MAX_CELLS)throw new IllegalStateException("DP cell/work-domain limit exceeded");}

    public static BigInteger distinctSubsequences(String source,String target){int n=source.length(),m=target.length();cells(n,m);BigInteger[] ways=new BigInteger[m+1];Arrays.fill(ways,BigInteger.ZERO);ways[0]=BigInteger.ONE;for(int i=0;i<n;i++)for(int j=m;j>=1;j--)if(source.charAt(i)==target.charAt(j-1))ways[j]=ways[j].add(ways[j-1]);return ways[m];}
}
