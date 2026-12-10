import java.util.*;
import java.math.BigInteger;
/** Generated without execution checks at user request. */
public final class Solution {
public boolean predictTheWinner(int[] nums){long[] values=new long[nums.length];for(int i=0;i<nums.length;i++)values[i]=nums[i];return endpointGame(values).scoreDifference().signum()>=0;}
    public record Game(BigInteger scoreDifference,List<Integer> moves){public Game {moves=List.copyOf(moves);}}
    public static Game endpointGame(long[] values){int n=values.length;if(((long)n+1)*(n+1L)>2_000_000)throw new IllegalStateException("game interval-domain limit exceeded");if(n==0)return new Game(BigInteger.ZERO,List.of());BigInteger[][] best=new BigInteger[n][n];for(int i=n-1;i>=0;i--){best[i][i]=BigInteger.valueOf(values[i]);for(int j=i+1;j<n;j++)best[i][j]=BigInteger.valueOf(values[i]).subtract(best[i+1][j]).max(BigInteger.valueOf(values[j]).subtract(best[i][j-1]));}List<Integer> moves=new ArrayList<>();int left=0,right=n-1;while(left<=right){if(left==right){moves.add(left++);continue;}BigInteger a=BigInteger.valueOf(values[left]).subtract(best[left+1][right]),b=BigInteger.valueOf(values[right]).subtract(best[left][right-1]);if(a.compareTo(b)>=0)moves.add(left++);else moves.add(right--);}return new Game(best[0][n-1],moves);}
}
