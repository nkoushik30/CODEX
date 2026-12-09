import java.util.HashMap;
import java.util.Map;

public final class PrefixPatterns {
    private PrefixPatterns() { }
    public static long[] prefix(int[] a) {
        long[] p=new long[Math.addExact(a.length,1)];
        for(int i=0;i<a.length;i++)p[i+1]=p[i]+a[i];
        return p;
    }
    /** Half-open range sum [left,right). */
    public static long rangeSum(long[] p,int left,int right) {
        if(left<0||right<left||right>=p.length)throw new IndexOutOfBoundsException();
        return p[right]-p[left];
    }
    /** Counts subarrays whose sum is target; supports negative values. */
    public static long countSubarrays(int[] a,long target) {
        Map<Long,Long> seen=new HashMap<>(); seen.put(0L,1L);
        long sum=0,count=0;
        for(int x:a) {
            sum+=x;
            try { count+=seen.getOrDefault(Math.subtractExact(sum,target),0L); }
            catch(ArithmeticException impossiblePrefix) { /* Mathematical wanted prefix is outside long. */ }
            seen.merge(sum,1L,Long::sum);
        }
        return count;
    }
    public static void main(String[] args) {
        if(rangeSum(prefix(new int[]{3,-2,4}),1,3)!=2)throw new AssertionError();
        if(countSubarrays(new int[]{1,-1,0},0)!=3)throw new AssertionError();
        if(countSubarrays(new int[]{},0)!=0)throw new AssertionError();
        System.out.println("PrefixPatterns checks passed");
    }
}
