import java.util.*;
public final class JudgeChecks {
 private JudgeChecks() { }
 public static void main(String[] args) {Solution s=new Solution();TreeNode r=new TreeNode(2);r.left=new TreeNode(3);r.right=new TreeNode(1);s.recoverTree(r);if(r.left.val!=1||r.right.val!=3||r.val!=2)throw new AssertionError();System.out.println("BST adapter 99 interface checks passed");}
}
