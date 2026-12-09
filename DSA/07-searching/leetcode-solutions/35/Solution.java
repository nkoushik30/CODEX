import java.util.*;
import java.util.function.LongPredicate;
class Solution {
    public int searchInsert(int[] nums,int target) { return h_lowerBound(nums,target); }
    public static int h_lowerBound(int[] a, int target) {
        int lo=0, hi=a.length;
        while (lo<hi) { int mid=lo+(hi-lo)/2; if (a[mid]<target) lo=mid+1; else hi=mid; }
        return lo;
    }
}
