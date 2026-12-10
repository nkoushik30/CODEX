import java.util.*;
import java.math.BigInteger;
public final class Solution {
public int longestPalindromeSubseq(String s){return subsequenceLength(s);}
    private static void cells(int n){if(((long)n+1)*((long)n+1)>2_000_000)throw new IllegalStateException("palindrome DP domain limit exceeded");}

    public static int subsequenceLength(String text){int n=text.length();cells(n);if(n==0)return 0;int[][] best=new int[n][n];for(int i=n-1;i>=0;i--){best[i][i]=1;for(int j=i+1;j<n;j++)best[i][j]=text.charAt(i)==text.charAt(j)?2+(j==i+1?0:best[i+1][j-1]):Math.max(best[i+1][j],best[i][j-1]);}return best[0][n-1];}
}
