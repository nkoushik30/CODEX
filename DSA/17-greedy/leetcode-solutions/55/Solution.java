import java.util.*;
public final class Solution {
public boolean canJump(int[] nums){return canReach(nums);}

    private static void nonnegative(int[] values){for(int v:values)if(v<0)throw new IllegalArgumentException("nonnegative values required");}
    public static boolean canReach(int[] jumps){nonnegative(jumps);long farthest=0;for(int i=0;i<jumps.length&&i<=farthest;i++){farthest=Math.max(farthest,(long)i+jumps[i]);if(farthest>=jumps.length-1L)return true;}return false;}
}
