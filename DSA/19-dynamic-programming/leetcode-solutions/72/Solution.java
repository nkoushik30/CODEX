import java.util.*;
import java.math.BigInteger;
public final class Solution {
public int minDistance(String a,String b){return editDistance(a,b);}
public static final long MAX_CELLS=2_000_000;
    private static void cells(int n,int m){if(((long)n+1)*((long)m+1)>MAX_CELLS)throw new IllegalStateException("DP cell/work-domain limit exceeded");}

    public static int editDistance(String a,String b){int n=a.length(),m=b.length();cells(n,m);int[] previous=new int[m+1];for(int j=0;j<=m;j++)previous[j]=j;for(int i=1;i<=n;i++){int[] current=new int[m+1];current[0]=i;for(int j=1;j<=m;j++)current[j]=Math.min(Math.min(previous[j]+1,current[j-1]+1),previous[j-1]+(a.charAt(i-1)==b.charAt(j-1)?0:1));previous=current;}return previous[m];}
}
