import java.util.*;
public final class JudgeChecks {
 private JudgeChecks() { }
 public static void main(String[] args) {Solution s=new Solution();if(!s.partition("aab").equals(List.of(List.of("a","a","b"),List.of("aa","b"))))throw new AssertionError();System.out.println("Backtracking adapter 131 interface checks passed");}
}
