import java.util.*;
public final class Solution {
public void recoverTree(TreeNode root){recoverSwapped(root);}
private record Range(TreeNode node,long low,long high) { }
    private static void proper(TreeNode root){IdentityHashMap<TreeNode,Boolean> seen=new IdentityHashMap<>();ArrayDeque<TreeNode> work=new ArrayDeque<>();if(root!=null)work.push(root);while(!work.isEmpty()){TreeNode node=work.pop();if(seen.put(node,true)!=null)throw new IllegalArgumentException("cycle/shared child");if(node.left!=null)work.push(node.left);if(node.right!=null)work.push(node.right);}}
    public static boolean validate(TreeNode root){proper(root);ArrayDeque<Range> work=new ArrayDeque<>();if(root!=null)work.push(new Range(root,Long.MIN_VALUE,Long.MAX_VALUE));while(!work.isEmpty()){Range range=work.pop();TreeNode node=range.node();if(node.val<=range.low()||node.val>=range.high())return false;if(node.right!=null)work.push(new Range(node.right,node.val,range.high()));if(node.left!=null)work.push(new Range(node.left,range.low(),node.val));}return true;}
    public static boolean recoverSwapped(TreeNode root){
        proper(root);ArrayDeque<TreeNode> stack=new ArrayDeque<>();TreeNode current=root,previous=null,first=null,second=null;
        while(current!=null||!stack.isEmpty()){while(current!=null){stack.push(current);current=current.left;}current=stack.pop();if(previous!=null&&previous.val>=current.val){if(first==null)first=previous;second=current;}previous=current;current=current.right;}
        if(first==null)return false;int swap=first.val;first.val=second.val;second.val=swap;
        if(validate(root))return true;swap=first.val;first.val=second.val;second.val=swap;throw new IllegalArgumentException("not repairable by detected key swap");
    }
}
