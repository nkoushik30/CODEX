import java.util.*;
public final class JudgeChecks {
 private JudgeChecks() { }
 public static void main(String[] args) {Solution s=new Solution();TreeNode r=new TreeNode(1),a=new TreeNode(2),b=new TreeNode(3);r.left=a;r.right=b;if(s.invertTree(r)!=r||r.left!=b||r.right!=a)throw new AssertionError();s.invertTree(r);if(r.left!=a||r.right!=b)throw new AssertionError();System.out.println("Tree relation/index adapter 226 interface checks passed");}
}
