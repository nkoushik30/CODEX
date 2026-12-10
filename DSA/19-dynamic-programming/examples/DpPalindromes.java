/** Raw UTF-16 unit palindromes; source strings are immutable. */
public final class DpPalindromes {
    private DpPalindromes() { }
    private static void cells(int n){if(((long)n+1)*((long)n+1)>2_000_000)throw new IllegalStateException("palindrome DP domain limit exceeded");}
    public static int subsequenceLength(String text){int n=text.length();cells(n);if(n==0)return 0;int[][] best=new int[n][n];for(int i=n-1;i>=0;i--){best[i][i]=1;for(int j=i+1;j<n;j++)best[i][j]=text.charAt(i)==text.charAt(j)?2+(j==i+1?0:best[i+1][j-1]):Math.max(best[i+1][j],best[i][j-1]);}return best[0][n-1];}
    public static int minimumCuts(String text){int n=text.length();cells(n);if(n==0)return 0;boolean[][] palindrome=new boolean[n][n];for(int i=n-1;i>=0;i--)for(int j=i;j<n;j++)palindrome[i][j]=text.charAt(i)==text.charAt(j)&&(j-i<2||palindrome[i+1][j-1]);int[] cuts=new int[n+1];cuts[0]=-1;for(int end=1;end<=n;end++){cuts[end]=end-1;for(int start=0;start<end;start++)if(palindrome[start][end-1])cuts[end]=Math.min(cuts[end],cuts[start]+1);}return cuts[n];}
    public static void main(String[] args){System.out.println(subsequenceLength("bbbab"));System.out.println(minimumCuts("aab"));}
}
