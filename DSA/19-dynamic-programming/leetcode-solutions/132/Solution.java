import java.util.*;
import java.math.BigInteger;
public final class Solution {
public int minCut(String s){return minimumCuts(s);}
    private static void cells(int n){if(((long)n+1)*((long)n+1)>4_004_001)throw new IllegalStateException("palindrome DP domain limit exceeded");}

    public static int minimumCuts(String text){int n=text.length();cells(n);if(n==0)return 0;boolean[][] palindrome=new boolean[n][n];for(int i=n-1;i>=0;i--)for(int j=i;j<n;j++)palindrome[i][j]=text.charAt(i)==text.charAt(j)&&(j-i<2||palindrome[i+1][j-1]);int[] cuts=new int[n+1];cuts[0]=-1;for(int end=1;end<=n;end++){cuts[end]=end-1;for(int start=0;start<end;start++)if(palindrome[start][end-1])cuts[end]=Math.min(cuts[end],cuts[start]+1);}return cuts[n];}
}
