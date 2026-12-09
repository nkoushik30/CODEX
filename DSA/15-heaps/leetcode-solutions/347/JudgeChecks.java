import java.util.*;
public final class JudgeChecks {
 private JudgeChecks() { }
 public static void main(String[] args) {Solution s=new Solution();if(!Arrays.equals(s.topKFrequent(new int[]{1,1,2,2,3},2),new int[]{1,2})||!Arrays.equals(s.topKFrequent(new int[]{3,2,1},2),new int[]{1,2}))throw new AssertionError();System.out.println("Heap adapter 347 interface checks passed");}
}
