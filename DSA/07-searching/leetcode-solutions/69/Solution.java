import java.util.*;
import java.util.function.LongPredicate;
class Solution {
    public int mySqrt(int x) { return Math.toIntExact(h_floorSqrt(x)); }
    public static long h_floorSqrt(long value) {
        if (value < 0) throw new IllegalArgumentException("negative square root");
        long low = 0, high = Math.min(value, 3037000499L);
        while (low < high) {
            long middle = low + (high - low + 1) / 2;
            if (middle <= value / middle) low = middle; else high = middle - 1;
        }
        return low;
    }
}
