import java.util.*;
class Solution {
public void flatten(TreeNode root){flattenCore(root);}
    public static void flattenCore(TreeNode root) {
        if(root==null)return;ArrayDeque<TreeNode> work=new ArrayDeque<>();work.push(root);TreeNode previous=null;
        while(!work.isEmpty()){TreeNode node=work.pop();if(node.right!=null)work.push(node.right);if(node.left!=null)work.push(node.left);if(previous!=null){previous.left=null;previous.right=node;}previous=node;}
        previous.left=null;previous.right=null;
    }
}
