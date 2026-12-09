import java.util.*;
public final class JudgeChecks {
 private JudgeChecks() { }
 public static void main(String[] args) {Solution s=new Solution();TreeNode root=s.buildTree(new int[]{1,2,3},new int[]{2,1,3});if(root.val!=1||root.left.val!=2||root.right.val!=3)throw new AssertionError();if(s.buildTree(new int[]{},new int[]{})!=null)throw new AssertionError();System.out.println("Tree codec/DP adapter 105 interface checks passed");}
}
