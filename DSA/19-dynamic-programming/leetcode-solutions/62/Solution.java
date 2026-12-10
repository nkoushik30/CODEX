import java.util.*;
import java.math.BigInteger;
public final class Solution {
public int uniquePaths(int m,int n){return exactPaths(m,n).intValueExact();}

    public static BigInteger exactPaths(int rows,int cols){if(rows<0||cols<0)throw new IllegalArgumentException("nonnegative dimensions");if(rows==0||cols==0)return BigInteger.ZERO;BigInteger[] ways=new BigInteger[cols];Arrays.fill(ways,BigInteger.ONE);for(int r=1;r<rows;r++)for(int c=1;c<cols;c++)ways[c]=ways[c].add(ways[c-1]);return ways[cols-1];}
}
