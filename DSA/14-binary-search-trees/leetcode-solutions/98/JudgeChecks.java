import java.util.*;
public final class JudgeChecks {
 private JudgeChecks() { }
 public static void main(String[] args) {Solution s=new Solution();TreeNode r=new TreeNode(0);r.left=new TreeNode(Integer.MIN_VALUE);r.right=new TreeNode(Integer.MAX_VALUE);if(!s.isValidBST(r))throw new AssertionError();r.right.left=new TreeNode(-1);if(s.isValidBST(r))throw new AssertionError();System.out.println("BST adapter 98 interface checks passed");}
}
