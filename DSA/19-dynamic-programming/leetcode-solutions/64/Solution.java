import java.util.*;
import java.math.BigInteger;
public final class Solution {
public int minPathSum(int[][] grid){return minimumGrid(widen(grid)).orElseThrow(()->new IllegalArgumentException("nonempty grid required")).intValueExact();}
private long[][] widen(int[][] input){long[][] values=new long[input.length][];for(int r=0;r<input.length;r++){values[r]=new long[input[r].length];for(int c=0;c<input[r].length;c++)values[r][c]=input[r][c];}return values;}
    private static int columns(long[][] grid){int cols=grid.length==0?0:grid[0].length;for(long[] row:grid)if(row.length!=cols)throw new IllegalArgumentException("rectangular grid required");return cols;}
    public static Optional<BigInteger> minimumGrid(long[][] grid){int cols=columns(grid);if(grid.length==0||cols==0)return Optional.empty();BigInteger[] best=new BigInteger[cols];for(int r=0;r<grid.length;r++)for(int c=0;c<cols;c++){BigInteger value=BigInteger.valueOf(grid[r][c]);if(r==0&&c==0)best[c]=value;else if(r==0)best[c]=best[c-1].add(value);else if(c==0)best[c]=best[c].add(value);else best[c]=best[c].min(best[c-1]).add(value);}return Optional.of(best[cols-1]);}
}
