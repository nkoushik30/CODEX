import java.util.*;
import java.util.function.LongPredicate;
class Solution {
    public int[] searchRange(int[] nums,int target) { return h_firstLast(nums,target); }
    public static int h_lowerBound(int[] a, int target) {
        int lo=0, hi=a.length;
        while (lo<hi) { int mid=lo+(hi-lo)/2; if (a[mid]<target) lo=mid+1; else hi=mid; }
        return lo;
    }
    public static int h_upperBound(int[] a, int target) {
        int lo=0, hi=a.length;
        while (lo<hi) { int mid=lo+(hi-lo)/2; if (a[mid]<=target) lo=mid+1; else hi=mid; }
        return lo;
    }
    public static int h_binaryFirst(int[] sorted, int target) {
        int index = h_lowerBound(sorted, target);
        return index < sorted.length && sorted[index] == target ? index : -1;
    }
    public static int[] h_firstLast(int[] sorted, int target) {
        int first = h_binaryFirst(sorted, target);
        return first < 0 ? new int[]{-1, -1} : new int[]{first, h_upperBound(sorted, target) - 1};
    }
}
