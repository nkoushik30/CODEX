import java.util.*;
public final class JudgeChecks {
    private JudgeChecks() { }
    public static void main(String[] args) { Solution s=new Solution(); int[] a={1,1,2};int n=s.removeDuplicates(a);if(n!=2 || !Arrays.equals(Arrays.copyOf(a,n),new int[]{1,2})) throw new AssertionError(); System.out.println("Pointer adapter 26 interface checks passed"); }
}
