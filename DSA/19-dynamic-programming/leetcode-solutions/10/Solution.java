import java.util.*;
import java.math.BigInteger;
public final class Solution {
public boolean isMatch(String s,String p){return regex(s,p);}
public static final long MAX_CELLS=2_000_000;
    private static void cells(int n,int m){if(((long)n+1)*((long)m+1)>MAX_CELLS)throw new IllegalStateException("DP cell/work-domain limit exceeded");}

    public static boolean regex(String text,String pattern){int n=text.length(),m=pattern.length();for(int j=0;j<m;j++)if(pattern.charAt(j)=='*'&&(j==0||pattern.charAt(j-1)=='*'))throw new IllegalArgumentException("leading/repeated star invalid");cells(n,m);boolean[] previous=new boolean[m+1];previous[0]=true;for(int j=2;j<=m;j++)if(pattern.charAt(j-1)=='*')previous[j]=previous[j-2];for(int i=1;i<=n;i++){boolean[] current=new boolean[m+1];for(int j=1;j<=m;j++){char p=pattern.charAt(j-1);if(p=='*'){char atom=pattern.charAt(j-2);current[j]=current[j-2]||((atom=='.'||atom==text.charAt(i-1))&&previous[j]);}else current[j]=(p=='.'||p==text.charAt(i-1))&&previous[j-1];}previous=current;}return previous[m];}
}
