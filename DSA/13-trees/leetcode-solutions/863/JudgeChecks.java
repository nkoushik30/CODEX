import java.util.*;
public final class JudgeChecks {
 private JudgeChecks() { }
 public static void main(String[] args) {Solution s=new Solution();TreeNode r=new TreeNode(1);r.left=new TreeNode(2);r.right=new TreeNode(3);if(!s.distanceK(r,r.left,2).equals(List.of(3))||!s.distanceK(r,r,0).equals(List.of(1)))throw new AssertionError();System.out.println("Tree relation/index adapter 863 interface checks passed");}
}
