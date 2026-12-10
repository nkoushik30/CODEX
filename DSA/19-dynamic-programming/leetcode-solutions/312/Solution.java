import java.util.*;
import java.math.BigInteger;
/** Generated without execution checks at user request. */
public final class Solution {
public int maxCoins(int[] nums){return balloons(nums).coins().intValueExact();}
private static final int MAX_INTERVAL_N=300;
    public record BurstPlan(BigInteger coins,List<Integer> order){public BurstPlan {order=List.copyOf(order);}}
    private record BurstTask(int left,int right,int emit) { }
    private static void interval(int n){if(n>MAX_INTERVAL_N)throw new IllegalStateException("cubic interval teaching limit160 exceeded");}
    public static BurstPlan balloons(int[] values){interval(values.length);for(int value:values)if(value<0)throw new IllegalArgumentException("nonnegative balloons required");int n=values.length;long[] a=new long[n+2];a[0]=a[n+1]=1;for(int i=0;i<n;i++)a[i+1]=values[i];BigInteger[][] best=new BigInteger[n+2][n+2];int[][] last=new int[n+2][n+2];for(int i=0;i<n+1;i++)best[i][i+1]=BigInteger.ZERO;for(int gap=2;gap<n+2;gap++)for(int left=0;left+gap<n+2;left++){int right=left+gap;for(int k=left+1;k<right;k++){BigInteger product=BigInteger.valueOf(a[left]).multiply(BigInteger.valueOf(a[k])).multiply(BigInteger.valueOf(a[right]));BigInteger candidate=best[left][k].add(best[k][right]).add(product);if(best[left][right]==null||candidate.compareTo(best[left][right])>0){best[left][right]=candidate;last[left][right]=k;}}}List<Integer> order=new ArrayList<>();ArrayDeque<BurstTask> tasks=new ArrayDeque<>();tasks.push(new BurstTask(0,n+1,-1));while(!tasks.isEmpty()){BurstTask task=tasks.pop();if(task.emit()>=0)order.add(task.emit());else if(task.right()-task.left()>1){int k=last[task.left()][task.right()];tasks.push(new BurstTask(0,0,k-1));tasks.push(new BurstTask(k,task.right(),-1));tasks.push(new BurstTask(task.left(),k,-1));}}return new BurstPlan(best[0][n+1],order);}
}
