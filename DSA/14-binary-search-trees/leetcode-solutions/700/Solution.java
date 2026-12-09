import java.util.*;
public final class Solution {
public TreeNode searchBST(TreeNode root,int val){return search(root,val);}
    public static TreeNode search(TreeNode root,int key){while(root!=null&&root.val!=key)root=key<root.val?root.left:root.right;return root;}
}
