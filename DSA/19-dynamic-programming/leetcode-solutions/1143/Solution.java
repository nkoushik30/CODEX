import java.util.*;
import java.math.BigInteger;
public final class Solution {
public int longestCommonSubsequence(String a,String b){return lcs(a,b).length();}
public static final long MAX_CELLS=2_000_000;
    private static void cells(int n,int m){if(((long)n+1)*((long)m+1)>MAX_CELLS)throw new IllegalStateException("DP cell/work-domain limit exceeded");}
    public record Lcs(int length,String sequence){public Lcs {if(length!=sequence.length())throw new IllegalArgumentException("length must match raw UTF-16 units");}}
    public static Lcs lcs(String a,String b){int n=a.length(),m=b.length();cells(n,m);int[][] best=new int[n+1][m+1];for(int i=1;i<=n;i++)for(int j=1;j<=m;j++)best[i][j]=a.charAt(i-1)==b.charAt(j-1)?best[i-1][j-1]+1:Math.max(best[i-1][j],best[i][j-1]);char[] sequence=new char[best[n][m]];int at=sequence.length,i=n,j=m;while(i>0&&j>0){if(a.charAt(i-1)==b.charAt(j-1)){sequence[--at]=a.charAt(i-1);i--;j--;}else if(best[i-1][j]>=best[i][j-1])i--;else j--;}return new Lcs(sequence.length,new String(sequence));}
}
