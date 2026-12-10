import java.util.*;
import java.math.BigInteger;
public final class Solution {
public int coinChange(int[] coins,int amount){return minimumCoins(coins,amount).orElse(-1);}
public static final int MAX_TARGET=1_000_000;
    private static void target(long target){if(target<0)throw new IllegalArgumentException("nonnegative target/capacity required");if(target>MAX_TARGET)throw new IllegalStateException("numeric table limit exceeded; no partial result");}
    private static int[] coins(int[] input){for(int coin:input)if(coin<=0)throw new IllegalArgumentException("positive denominations required");return Arrays.stream(input).distinct().sorted().toArray();}
    public static OptionalInt minimumCoins(int[] input,int amount){target(amount);int[] coins=coins(input);int[] best=new int[amount+1];Arrays.fill(best,amount+1);best[0]=0;for(int total=1;total<=amount;total++)for(int coin:coins){if(coin>total)break;best[total]=Math.min(best[total],best[total-coin]+1);}return best[amount]>amount?OptionalInt.empty():OptionalInt.of(best[amount]);}
}
