import java.util.*;
public final class Solution {
public TreeNode deleteNode(TreeNode root,int key){return delete(root,key);}
    public static TreeNode delete(TreeNode root,int key){
        TreeNode dummy=new TreeNode(0);dummy.left=root;TreeNode parent=dummy,node=root;
        while(node!=null&&node.val!=key){parent=node;node=key<node.val?node.left:node.right;}if(node==null)return root;
        TreeNode replacement;
        if(node.left==null)replacement=node.right;else if(node.right==null)replacement=node.left;
        else{TreeNode successorParent=node,successor=node.right;while(successor.left!=null){successorParent=successor;successor=successor.left;}if(successorParent!=node){successorParent.left=successor.right;successor.right=node.right;}successor.left=node.left;replacement=successor;}
        if(parent.left==node)parent.left=replacement;else parent.right=replacement;node.left=null;node.right=null;return dummy.left;
    }
}
