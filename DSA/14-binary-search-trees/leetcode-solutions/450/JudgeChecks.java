import java.util.*;
public final class JudgeChecks {
 private JudgeChecks() { }
 public static void main(String[] args) {Solution s=new Solution();TreeNode r=new TreeNode(2),a=new TreeNode(1),b=new TreeNode(3);r.left=a;r.right=b;TreeNode next=s.deleteNode(r,2);if(next!=b||next.left!=a||r.left!=null||r.right!=null||s.deleteNode(next,99)!=next)throw new AssertionError();System.out.println("BST adapter 450 interface checks passed");}
}
