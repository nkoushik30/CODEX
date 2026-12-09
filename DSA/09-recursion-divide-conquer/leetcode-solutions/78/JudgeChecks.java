import java.util.*;
public final class JudgeChecks {
    private JudgeChecks() { }
    public static void main(String[] args) {Solution s=new Solution();if(!s.subsets(new int[]{1,2}).equals(List.of(List.of(),List.of(2),List.of(1),List.of(1,2)))||!s.subsets(new int[]{}).equals(List.of(List.of())))throw new AssertionError();System.out.println("Recursion adapter 78 interface checks passed");}
}
