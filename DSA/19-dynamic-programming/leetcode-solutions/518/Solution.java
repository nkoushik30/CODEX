import java.util.*;
import java.math.BigInteger;
public final class Solution {
public int change(int amount,int[] coins){return coinCombinations(coins,amount).intValueExact();}
public static final int MAX_TARGET=1_000_000;
    private static void target(long target){if(target<0)throw new IllegalArgumentException("nonnegative target/capacity required");if(target>MAX_TARGET)throw new IllegalStateException("numeric table limit exceeded; no partial result");}
    private static int[] coins(int[] input){for(int coin:input)if(coin<=0)throw new IllegalArgumentException("positive denominations required");return Arrays.stream(input).distinct().sorted().toArray();}
    public static BigInteger coinCombinations(int[] input,int amount){target(amount);int[] coins=coins(input);BigInteger[] ways=new BigInteger[amount+1];Arrays.fill(ways,BigInteger.ZERO);ways[0]=BigInteger.ONE;for(int coin:coins)for(int total=coin;total<=amount;total++)ways[total]=ways[total].add(ways[total-coin]);return ways[amount];}
}
