import java.util.*;
import java.math.BigInteger;
public final class Solution {
public int maxProfit(int[] prices){return Math.toIntExact(single(prices));}

    private static void prices(int[] prices){for(int value:prices)if(value<0)throw new IllegalArgumentException("nonnegative prices required");}
    public static long single(int[] prices){prices(prices);long minimum=Long.MAX_VALUE,best=0;for(int price:prices){minimum=Math.min(minimum,price);best=Math.max(best,price-minimum);}return best;}
}
