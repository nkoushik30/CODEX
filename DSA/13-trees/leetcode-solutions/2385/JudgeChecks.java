import java.util.*;
public final class JudgeChecks {
 private JudgeChecks() { }
 public static void main(String[] args) {Solution s=new Solution();TreeNode r=new TreeNode(1);r.left=new TreeNode(2);r.right=new TreeNode(3);if(s.amountOfTime(r,2)!=2||s.amountOfTime(new TreeNode(9),9)!=0)throw new AssertionError();System.out.println("Tree relation/index adapter 2385 interface checks passed");}
}
