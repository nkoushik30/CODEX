import java.util.*;
class Solution {
public boolean isSymmetric(TreeNode root){return root==null||compare(root.left,root.right,true);}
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
}
