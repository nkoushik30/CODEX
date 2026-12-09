public final class JudgeChecks {
 private JudgeChecks() { }
 public static void main(String[] args) {Solution s=new Solution();TreeNode root=new TreeNode(1);root.left=new TreeNode(2);root.left.left=new TreeNode(3);if(s.diameterOfBinaryTree(root)!=2||s.diameterOfBinaryTree(null)!=0)throw new AssertionError();System.out.println("Tree metric adapter 543 interface checks passed");}
}
