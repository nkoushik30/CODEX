import java.util.*;
public final class JudgeChecks {
 private JudgeChecks() { }
 public static void main(String[] args) {TreeNode r=new TreeNode(2);r.left=new TreeNode(1);r.right=new TreeNode(3);BSTIterator it=new BSTIterator(r);if(!it.hasNext()||it.next()!=1||it.next()!=2||it.next()!=3||it.hasNext())throw new AssertionError();System.out.println("BST adapter 173 interface checks passed");}
}
