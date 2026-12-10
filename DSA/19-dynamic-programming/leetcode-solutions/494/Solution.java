import java.util.*;
import java.math.BigInteger;
public final class Solution {
public int findTargetSumWays(int[] nums,int target){return targetSumWays(nums,target).intValueExact();}
public static final int MAX_TARGET=1_000_000;
    private static void target(long target){if(target<0)throw new IllegalArgumentException("nonnegative target/capacity required");if(target>MAX_TARGET)throw new IllegalStateException("numeric table limit exceeded; no partial result");}
    private static long nonnegative(int[] values){long sum=0;for(int value:values){if(value<0)throw new IllegalArgumentException("nonnegative values required");sum=Math.addExact(sum,value);}return sum;}
    public static BigInteger targetSumWays(int[] values,long wanted){long sum=nonnegative(values);if(wanted< -sum||wanted>sum)return BigInteger.ZERO;long difference=Math.subtractExact(sum,wanted);if((difference&1)!=0)return BigInteger.ZERO;long selected=difference/2;target(selected);int limit=(int)selected;BigInteger[] ways=new BigInteger[limit+1];Arrays.fill(ways,BigInteger.ZERO);ways[0]=BigInteger.ONE;for(int value:values)for(int total=limit;total>=value;total--)ways[total]=ways[total].add(ways[total-value]);return ways[limit];}
}
