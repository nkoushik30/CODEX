import java.util.*;
import java.math.BigInteger;
public final class Solution {
public int findNumberOfLIS(int[] nums){return nums.length==0?0:countLis(nums).ways().intValueExact();}
public static final int MAX_QUADRATIC_N=5000;
    public record LisCount(int length,BigInteger ways) { }
    private static void quadraticLimit(int n){if(n>MAX_QUADRATIC_N)throw new IllegalStateException("quadratic DP length limit exceeded");}
    public static LisCount countLis(int[] values){quadraticLimit(values.length);if(values.length==0)return new LisCount(0,BigInteger.ONE);int[] length=new int[values.length];BigInteger[] count=new BigInteger[values.length];Arrays.fill(length,1);Arrays.fill(count,BigInteger.ONE);int best=0;for(int i=0;i<values.length;i++){for(int j=0;j<i;j++)if(values[j]<values[i]){int candidate=length[j]+1;if(candidate>length[i]){length[i]=candidate;count[i]=count[j];}else if(candidate==length[i])count[i]=count[i].add(count[j]);}best=Math.max(best,length[i]);}BigInteger ways=BigInteger.ZERO;for(int i=0;i<values.length;i++)if(length[i]==best)ways=ways.add(count[i]);return new LisCount(best,ways);}
}
