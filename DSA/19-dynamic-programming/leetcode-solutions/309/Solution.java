import java.util.*;
import java.math.BigInteger;
public final class Solution {
public int maxProfit(int[] prices){return Math.toIntExact(withCooldown(prices));}
private static final long IMPOSSIBLE=Long.MIN_VALUE;
    private static void prices(int[] prices){for(int value:prices)if(value<0)throw new IllegalArgumentException("nonnegative prices required");}
    public static long withCooldown(int[] prices){prices(prices);long free=0,sold=IMPOSSIBLE,holding=IMPOSSIBLE;for(int price:prices){long oldFree=free,oldSold=sold,oldHolding=holding;holding=Math.max(oldHolding,oldFree-price);sold=oldHolding==IMPOSSIBLE?IMPOSSIBLE:Math.addExact(oldHolding,price);free=Math.max(oldFree,oldSold);}return Math.max(free,sold);}
}
