import java.util.*;
public final class JudgeChecks {
 private JudgeChecks() { }
 public static void main(String[] args) {Solution s=new Solution();TreeNode r=new TreeNode(1);r.left=new TreeNode(2);if(!s.isSubtree(r,new TreeNode(2))||s.isSubtree(r,new TreeNode(1)))throw new AssertionError();System.out.println("Tree relation/index adapter 572 interface checks passed");}
}
