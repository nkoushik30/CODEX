import java.util.*;
public final class JudgeChecks {
 private JudgeChecks() { }
 public static void main(String[] args) {Solution s=new Solution();TreeNode root=new TreeNode(3);root.left=new TreeNode(2);root.right=new TreeNode(3);root.left.right=new TreeNode(3);root.right.right=new TreeNode(1);if(s.rob(root)!=7||s.rob(null)!=0)throw new AssertionError();System.out.println("Tree codec/DP adapter 337 interface checks passed");}
}
