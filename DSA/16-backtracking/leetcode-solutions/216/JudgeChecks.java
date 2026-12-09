import java.util.*;
public final class JudgeChecks {
 private JudgeChecks() { }
 public static void main(String[] args) {Solution s=new Solution();if(!s.combinationSum3(3,7).equals(List.of(List.of(1,2,4)))||!s.combinationSum3(4,1).isEmpty())throw new AssertionError();System.out.println("Backtracking adapter 216 interface checks passed");}
}
