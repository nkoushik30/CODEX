import java.util.*;
public final class Solution {
public int jump(int[] nums){return minimumJumps(nums).orElse(-1);}

    private static void nonnegative(int[] values){for(int v:values)if(v<0)throw new IllegalArgumentException("nonnegative values required");}
    public static OptionalInt minimumJumps(int[] jumps){nonnegative(jumps);if(jumps.length==0)return OptionalInt.empty();int count=0;long end=0,farthest=0;for(int i=0;i<jumps.length-1;i++){if(i>farthest)return OptionalInt.empty();farthest=Math.max(farthest,(long)i+jumps[i]);if(i==end){if(farthest==end)return OptionalInt.empty();count++;end=farthest;if(end>=jumps.length-1L)return OptionalInt.of(count);}}return OptionalInt.of(count);}
}
