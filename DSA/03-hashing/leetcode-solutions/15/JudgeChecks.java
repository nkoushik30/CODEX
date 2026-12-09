import java.util.*;
public final class JudgeChecks {
    private JudgeChecks() { }
    public static void main(String[] args) { Solution s=new Solution(); if(!s.threeSum(new int[]{-1,0,1,2,-1,-4}).equals(List.of(List.of(-1,-1,2),List.of(-1,0,1)))) throw new AssertionError(); System.out.println("Hash adapter 15 interface checks passed"); }
}
