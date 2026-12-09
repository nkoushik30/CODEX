import java.util.*;
public final class JudgeChecks {
 private JudgeChecks() { }
 public static void main(String[] args) {Solution s=new Solution();if(!Arrays.equals(s.sumOfDistancesInTree(6,new int[][]{{0,1},{0,2},{2,3},{2,4},{2,5}}),new int[]{8,12,6,10,10,10})||!Arrays.equals(s.sumOfDistancesInTree(1,new int[][]{}),new int[]{0}))throw new AssertionError();System.out.println("Tree codec/DP adapter 834 interface checks passed");}
}
