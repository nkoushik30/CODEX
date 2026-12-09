import java.util.*;
public final class JudgeChecks {
 private JudgeChecks() { }
 public static void main(String[] args) {Solution s=new Solution();TreeNode r=new TreeNode(1);r.left=new TreeNode(2);r.right=new TreeNode(3);if(!s.pathSum(r,3).equals(List.of(List.of(1,2)))||!s.pathSum(null,0).isEmpty())throw new AssertionError();System.out.println("Tree relation/index adapter 113 interface checks passed");}
}
