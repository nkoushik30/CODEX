import java.util.*;
public final class JudgeChecks {
 private JudgeChecks() { }
 public static void main(String[] args) {Solution s=new Solution();if(s.findKthLargest(new int[]{3,2,1,5,6,4},2)!=5||s.findKthLargest(new int[]{2,2,2},2)!=2)throw new AssertionError();System.out.println("Heap adapter 215 interface checks passed");}
}
