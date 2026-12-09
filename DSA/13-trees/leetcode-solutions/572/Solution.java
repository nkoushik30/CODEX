import java.util.*;
class Solution {
public boolean isSubtree(TreeNode root,TreeNode subRoot){return containsSubtree(root,subRoot);}
private record Pair(TreeNode first,TreeNode second) { }
    private static boolean compare(TreeNode a,TreeNode b,boolean mirrored) {
        ArrayDeque<Pair> work=new ArrayDeque<>();work.push(new Pair(a,b));
        while(!work.isEmpty()) {
            Pair pair=work.pop();a=pair.first();b=pair.second();
            if(a==null||b==null){if(a!=b)return false;continue;}if(a.val!=b.val)return false;
            work.push(new Pair(a.left,mirrored?b.right:b.left));work.push(new Pair(a.right,mirrored?b.left:b.right));
        }
        return true;
    }
    public static boolean containsSubtree(TreeNode root,TreeNode candidate) {
        if(candidate==null)return true;if(root==null)return false;
        ArrayDeque<TreeNode> work=new ArrayDeque<>();work.push(root);
        while(!work.isEmpty()){TreeNode node=work.pop();if(compare(node,candidate,false))return true;if(node.right!=null)work.push(node.right);if(node.left!=null)work.push(node.left);}return false;
    }
}
