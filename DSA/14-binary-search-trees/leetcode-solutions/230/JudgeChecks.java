import java.util.*;
public final class JudgeChecks {
 private JudgeChecks() { }
 public static void main(String[] args) {Solution s=new Solution();TreeNode r=new TreeNode(2);r.left=new TreeNode(1);r.right=new TreeNode(3);if(s.kthSmallest(r,1)!=1||s.kthSmallest(r,3)!=3)throw new AssertionError();System.out.println("BST adapter 230 interface checks passed");}
}
