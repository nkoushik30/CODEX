import java.util.*;
public final class JudgeChecks {
    private JudgeChecks() { }
    public static void main(String[] args) { Solution s=new Solution(); int[] a={1,3,0,0};s.merge(a,2,new int[]{2,4},2);if(!Arrays.equals(a,new int[]{1,2,3,4})) throw new AssertionError(); System.out.println("Pointer adapter 88 interface checks passed"); }
}
