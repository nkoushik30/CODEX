import java.util.*;
public final class JudgeChecks {
 private JudgeChecks() { }
 public static void main(String[] args) {Codec c=new Codec();TreeNode root=new TreeNode(7);root.right=new TreeNode(7);String text=c.serialize(root);TreeNode decoded=c.deserialize(text);if(decoded==root||decoded.left!=null||decoded.right==null||!c.serialize(decoded).equals(text)||c.deserialize("#")!=null)throw new AssertionError();System.out.println("Tree codec/DP adapter 297 interface checks passed");}
}
