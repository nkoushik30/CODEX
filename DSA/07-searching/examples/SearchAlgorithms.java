import java.util.Arrays;

public final class SearchAlgorithms {
    private SearchAlgorithms() { }
    public static int lowerBound(int[] a, int target) {
        int lo=0, hi=a.length;
        while (lo<hi) { int mid=lo+(hi-lo)/2; if (a[mid]<target) lo=mid+1; else hi=mid; }
        return lo;
    }
    public static int upperBound(int[] a, int target) {
        int lo=0, hi=a.length;
        while (lo<hi) { int mid=lo+(hi-lo)/2; if (a[mid]<=target) lo=mid+1; else hi=mid; }
        return lo;
    }
    /** Minimum positive integer capacity to ship all weights within days. */
    public static long minCapacity(int[] weights, int days) {
        if (days<=0 || weights.length==0) throw new IllegalArgumentException();
        long lo=0, hi=0;
        for (int w:weights) { if (w<=0) throw new IllegalArgumentException(); lo=Math.max(lo,w); hi+=w; }
        while (lo<hi) {
            long cap=lo+(hi-lo)/2;
            if (canShip(weights,days,cap)) hi=cap; else lo=cap+1;
        }
        return lo;
    }
    private static boolean canShip(int[] weights,int days,long cap) {
        int used=1; long load=0;
        for (int w:weights) { if (load+w>cap) { used++; load=0; } load+=w; }
        return used<=days;
    }
    public static int[] mergeSort(int[] input) { int[] a=input.clone(); sort(a,new int[a.length],0,a.length); return a; }
    private static void sort(int[] a,int[] tmp,int lo,int hi) {
        if (hi-lo<2) return;
        int mid=lo+(hi-lo)/2; sort(a,tmp,lo,mid); sort(a,tmp,mid,hi);
        int i=lo,j=mid,k=lo;
        while(i<mid&&j<hi) tmp[k++]=a[i]<=a[j]?a[i++]:a[j++];
        while(i<mid) tmp[k++]=a[i++]; while(j<hi) tmp[k++]=a[j++];
        System.arraycopy(tmp,lo,a,lo,hi-lo);
    }
    public static void main(String[] args) {
        int[] a={1,2,2,2,5};
        if(lowerBound(a,2)!=1||upperBound(a,2)!=4) throw new AssertionError();
        if(minCapacity(new int[]{1,2,3,1,1},4)!=3) throw new AssertionError();
        if(!Arrays.equals(mergeSort(new int[]{4,1,3,1}),new int[]{1,1,3,4})) throw new AssertionError();
        System.out.println("SearchAlgorithms checks passed");
    }
}
