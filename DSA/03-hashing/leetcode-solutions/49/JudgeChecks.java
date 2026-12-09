import java.util.*;
public final class JudgeChecks {
    private JudgeChecks() { }
    public static void main(String[] args) { Solution s=new Solution(); if(!s.groupAnagrams(new String[]{"eat","tea","tan","ate","nat","bat"}).equals(List.of(List.of("eat","tea","ate"),List.of("tan","nat"),List.of("bat")))) throw new AssertionError(); System.out.println("Hash adapter 49 interface checks passed"); }
}
