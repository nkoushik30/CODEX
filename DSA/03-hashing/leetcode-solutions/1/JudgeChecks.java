import java.util.*;
public final class JudgeChecks {
    private JudgeChecks() { }
    public static void main(String[] args) { Solution s=new Solution(); int[] pair=s.twoSum(new int[]{3,3},6); if(!Arrays.equals(pair,new int[]{0,1})) throw new AssertionError(); System.out.println("Hash adapter 1 interface checks passed"); }
}
