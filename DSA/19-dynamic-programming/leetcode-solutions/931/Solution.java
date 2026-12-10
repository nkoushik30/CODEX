import java.util.*;
import java.math.BigInteger;
public final class Solution {
public int minFallingPathSum(int[][] matrix){return falling(widen(matrix)).orElseThrow(()->new IllegalArgumentException("nonempty matrix required")).intValueExact();}
private long[][] widen(int[][] input){long[][] values=new long[input.length][];for(int r=0;r<input.length;r++){values[r]=new long[input[r].length];for(int c=0;c<input[r].length;c++)values[r][c]=input[r][c];}return values;}
    private static int columns(long[][] grid){int cols=grid.length==0?0:grid[0].length;for(long[] row:grid)if(row.length!=cols)throw new IllegalArgumentException("rectangular grid required");return cols;}
    public static Optional<BigInteger> falling(long[][] grid){int cols=columns(grid);if(grid.length==0||cols==0)return Optional.empty();BigInteger[] previous=new BigInteger[cols];for(int c=0;c<cols;c++)previous[c]=BigInteger.valueOf(grid[0][c]);for(int r=1;r<grid.length;r++){BigInteger[] current=new BigInteger[cols];for(int c=0;c<cols;c++){BigInteger best=previous[c];if(c>0)best=best.min(previous[c-1]);if(c+1<cols)best=best.min(previous[c+1]);current[c]=best.add(BigInteger.valueOf(grid[r][c]));}previous=current;}BigInteger best=previous[0];for(BigInteger value:previous)best=best.min(value);return Optional.of(best);}
}
