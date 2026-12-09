import java.util.*;
public final class JudgeChecks {
    private JudgeChecks() { }
    public static void main(String[] args) { Solution s=new Solution(); if(!s.findAnagrams("cbaebabacd","abc").equals(List.of(0,6)) || !s.findAnagrams("abab","ab").equals(List.of(0,1,2)))throw new AssertionError(); System.out.println("Window adapter 438 interface checks passed"); }
}
