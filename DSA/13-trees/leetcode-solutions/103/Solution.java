import java.util.*;
import java.math.BigInteger;
class Solution {
public List<List<Integer>> zigzagLevelOrder(TreeNode root) {List<List<Integer>> levels=levelOrder(root);for(int i=1;i<levels.size();i+=2)Collections.reverse(levels.get(i));return levels;}
    public static List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> levels = new ArrayList<>();
        if (root == null) return levels;
        Queue<TreeNode> queue = new ArrayDeque<>();
        queue.offer(root);
        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            List<Integer> level = new ArrayList<>(levelSize);
            for (int i = 0; i < levelSize; i++) {
                TreeNode node = queue.remove();
                level.add(node.val);
                if (node.left != null) queue.offer(node.left);
                if (node.right != null) queue.offer(node.right);
            }
            levels.add(level);
        }
        return levels;
    }
}
