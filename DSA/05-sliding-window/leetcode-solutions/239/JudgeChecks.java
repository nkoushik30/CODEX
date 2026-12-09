import java.util.*;
public final class JudgeChecks {
    private JudgeChecks() { }
    public static void main(String[] args) { Solution s=new Solution(); if(!Arrays.equals(s.maxSlidingWindow(new int[]{1,3,-1,-3,5,3,6,7},3),new int[]{3,3,5,5,6,7}))throw new AssertionError(); System.out.println("Window adapter 239 interface checks passed"); }
}
