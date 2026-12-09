import java.util.*;
public final class JudgeChecks {
    private JudgeChecks() { }
    public static void main(String[] args) { Solution s=new Solution(); if(s.subarraySum(new int[]{1,-1,1},1)!=3 || s.subarraySum(new int[]{0,0,0},0)!=6) throw new AssertionError(); System.out.println("Hash adapter 560 interface checks passed"); }
}
