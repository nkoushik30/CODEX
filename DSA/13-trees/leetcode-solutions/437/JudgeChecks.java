import java.util.*;
public final class JudgeChecks {
 private JudgeChecks() { }
 public static void main(String[] args) {Solution s=new Solution();TreeNode r=new TreeNode(0);r.left=new TreeNode(0);r.left.left=new TreeNode(0);if(s.pathSum(r,0)!=6||s.pathSum(null,0)!=0)throw new AssertionError();System.out.println("Tree relation/index adapter 437 interface checks passed");}
}
