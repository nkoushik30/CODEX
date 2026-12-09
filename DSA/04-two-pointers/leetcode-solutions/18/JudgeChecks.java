import java.util.*;
public final class JudgeChecks {
    private JudgeChecks() { }
    public static void main(String[] args) { Solution s=new Solution(); if(!s.fourSum(new int[]{1,0,-1,0,-2,2},0).equals(List.of(List.of(-2,-1,1,2),List.of(-2,0,0,2),List.of(-1,0,0,1)))) throw new AssertionError(); System.out.println("Pointer adapter 18 interface checks passed"); }
}
