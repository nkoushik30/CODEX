import java.util.*;
public final class JudgeChecks {
 private JudgeChecks() { }
 public static void main(String[] args) {Solution s=new Solution();int[] a={2,1,2},saved=a.clone();if(s.subsetsWithDup(a).size()!=6||!Arrays.equals(a,saved))throw new AssertionError();System.out.println("Backtracking adapter 90 interface checks passed");}
}
