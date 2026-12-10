import java.util.*;
import java.math.BigInteger;
public final class Solution {
public int maxProfit(int[] prices){return Math.toIntExact(unlimited(prices));}

    private static void prices(int[] prices){for(int value:prices)if(value<0)throw new IllegalArgumentException("nonnegative prices required");}
    public static long unlimited(int[] prices){prices(prices);long profit=0;for(int i=1;i<prices.length;i++)if(prices[i]>prices[i-1])profit=Math.addExact(profit,(long)prices[i]-prices[i-1]);return profit;}
}
