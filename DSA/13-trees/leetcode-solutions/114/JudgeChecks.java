import java.util.*;
public final class JudgeChecks {
 private JudgeChecks() { }
 public static void main(String[] args) {Solution s=new Solution();TreeNode r=new TreeNode(1),a=new TreeNode(2),b=new TreeNode(3);r.left=a;r.right=b;s.flatten(r);if(r.left!=null||r.right!=a||a.left!=null||a.right!=b||b.right!=null)throw new AssertionError();System.out.println("Tree relation/index adapter 114 interface checks passed");}
}
