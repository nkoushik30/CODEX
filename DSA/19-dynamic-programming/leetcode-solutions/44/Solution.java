import java.util.*;
import java.math.BigInteger;
public final class Solution {
public boolean isMatch(String s,String p){return wildcard(s,p);}
public static final long MAX_CELLS=4_004_001;
    private static void cells(int n,int m){if(((long)n+1)*((long)m+1)>MAX_CELLS)throw new IllegalStateException("DP cell/work-domain limit exceeded");}

    public static boolean wildcard(String text,String pattern){int n=text.length(),m=pattern.length();cells(n,m);boolean[] previous=new boolean[m+1];previous[0]=true;for(int j=1;j<=m;j++)previous[j]=pattern.charAt(j-1)=='*'&&previous[j-1];for(int i=1;i<=n;i++){boolean[] current=new boolean[m+1];for(int j=1;j<=m;j++){char p=pattern.charAt(j-1);current[j]=p=='*'?current[j-1]||previous[j]:(p=='?'||p==text.charAt(i-1))&&previous[j-1];}previous=current;}return previous[m];}
}
