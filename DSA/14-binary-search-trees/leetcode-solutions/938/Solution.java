import java.util.*;
public final class Solution {
public int rangeSumBST(TreeNode root,int low,int high){return Math.toIntExact(rangeSum(root,low,high));}
    public static long rangeSum(TreeNode root,int low,int high){if(low>high)return 0;long sum=0;ArrayDeque<TreeNode> work=new ArrayDeque<>();if(root!=null)work.push(root);while(!work.isEmpty()){TreeNode node=work.pop();if(node.val>=low&&node.val<=high)sum=Math.addExact(sum,node.val);if(node.left!=null&&node.val>low)work.push(node.left);if(node.right!=null&&node.val<high)work.push(node.right);}return sum;}
}
