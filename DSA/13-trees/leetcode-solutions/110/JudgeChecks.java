public final class JudgeChecks {
 private JudgeChecks() { }
 public static void main(String[] args) {Solution s=new Solution();TreeNode root=new TreeNode(1);root.left=new TreeNode(2);root.left.left=new TreeNode(3);if(s.isBalanced(root)||!s.isBalanced(null))throw new AssertionError();System.out.println("Tree metric adapter 110 interface checks passed");}
}
