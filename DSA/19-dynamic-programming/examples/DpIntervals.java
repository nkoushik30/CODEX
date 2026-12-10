import java.math.BigInteger;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Exact interval/partition optimization with immutable witnesses and explicit work domains. */
public final class DpIntervals {
    private DpIntervals() { }
    private static final int MAX_INTERVAL_N=160;
    private static void interval(int n){if(n>MAX_INTERVAL_N)throw new IllegalStateException("cubic interval teaching limit160 exceeded");}
    public record MatrixPlan(BigInteger cost,String parenthesization) { }
    private record Task(int from,int to,String literal) { }
    /** Matrix i has dimensions d[i] by d[i+1]; no matrices when d.length<=1. */
    public static MatrixPlan matrixChain(long[] dimensions){for(long dimension:dimensions)if(dimension<=0)throw new IllegalArgumentException("positive dimensions required");int n=Math.max(0,dimensions.length-1);interval(n);if(n==0)return new MatrixPlan(BigInteger.ZERO,"");BigInteger[][] best=new BigInteger[n][n];int[][] split=new int[n][n];for(int i=0;i<n;i++)best[i][i]=BigInteger.ZERO;for(int length=2;length<=n;length++)for(int i=0;i+length<=n;i++){int j=i+length-1;for(int k=i;k<j;k++){BigInteger merge=BigInteger.valueOf(dimensions[i]).multiply(BigInteger.valueOf(dimensions[k+1])).multiply(BigInteger.valueOf(dimensions[j+1]));BigInteger candidate=best[i][k].add(best[k+1][j]).add(merge);if(best[i][j]==null||candidate.compareTo(best[i][j])<0){best[i][j]=candidate;split[i][j]=k;}}}StringBuilder text=new StringBuilder();ArrayDeque<Task> tasks=new ArrayDeque<>();tasks.push(new Task(0,n-1,null));while(!tasks.isEmpty()){Task task=tasks.pop();if(task.literal()!=null)text.append(task.literal());else if(task.from()==task.to())text.append('A').append(task.from()+1);else{int k=split[task.from()][task.to()];tasks.push(new Task(0,0,")"));tasks.push(new Task(k+1,task.to(),null));tasks.push(new Task(0,0," × "));tasks.push(new Task(task.from(),k,null));tasks.push(new Task(0,0,"("));}}return new MatrixPlan(best[0][n-1],text.toString());}
    public record BurstPlan(BigInteger coins,List<Integer> order){public BurstPlan {order=List.copyOf(order);}}
    private record BurstTask(int left,int right,int emit) { }
    /** Burst every nonnegative balloon; boundary values1, original indices in returned order. */
    public static BurstPlan balloons(int[] values){interval(values.length);for(int value:values)if(value<0)throw new IllegalArgumentException("nonnegative balloons required");int n=values.length;long[] a=new long[n+2];a[0]=a[n+1]=1;for(int i=0;i<n;i++)a[i+1]=values[i];BigInteger[][] best=new BigInteger[n+2][n+2];int[][] last=new int[n+2][n+2];for(int i=0;i<n+1;i++)best[i][i+1]=BigInteger.ZERO;for(int gap=2;gap<n+2;gap++)for(int left=0;left+gap<n+2;left++){int right=left+gap;for(int k=left+1;k<right;k++){BigInteger product=BigInteger.valueOf(a[left]).multiply(BigInteger.valueOf(a[k])).multiply(BigInteger.valueOf(a[right]));BigInteger candidate=best[left][k].add(best[k][right]).add(product);if(best[left][right]==null||candidate.compareTo(best[left][right])>0){best[left][right]=candidate;last[left][right]=k;}}}List<Integer> order=new ArrayList<>();ArrayDeque<BurstTask> tasks=new ArrayDeque<>();tasks.push(new BurstTask(0,n+1,-1));while(!tasks.isEmpty()){BurstTask task=tasks.pop();if(task.emit()>=0)order.add(task.emit());else if(task.right()-task.left()>1){int k=last[task.left()][task.right()];tasks.push(new BurstTask(0,0,k-1));tasks.push(new BurstTask(k,task.right(),-1));tasks.push(new BurstTask(task.left(),k,-1));}}return new BurstPlan(best[0][n+1],order);}
    public record Range(int from,int to) { }
    public record PartitionPlan(BigInteger value,List<Range> blocks){public PartitionPlan {blocks=List.copyOf(blocks);}}
    /** Cover entire array by blocks length1..k, replacing each entry by its block maximum. */
    public static PartitionPlan partitionMaximum(int[] values,int k){if(k<=0)throw new IllegalArgumentException("positive maximum block size");int n=values.length;if((long)n*Math.min(k,n)>2_000_000)throw new IllegalStateException("partition transition-domain limit exceeded");BigInteger[] best=new BigInteger[n+1];int[] parent=new int[n+1];best[0]=BigInteger.ZERO;for(int end=1;end<=n;end++){int maximum=Integer.MIN_VALUE;for(int length=1;length<=k&&length<=end;length++){int start=end-length;maximum=Math.max(maximum,values[start]);BigInteger candidate=best[start].add(BigInteger.valueOf(maximum).multiply(BigInteger.valueOf(length)));if(best[end]==null||candidate.compareTo(best[end])>0){best[end]=candidate;parent[end]=start;}}}List<Range> blocks=new ArrayList<>();for(int end=n;end>0;end=parent[end])blocks.add(new Range(parent[end],end));Collections.reverse(blocks);return new PartitionPlan(best[n],blocks);}
    public static void main(String[] args){System.out.println(matrixChain(new long[]{40,20,30,10,30}));System.out.println(balloons(new int[]{3,1,5,8}));System.out.println(partitionMaximum(new int[]{1,15,7,9,2,5,10},3));}
}
