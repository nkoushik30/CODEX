public final class WindowPatterns {
    private WindowPatterns() { }
    /** Fixed-size maximum sum; requires 1 <= window <= a.length. */
    public static long maxFixedWindowSum(int[] a,int window) {
        if(window<=0||window>a.length)throw new IllegalArgumentException();
        long sum=0; for(int i=0;i<window;i++)sum+=a[i];
        long best=sum;
        for(int right=window;right<a.length;right++) {
            sum+=a[right]; sum-=a[right-window]; best=Math.max(best,sum);
        }
        return best;
    }
    /** Longest substring with at most k distinct UTF-16 code units. */
    public static int longestAtMostKDistinct(String s,int k) {
        if(k<0)throw new IllegalArgumentException();
        int[] count=new int[Character.MAX_VALUE+1]; int distinct=0,left=0,best=0;
        for(int right=0;right<s.length();right++) {
            if(count[s.charAt(right)]++==0)distinct++;
            while(distinct>k) if(--count[s.charAt(left++)]==0)distinct--;
            best=Math.max(best,right-left+1);
        }
        return best;
    }
    public static void main(String[] args) {
        if(maxFixedWindowSum(new int[]{2,-1,5,1},2)!=6)throw new AssertionError();
        if(longestAtMostKDistinct("eceba",2)!=3)throw new AssertionError();
        if(longestAtMostKDistinct("abc",0)!=0)throw new AssertionError();
        System.out.println("WindowPatterns checks passed");
    }
}
