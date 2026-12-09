import java.util.*;
public final class JudgeChecks {
 private JudgeChecks() { }
 public static void main(String[] args) {Solution s=new Solution();TreeNode r=new TreeNode(1);r.left=new TreeNode(2);r.right=new TreeNode(2);if(!s.isSymmetric(r))throw new AssertionError();r.left.left=new TreeNode(3);if(s.isSymmetric(r))throw new AssertionError();System.out.println("Tree relation/index adapter 101 interface checks passed");}
}
