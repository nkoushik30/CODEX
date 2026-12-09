import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<List<Integer>> levelOrder(TreeNode root) { List<List<Integer>> out = new ArrayList<>(); visit(root, 0, out); return out; }
    private void visit(TreeNode n, int depth, List<List<Integer>> out) { if (n == null) return; if (out.size() == depth) out.add(new ArrayList<>()); out.get(depth).add(n.val); visit(n.left, depth+1, out); visit(n.right, depth+1, out); }
}
