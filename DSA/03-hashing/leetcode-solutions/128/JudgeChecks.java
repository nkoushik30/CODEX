import java.util.*;
public final class JudgeChecks {
    private JudgeChecks() { }
    public static void main(String[] args) { Solution s=new Solution(); if(s.longestConsecutive(new int[]{100,4,200,1,3,2})!=4 || s.longestConsecutive(new int[]{Integer.MAX_VALUE,Integer.MIN_VALUE})!=1) throw new AssertionError(); System.out.println("Hash adapter 128 interface checks passed"); }
}
