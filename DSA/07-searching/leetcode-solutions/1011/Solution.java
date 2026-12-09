import java.util.*;
import java.util.function.LongPredicate;
class Solution {
    public int shipWithinDays(int[] weights,int days) { return Math.toIntExact(h_minCapacity(weights,days)); }
    public static long h_minCapacity(int[] weights, int days) {
        if (days<=0 || weights.length==0) throw new IllegalArgumentException();
        long lo=0, hi=0;
        for (int w:weights) { if (w<=0) throw new IllegalArgumentException(); lo=Math.max(lo,w); hi+=w; }
        while (lo<hi) {
            long cap=lo+(hi-lo)/2;
            if (h_canShip(weights,days,cap)) hi=cap; else lo=cap+1;
        }
        return lo;
    }
    private static boolean h_canShip(int[] weights,int days,long cap) {
        int used=1; long load=0;
        for (int w:weights) { if (load+w>cap) { used++; load=0; } load+=w; }
        return used<=days;
    }
}
