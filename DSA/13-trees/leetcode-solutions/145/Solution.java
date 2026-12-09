import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Integer> postorderTraversal(TreeNode root) { List<Integer> out = new ArrayList<>(); visit(root, out); return out; }
    private void visit(TreeNode n, List<Integer> out) { if (n == null) return; visit(n.left,out); visit(n.right,out); out.add(n.val); }
}
