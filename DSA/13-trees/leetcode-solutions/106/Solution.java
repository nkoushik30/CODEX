import java.util.*;
public final class Solution {
public TreeNode buildTree(int[] postorder,int[] inorder){return reconstruct(postorder,inorder,true);}
    private static TreeNode reconstruct(int[] traversal,int[] inorder,boolean postorder) {
        if(traversal.length!=inorder.length)throw new IllegalArgumentException("length mismatch");int n=inorder.length;if(n==0)return null;
        Map<Integer,Integer> positions=new HashMap<>();for(int i=0;i<n;i++)if(positions.put(inorder[i],i)!=null)throw new IllegalArgumentException("duplicate values");boolean[] seen=new boolean[n];
        for(int item:traversal){Integer position=positions.get(item);if(position==null||seen[position])throw new IllegalArgumentException("value mismatch/duplicate");seen[position]=true;}
        int cursor=postorder?n-1:0,step=postorder?-1:1;TreeNode root=new TreeNode(traversal[postorder?n-1:0]);ArrayDeque<TreeNode> work=new ArrayDeque<>();work.push(root);
        for(int i=1;i<n;i++) {
            if(cursor<0||cursor>=n||work.isEmpty())throw new IllegalArgumentException("inconsistent traversals");TreeNode parent=work.peek(),node=new TreeNode(traversal[postorder?n-1-i:i]);
            if(parent.val!=inorder[cursor]){if(postorder)parent.right=node;else parent.left=node;}
            else{while(!work.isEmpty()&&cursor>=0&&cursor<n&&work.peek().val==inorder[cursor]){parent=work.pop();cursor+=step;}if(postorder)parent.left=node;else parent.right=node;}
            work.push(node);
        }
        while(!work.isEmpty()&&cursor>=0&&cursor<n&&work.peek().val==inorder[cursor]){work.pop();cursor+=step;}
        if(!work.isEmpty()||cursor!=(postorder?-1:n))throw new IllegalArgumentException("inconsistent traversals");return root;
    }
}
