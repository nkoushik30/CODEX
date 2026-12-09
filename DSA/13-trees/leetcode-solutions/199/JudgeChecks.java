import java.util.*;
public final class JudgeChecks {
 private JudgeChecks() { }
 public static void main(String[] args) {Solution s=new Solution();TreeNode root=new TreeNode(1);root.left=new TreeNode(2);root.right=new TreeNode(3);root.left.right=new TreeNode(5);if(!s.rightSideView(root).equals(List.of(1,3,5))||!s.rightSideView(null).isEmpty())throw new AssertionError();System.out.println("Tree view adapter 199 interface checks passed");}
}
