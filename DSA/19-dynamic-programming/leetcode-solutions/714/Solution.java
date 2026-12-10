import java.util.*;
import java.math.BigInteger;
public final class Solution {
public int maxProfit(int[] prices,int fee){return Math.toIntExact(withFee(prices,fee));}
private static final long IMPOSSIBLE=Long.MIN_VALUE;
    private static void prices(int[] prices){for(int value:prices)if(value<0)throw new IllegalArgumentException("nonnegative prices required");}
    public static long withFee(int[] prices,int fee){prices(prices);if(fee<0)throw new IllegalArgumentException("nonnegative fee");long cash=0,holding=IMPOSSIBLE;for(int price:prices){long oldCash=cash,oldHolding=holding;holding=Math.max(oldHolding,oldCash-price);if(oldHolding!=IMPOSSIBLE)cash=Math.max(oldCash,Math.addExact(oldHolding,(long)price-fee));}return cash;}
}
