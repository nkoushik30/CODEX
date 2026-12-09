import java.util.*;
class Solution {
    public void merge(int[] nums1,int m,int[] nums2,int n) { h_mergeIntoFirst(nums1,m,nums2,n); }
    public static void h_mergeIntoFirst(int[] first, int firstCount, int[] second, int secondCount) {
        if (first == second || firstCount < 0 || secondCount < 0 || secondCount > second.length || firstCount > first.length - secondCount)
            throw new IllegalArgumentException("invalid prefix lengths, capacity or alias");
        int a = firstCount - 1, b = secondCount - 1, write = firstCount + secondCount - 1;
        while (b >= 0) first[write--] = a >= 0 && first[a] > second[b] ? first[a--] : second[b--];
    }
}
