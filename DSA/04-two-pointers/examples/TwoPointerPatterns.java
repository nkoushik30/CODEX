import java.util.Arrays;

public final class TwoPointerPatterns {
    private TwoPointerPatterns() { }
    public static boolean hasPairSumSorted(int[] sorted,long target) {
        int left=0,right=sorted.length-1;
        while(left<right) {
            long sum=(long)sorted[left]+sorted[right];
            if(sum==target)return true;
            if(sum<target)left++; else right--;
        }
        return false;
    }
    public static int removeDuplicatesSorted(int[] sorted) {
        if(sorted.length==0)return 0;
        int write=1;
        for(int read=1;read<sorted.length;read++)
            if(sorted[read]!=sorted[write-1])sorted[write++]=sorted[read];
        return write;
    }
    public static void main(String[] args) {
        if(!hasPairSumSorted(new int[]{-2,0,3,8},6))throw new AssertionError();
        int[] a={1,1,2,2,3}; int n=removeDuplicatesSorted(a);
        if(n!=3||!Arrays.equals(Arrays.copyOf(a,n),new int[]{1,2,3}))throw new AssertionError();
        if(hasPairSumSorted(new int[]{},0))throw new AssertionError();
        System.out.println("TwoPointerPatterns checks passed");
    }
}
