import java.util.*;
public final class JudgeChecks {
 private JudgeChecks() { }
 public static void main(String[] args) {Solution s=new Solution();TreeNode r=s.sortedArrayToBST(new int[]{1,2,3});if(r.val!=2||r.left.val!=1||r.right.val!=3||s.sortedArrayToBST(new int[]{})!=null)throw new AssertionError();System.out.println("BST adapter 108 interface checks passed");}
}
