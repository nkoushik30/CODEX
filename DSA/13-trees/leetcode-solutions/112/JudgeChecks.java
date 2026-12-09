import java.util.*;
public final class JudgeChecks {
 private JudgeChecks() { }
 public static void main(String[] args) {Solution s=new Solution();TreeNode r=new TreeNode(1);r.left=new TreeNode(2);if(!s.hasPathSum(r,3)||s.hasPathSum(r,1)||s.hasPathSum(null,0))throw new AssertionError();System.out.println("Tree relation/index adapter 112 interface checks passed");}
}
