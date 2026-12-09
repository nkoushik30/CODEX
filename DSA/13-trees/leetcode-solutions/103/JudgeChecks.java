import java.util.*;
public final class JudgeChecks {
 private JudgeChecks() { }
 public static void main(String[] args) {Solution s=new Solution();TreeNode root=new TreeNode(1);root.left=new TreeNode(2);root.right=new TreeNode(3);if(!s.zigzagLevelOrder(root).equals(List.of(List.of(1),List.of(3,2)))||!s.zigzagLevelOrder(null).isEmpty())throw new AssertionError();System.out.println("Tree view adapter 103 interface checks passed");}
}
