import java.util.*;
import java.math.BigInteger;
public final class Solution {
public boolean canPartition(int[] nums){return equalPartition(nums);}
public static final int MAX_TARGET=1_000_000;
    private static void target(long target){if(target<0)throw new IllegalArgumentException("nonnegative target/capacity required");if(target>MAX_TARGET)throw new IllegalStateException("numeric table limit exceeded; no partial result");}
    private static long nonnegative(int[] values){long sum=0;for(int value:values){if(value<0)throw new IllegalArgumentException("nonnegative values required");sum=Math.addExact(sum,value);}return sum;}
    public static boolean subsetSum(int[] values,int wanted){target(wanted);nonnegative(values);boolean[] reachable=new boolean[wanted+1];reachable[0]=true;for(int value:values)for(int sum=wanted;sum>=value;sum--)reachable[sum]|=reachable[sum-value];return reachable[wanted];}
    public static boolean equalPartition(int[] values){long sum=nonnegative(values);if((sum&1)!=0)return false;target(sum/2);return subsetSum(values,(int)(sum/2));}
}
