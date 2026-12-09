import java.util.*;
public final class Solution {
public int canCompleteCircuit(int[] gas,int[] cost){return gasStart(gas,cost).orElse(-1);}

    private static void nonnegative(int[] values){for(int v:values)if(v<0)throw new IllegalArgumentException("nonnegative values required");}
    public static OptionalInt gasStart(int[] gas,int[] cost){if(gas.length!=cost.length)throw new IllegalArgumentException("equal lengths required");nonnegative(gas);nonnegative(cost);if(gas.length==0)return OptionalInt.empty();long total=0,tank=0;int start=0;for(int i=0;i<gas.length;i++){long delta=(long)gas[i]-cost[i];total+=delta;tank+=delta;if(tank<0){start=i+1;tank=0;}}return total>=0?OptionalInt.of(start):OptionalInt.empty();}
}
