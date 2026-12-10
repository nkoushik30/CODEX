import java.math.BigInteger;
import java.util.Arrays;

/** Raw UTF-16 unit DP. Table/work product guard is explicit, not a universal JVM resource guarantee. */
public final class DpText {
    private DpText() { }
    public static final long MAX_CELLS=2_000_000;
    private static void cells(int n,int m){if(((long)n+1)*((long)m+1)>MAX_CELLS)throw new IllegalStateException("DP cell/work-domain limit exceeded");}
    public record Lcs(int length,String sequence){public Lcs {if(length!=sequence.length())throw new IllegalArgumentException("length must match raw UTF-16 units");}}
    public static Lcs lcs(String a,String b){int n=a.length(),m=b.length();cells(n,m);int[][] best=new int[n+1][m+1];for(int i=1;i<=n;i++)for(int j=1;j<=m;j++)best[i][j]=a.charAt(i-1)==b.charAt(j-1)?best[i-1][j-1]+1:Math.max(best[i-1][j],best[i][j-1]);char[] sequence=new char[best[n][m]];int at=sequence.length,i=n,j=m;while(i>0&&j>0){if(a.charAt(i-1)==b.charAt(j-1)){sequence[--at]=a.charAt(i-1);i--;j--;}else if(best[i-1][j]>=best[i][j-1])i--;else j--;}return new Lcs(sequence.length,new String(sequence));}
    public record CommonSubstring(int length,int startA,int startB,String text) { }
    public static CommonSubstring commonSubstring(String a,String b){int n=a.length(),m=b.length();cells(n,m);int[] previous=new int[m+1];int length=0,startA=0,startB=0;for(int i=1;i<=n;i++){int[] current=new int[m+1];for(int j=1;j<=m;j++)if(a.charAt(i-1)==b.charAt(j-1)){current[j]=previous[j-1]+1;if(current[j]>length){length=current[j];startA=i-length;startB=j-length;}}previous=current;}return new CommonSubstring(length,startA,startB,a.substring(startA,startA+length));}
    /** Unit insert/delete/substitute Levenshtein distance, no transposition. */
    public static int editDistance(String a,String b){int n=a.length(),m=b.length();cells(n,m);int[] previous=new int[m+1];for(int j=0;j<=m;j++)previous[j]=j;for(int i=1;i<=n;i++){int[] current=new int[m+1];current[0]=i;for(int j=1;j<=m;j++)current[j]=Math.min(Math.min(previous[j]+1,current[j-1]+1),previous[j-1]+(a.charAt(i-1)==b.charAt(j-1)?0:1));previous=current;}return previous[m];}
    /** Count indexed source subsequences equal to target; empty target has one empty subsequence. */
    public static BigInteger distinctSubsequences(String source,String target){int n=source.length(),m=target.length();cells(n,m);BigInteger[] ways=new BigInteger[m+1];Arrays.fill(ways,BigInteger.ZERO);ways[0]=BigInteger.ONE;for(int i=0;i<n;i++)for(int j=m;j>=1;j--)if(source.charAt(i)==target.charAt(j-1))ways[j]=ways[j].add(ways[j-1]);return ways[m];}
    /** Full-string glob: ? one unit, * any units including zero/newline, no escapes. */
    public static boolean wildcard(String text,String pattern){int n=text.length(),m=pattern.length();cells(n,m);boolean[] previous=new boolean[m+1];previous[0]=true;for(int j=1;j<=m;j++)previous[j]=pattern.charAt(j-1)=='*'&&previous[j-1];for(int i=1;i<=n;i++){boolean[] current=new boolean[m+1];for(int j=1;j<=m;j++){char p=pattern.charAt(j-1);current[j]=p=='*'?current[j-1]||previous[j]:(p=='?'||p==text.charAt(i-1))&&previous[j-1];}previous=current;}return previous[m];}
    /** Full-string regex subset: . one unit, * repeats previous atom, no escapes/alternation/grouping. */
    public static boolean regex(String text,String pattern){int n=text.length(),m=pattern.length();for(int j=0;j<m;j++)if(pattern.charAt(j)=='*'&&(j==0||pattern.charAt(j-1)=='*'))throw new IllegalArgumentException("leading/repeated star invalid");cells(n,m);boolean[] previous=new boolean[m+1];previous[0]=true;for(int j=2;j<=m;j++)if(pattern.charAt(j-1)=='*')previous[j]=previous[j-2];for(int i=1;i<=n;i++){boolean[] current=new boolean[m+1];for(int j=1;j<=m;j++){char p=pattern.charAt(j-1);if(p=='*'){char atom=pattern.charAt(j-2);current[j]=current[j-2]||((atom=='.'||atom==text.charAt(i-1))&&previous[j]);}else current[j]=(p=='.'||p==text.charAt(i-1))&&previous[j-1];}previous=current;}return previous[m];}
    public static void main(String[] args){System.out.println(lcs("abcde","ace"));System.out.println(commonSubstring("xabcd","yabcz"));System.out.println(editDistance("horse","ros"));System.out.println(distinctSubsequences("rabbbit","rabbit"));System.out.println(wildcard("adceb","*a*b"));System.out.println(regex("aab","c*a*b"));}
}
