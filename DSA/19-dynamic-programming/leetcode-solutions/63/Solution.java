import java.util.*;
import java.math.BigInteger;
public final class Solution {
public int uniquePathsWithObstacles(int[][] obstacleGrid){boolean[][] blocked=new boolean[obstacleGrid.length][];for(int r=0;r<blocked.length;r++){blocked[r]=new boolean[obstacleGrid[r].length];for(int c=0;c<blocked[r].length;c++){int cell=obstacleGrid[r][c];if(cell!=0&&cell!=1)throw new IllegalArgumentException("binary obstacles required");blocked[r][c]=cell==1;}}return obstaclePaths(blocked).intValueExact();}

    public static BigInteger obstaclePaths(boolean[][] blocked){int cols=blocked.length==0?0:blocked[0].length;for(boolean[] row:blocked)if(row.length!=cols)throw new IllegalArgumentException("rectangular obstacles required");if(blocked.length==0||cols==0)return BigInteger.ZERO;BigInteger[] ways=new BigInteger[cols];Arrays.fill(ways,BigInteger.ZERO);ways[0]=BigInteger.ONE;for(int r=0;r<blocked.length;r++)for(int c=0;c<cols;c++)if(blocked[r][c])ways[c]=BigInteger.ZERO;else if(c>0)ways[c]=ways[c].add(ways[c-1]);return ways[cols-1];}
}
