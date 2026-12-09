import java.util.Arrays;
import java.util.OptionalInt;

/** Nonnegative jumps/gas/cost, arbitrary ratings; all source arrays unchanged. */
public final class GreedyPaths {
    private GreedyPaths() { }
    private static void nonnegative(int[] values){for(int v:values)if(v<0)throw new IllegalArgumentException("nonnegative values required");}
    /** Empty array has no last position and is defined unreachable. */
    public static boolean canReach(int[] jumps){nonnegative(jumps);long farthest=0;for(int i=0;i<jumps.length&&i<=farthest;i++){farthest=Math.max(farthest,(long)i+jumps[i]);if(farthest>=jumps.length-1L)return true;}return false;}
    /** Minimum edges to last index; empty/unreachable has no result, singleton has zero. */
    public static OptionalInt minimumJumps(int[] jumps){nonnegative(jumps);if(jumps.length==0)return OptionalInt.empty();int count=0;long end=0,farthest=0;for(int i=0;i<jumps.length-1;i++){if(i>farthest)return OptionalInt.empty();farthest=Math.max(farthest,(long)i+jumps[i]);if(i==end){if(farthest==end)return OptionalInt.empty();count++;end=farthest;if(end>=jumps.length-1L)return OptionalInt.of(count);}}return OptionalInt.of(count);}
    /** Any feasible circular start, or absent. Empty has no start. */
    public static OptionalInt gasStart(int[] gas,int[] cost){if(gas.length!=cost.length)throw new IllegalArgumentException("equal lengths required");nonnegative(gas);nonnegative(cost);if(gas.length==0)return OptionalInt.empty();long total=0,tank=0;int start=0;for(int i=0;i<gas.length;i++){long delta=(long)gas[i]-cost[i];total+=delta;tank+=delta;if(tank<0){start=i+1;tank=0;}}return total>=0?OptionalInt.of(start):OptionalInt.empty();}
    /** Minimal per-child positive candies, strict rating comparisons only. */
    public static long[] candy(int[] ratings){long[] answer=new long[ratings.length];Arrays.fill(answer,1);for(int i=1;i<ratings.length;i++)if(ratings[i]>ratings[i-1])answer[i]=answer[i-1]+1;for(int i=ratings.length-2;i>=0;i--)if(ratings[i]>ratings[i+1])answer[i]=Math.max(answer[i],answer[i+1]+1);return answer;}
    public static long candyTotal(int[] ratings){long total=0;for(long count:candy(ratings))total=Math.addExact(total,count);return total;}
    public static void main(String[] args){System.out.println(canReach(new int[]{2,3,1,1,4}));System.out.println(minimumJumps(new int[]{2,3,1,1,4}));System.out.println(gasStart(new int[]{1,2,3,4,5},new int[]{3,4,5,1,2}));System.out.println(Arrays.toString(candy(new int[]{1,0,2})));}
}
