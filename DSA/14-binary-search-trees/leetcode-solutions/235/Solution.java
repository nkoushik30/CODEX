import java.util.*;
public final class Solution {
public TreeNode lowestCommonAncestor(TreeNode root,TreeNode p,TreeNode q){return lowestCommonAncestor(root,p.val,q.val);}
    public static TreeNode search(TreeNode root,int key){while(root!=null&&root.val!=key)root=key<root.val?root.left:root.right;return root;}
    public static TreeNode lowestCommonAncestor(TreeNode root,int a,int b){if(search(root,a)==null||search(root,b)==null)return null;int low=Math.min(a,b),high=Math.max(a,b);while(root!=null){if(root.val<low)root=root.right;else if(root.val>high)root=root.left;else return root;}throw new AssertionError();}
}
