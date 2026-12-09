import java.util.*;
class Solution {
public TreeNode invertTree(TreeNode root){return invert(root);}
    public static TreeNode invert(TreeNode root) {
        ArrayDeque<TreeNode> work=new ArrayDeque<>();if(root!=null)work.push(root);
        while(!work.isEmpty()){TreeNode node=work.pop(),saved=node.left;node.left=node.right;node.right=saved;if(node.left!=null)work.push(node.left);if(node.right!=null)work.push(node.right);}return root;
    }
}
