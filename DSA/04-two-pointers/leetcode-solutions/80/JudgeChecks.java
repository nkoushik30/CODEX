import java.util.*;
public final class JudgeChecks {
    private JudgeChecks() { }
    public static void main(String[] args) { Solution s=new Solution(); int[] a={1,1,1,2,2,3};int n=s.removeDuplicates(a);if(n!=5 || !Arrays.equals(Arrays.copyOf(a,n),new int[]{1,1,2,2,3})) throw new AssertionError(); System.out.println("Pointer adapter 80 interface checks passed"); }
}
