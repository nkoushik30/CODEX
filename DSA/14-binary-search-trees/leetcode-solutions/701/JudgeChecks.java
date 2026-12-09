import java.util.*;
public final class JudgeChecks {
 private JudgeChecks() { }
 public static void main(String[] args) {Solution s=new Solution();TreeNode r=s.insertIntoBST(null,2);if(s.insertIntoBST(r,1)!=r||r.left.val!=1||s.insertIntoBST(r,2)!=r)throw new AssertionError();System.out.println("BST adapter 701 interface checks passed");}
}
