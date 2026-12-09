public final class JudgeChecks {
 private JudgeChecks() { }
 public static void main(String[] args) {Solution s=new Solution();TreeNode root=new TreeNode(1);root.left=new TreeNode(2);root.left.left=new TreeNode(3);if(s.maxDepth(root)!=3||s.maxDepth(null)!=0)throw new AssertionError();System.out.println("Tree metric adapter 104 interface checks passed");}
}
