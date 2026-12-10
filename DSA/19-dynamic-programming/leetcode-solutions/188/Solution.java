import java.util.*;
import java.math.BigInteger;
public final class Solution {
public int maxProfit(int k,int[] prices){return Math.toIntExact(atMost(prices,k));}
private static final long IMPOSSIBLE=Long.MIN_VALUE;
    private static void prices(int[] prices){for(int value:prices)if(value<0)throw new IllegalArgumentException("nonnegative prices required");}
    public static long unlimited(int[] prices){prices(prices);long profit=0;for(int i=1;i<prices.length;i++)if(prices[i]>prices[i-1])profit=Math.addExact(profit,(long)prices[i]-prices[i-1]);return profit;}
    public static long atMost(int[] prices,int k){prices(prices);if(k<0)throw new IllegalArgumentException("nonnegative transaction count");if(k==0||prices.length<2)return 0;if(k>=prices.length/2)return unlimited(prices);long[] cash=new long[k+1],holding=new long[k+1];Arrays.fill(holding,IMPOSSIBLE);for(int price:prices)for(int t=k;t>=1;t--){long oldHolding=holding[t];holding[t]=Math.max(oldHolding,cash[t-1]-price);if(oldHolding!=IMPOSSIBLE)cash[t]=Math.max(cash[t],Math.addExact(oldHolding,price));}return cash[k];}
}
