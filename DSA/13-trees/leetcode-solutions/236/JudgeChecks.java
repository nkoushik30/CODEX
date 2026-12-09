import java.util.*;
public final class JudgeChecks {
 private JudgeChecks() { }
 public static void main(String[] args) {Solution s=new Solution();TreeNode r=new TreeNode(1),a=new TreeNode(2),b=new TreeNode(2);r.left=a;r.right=b;if(s.lowestCommonAncestor(r,a,b)!=r||s.lowestCommonAncestor(r,a,a)!=a)throw new AssertionError();System.out.println("Tree relation/index adapter 236 interface checks passed");}
}
