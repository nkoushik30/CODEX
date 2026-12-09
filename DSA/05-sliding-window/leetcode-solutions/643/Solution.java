import java.util.*;
class Solution {
    public double findMaxAverage(int[] nums,int k) { return (double)h_maxFixedWindowSum(nums,k)/k; }
    public static long h_maxFixedWindowSum(int[] a,int window) {
        if(window<=0||window>a.length)throw new IllegalArgumentException();
        long sum=0; for(int i=0;i<window;i++)sum+=a[i];
        long best=sum;
        for(int right=window;right<a.length;right++) {
            sum+=a[right]; sum-=a[right-window]; best=Math.max(best,sum);
        }
        return best;
    }
}
