import java.util.*;
public final class JudgeChecks {
 private JudgeChecks() { }
 public static void main(String[] args) {Solution s=new Solution();TreeNode r=new TreeNode(2);r.left=new TreeNode(1);if(s.searchBST(r,1)!=r.left||s.searchBST(r,3)!=null)throw new AssertionError();System.out.println("BST adapter 700 interface checks passed");}
}
