import java.util.*;
public final class Solution {
public TreeNode insertIntoBST(TreeNode root,int val){return insert(root,val);}
    public static TreeNode insert(TreeNode root,int key){if(root==null)return new TreeNode(key);TreeNode current=root;while(true){if(key==current.val)return root;if(key<current.val){if(current.left==null){current.left=new TreeNode(key);return root;}current=current.left;}else{if(current.right==null){current.right=new TreeNode(key);return root;}current=current.right;}}}
}
