import java.math.BigInteger;
import java.util.Arrays;
import java.util.Optional;

/** Right/down grid counts and exact signed path costs; source arrays unchanged. */
public final class DpGrids {
    private DpGrids() { }
    private static int columns(long[][] grid){int cols=grid.length==0?0:grid[0].length;for(long[] row:grid)if(row.length!=cols)throw new IllegalArgumentException("rectangular grid required");return cols;}
    public static BigInteger uniquePaths(int rows,int cols){if(rows<0||cols<0)throw new IllegalArgumentException("nonnegative dimensions");if(rows==0||cols==0)return BigInteger.ZERO;BigInteger[] ways=new BigInteger[cols];Arrays.fill(ways,BigInteger.ONE);for(int r=1;r<rows;r++)for(int c=1;c<cols;c++)ways[c]=ways[c].add(ways[c-1]);return ways[cols-1];}
    /** true means blocked; start/goal blocked have zero paths. */
    public static BigInteger obstaclePaths(boolean[][] blocked){int cols=blocked.length==0?0:blocked[0].length;for(boolean[] row:blocked)if(row.length!=cols)throw new IllegalArgumentException("rectangular obstacles required");if(blocked.length==0||cols==0)return BigInteger.ZERO;BigInteger[] ways=new BigInteger[cols];Arrays.fill(ways,BigInteger.ZERO);ways[0]=BigInteger.ONE;for(int r=0;r<blocked.length;r++)for(int c=0;c<cols;c++)if(blocked[r][c])ways[c]=BigInteger.ZERO;else if(c>0)ways[c]=ways[c].add(ways[c-1]);return ways[cols-1];}
    /** Minimum top-left to bottom-right right/down path, including endpoint values. */
    public static Optional<BigInteger> minimumGrid(long[][] grid){int cols=columns(grid);if(grid.length==0||cols==0)return Optional.empty();BigInteger[] best=new BigInteger[cols];for(int r=0;r<grid.length;r++)for(int c=0;c<cols;c++){BigInteger value=BigInteger.valueOf(grid[r][c]);if(r==0&&c==0)best[c]=value;else if(r==0)best[c]=best[c-1].add(value);else if(c==0)best[c]=best[c].add(value);else best[c]=best[c].min(best[c-1]).add(value);}return Optional.of(best[cols-1]);}
    /** Row r must contain r+1 values; from(r,c) move to(r+1,c)or(r+1,c+1). */
    public static Optional<BigInteger> triangle(long[][] rows){for(int r=0;r<rows.length;r++)if(rows[r].length!=(long)r+1)throw new IllegalArgumentException("triangle row r requires r+1 values");if(rows.length==0)return Optional.empty();BigInteger[] best=new BigInteger[rows.length];for(int c=0;c<best.length;c++)best[c]=BigInteger.valueOf(rows[rows.length-1][c]);for(int r=rows.length-2;r>=0;r--)for(int c=0;c<=r;c++)best[c]=best[c].min(best[c+1]).add(BigInteger.valueOf(rows[r][c]));return Optional.of(best[0]);}
    /** Start anywhere in top row; next row same/adjacent column; finish anywhere in last row. */
    public static Optional<BigInteger> falling(long[][] grid){int cols=columns(grid);if(grid.length==0||cols==0)return Optional.empty();BigInteger[] previous=new BigInteger[cols];for(int c=0;c<cols;c++)previous[c]=BigInteger.valueOf(grid[0][c]);for(int r=1;r<grid.length;r++){BigInteger[] current=new BigInteger[cols];for(int c=0;c<cols;c++){BigInteger best=previous[c];if(c>0)best=best.min(previous[c-1]);if(c+1<cols)best=best.min(previous[c+1]);current[c]=best.add(BigInteger.valueOf(grid[r][c]));}previous=current;}BigInteger best=previous[0];for(BigInteger value:previous)best=best.min(value);return Optional.of(best);}
    public static void main(String[] args){System.out.println(uniquePaths(3,7));System.out.println(obstaclePaths(new boolean[][]{{false,false,false},{false,true,false},{false,false,false}}));System.out.println(minimumGrid(new long[][]{{1,3,1},{1,5,1},{4,2,1}}));System.out.println(triangle(new long[][]{{2},{3,4},{6,5,7},{4,1,8,3}}));System.out.println(falling(new long[][]{{2,1,3},{6,5,4},{7,8,9}}));}
}
