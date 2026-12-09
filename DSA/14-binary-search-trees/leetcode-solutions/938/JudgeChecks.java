import java.util.*;
public final class JudgeChecks {
 private JudgeChecks() { }
 public static void main(String[] args) {Solution s=new Solution();TreeNode r=new TreeNode(2);r.left=new TreeNode(1);r.right=new TreeNode(3);if(s.rangeSumBST(r,2,3)!=5||s.rangeSumBST(null,1,3)!=0)throw new AssertionError();System.out.println("BST adapter 938 interface checks passed");}
}
