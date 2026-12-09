import java.util.*;
class Solution {
private record State(TreeNode node,long sum) { }
public boolean hasPathSum(TreeNode root,int targetSum){
    if(root==null)return false;ArrayDeque<State> work=new ArrayDeque<>();work.push(new State(root,0));
    while(!work.isEmpty()){State frame=work.pop();TreeNode node=frame.node();long sum=Math.addExact(frame.sum(),node.val);if(node.left==null&&node.right==null&&sum==targetSum)return true;if(node.right!=null)work.push(new State(node.right,sum));if(node.left!=null)work.push(new State(node.left,sum));}return false;
}
}
