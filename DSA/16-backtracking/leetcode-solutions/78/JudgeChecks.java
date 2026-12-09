import java.util.*;
public final class JudgeChecks {
 private JudgeChecks() { }
 public static void main(String[] args) {Solution s=new Solution();if(s.subsets(new int[]{1,2,3}).size()!=8||!s.subsets(new int[]{}).equals(List.of(List.of())))throw new AssertionError();System.out.println("Backtracking adapter 78 interface checks passed");}
}
