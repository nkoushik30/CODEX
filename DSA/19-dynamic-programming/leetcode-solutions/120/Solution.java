import java.util.*;
import java.math.BigInteger;
public final class Solution {
public int minimumTotal(List<List<Integer>> values){long[][] rows=new long[values.size()][];for(int r=0;r<rows.length;r++){rows[r]=new long[values.get(r).size()];for(int c=0;c<rows[r].length;c++)rows[r][c]=values.get(r).get(c);}return triangle(rows).orElseThrow(()->new IllegalArgumentException("nonempty triangle required")).intValueExact();}

    public static Optional<BigInteger> triangle(long[][] rows){for(int r=0;r<rows.length;r++)if(rows[r].length!=(long)r+1)throw new IllegalArgumentException("triangle row r requires r+1 values");if(rows.length==0)return Optional.empty();BigInteger[] best=new BigInteger[rows.length];for(int c=0;c<best.length;c++)best[c]=BigInteger.valueOf(rows[rows.length-1][c]);for(int r=rows.length-2;r>=0;r--)for(int c=0;c<=r;c++)best[c]=best[c].min(best[c+1]).add(BigInteger.valueOf(rows[r][c]));return Optional.of(best[0]);}
}
