import java.util.*;
public final class JudgeChecks {
 private JudgeChecks() { }
 public static void main(String[] args) {Solution s=new Solution();TreeNode r=new TreeNode(2);r.left=new TreeNode(1);r.right=new TreeNode(3);if(s.lowestCommonAncestor(r,r.left,r.right)!=r||s.lowestCommonAncestor(r,r.left,r.left)!=r.left)throw new AssertionError();System.out.println("BST adapter 235 interface checks passed");}
}
