import java.util.*;
public final class JudgeChecks {
 private JudgeChecks() { }
 public static void main(String[] args) {Solution s=new Solution();TreeNode root=new TreeNode(1);root.left=new TreeNode(2);root.right=new TreeNode(3);root.left.left=new TreeNode(4);root.right.right=new TreeNode(5);if(s.widthOfBinaryTree(root)!=4||s.widthOfBinaryTree(null)!=0)throw new AssertionError();System.out.println("Tree view adapter 662 interface checks passed");}
}
