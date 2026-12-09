import java.util.*;
public final class JudgeChecks {
 private JudgeChecks() { }
 public static void main(String[] args) {Solution s=new Solution();TreeNode root=new TreeNode(0);root.left=new TreeNode(1);root.right=new TreeNode(2);root.left.right=new TreeNode(9);root.right.left=new TreeNode(3);if(!s.verticalTraversal(root).equals(List.of(List.of(1),List.of(0,3,9),List.of(2))))throw new AssertionError();System.out.println("Tree view adapter 987 interface checks passed");}
}
