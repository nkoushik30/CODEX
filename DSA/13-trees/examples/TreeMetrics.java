import java.util.ArrayDeque;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.OptionalLong;

/** Iterative bottom-up metrics, with identity validation of proper-tree ownership. */
public final class TreeMetrics {
    private TreeMetrics() { }
    public record Metrics(int nodes, int maximumDepth, int minimumDepth, boolean balanced,
                          int diameterEdges, OptionalLong maximumPathSum) { }
    private record Summary(int nodes, int height, int minimum, boolean balanced,
                           int diameter, long downward, long best) { }
    private record Frame(TreeTraversals.Node node, boolean finish) { }
    private static final Summary EMPTY = new Summary(0,0,0,true,0,0,Long.MIN_VALUE);
    /** Depths count nodes (null=0, leaf=1); diameter counts edges; path is nonempty. */
    public static Metrics analyze(TreeTraversals.Node root) {
        if (root == null) return new Metrics(0,0,0,true,0,OptionalLong.empty());
        Map<TreeTraversals.Node, Summary> summaries = new IdentityHashMap<>();
        Map<TreeTraversals.Node, Boolean> discovered = new IdentityHashMap<>();
        ArrayDeque<Frame> work = new ArrayDeque<>(); work.push(new Frame(root,false));
        while (!work.isEmpty()) {
            Frame frame = work.pop(); TreeTraversals.Node node = frame.node();
            if (!frame.finish()) {
                if (discovered.put(node, true) != null) throw new IllegalArgumentException("cycle or shared child");
                work.push(new Frame(node,true));
                if (node.right != null) work.push(new Frame(node.right,false));
                if (node.left != null) work.push(new Frame(node.left,false));
                continue;
            }
            Summary left = node.left == null ? EMPTY : summaries.get(node.left);
            Summary right = node.right == null ? EMPTY : summaries.get(node.right);
            int nodes = Math.addExact(1, Math.addExact(left.nodes(),right.nodes()));
            int height = Math.incrementExact(Math.max(left.height(),right.height()));
            int minimum = Math.incrementExact(left.height() == 0 ? right.minimum() : right.height() == 0 ? left.minimum() : Math.min(left.minimum(),right.minimum()));
            boolean balanced = left.balanced() && right.balanced() && Math.abs(left.height()-right.height()) <= 1;
            int diameter = Math.max(Math.max(left.diameter(),right.diameter()),Math.addExact(left.height(),right.height()));
            long leftGain = Math.max(0,left.downward()), rightGain = Math.max(0,right.downward());
            long downward = Math.addExact(node.value,Math.max(leftGain,rightGain));
            long through = Math.addExact(node.value,Math.addExact(leftGain,rightGain));
            long best = Math.max(through,Math.max(left.best(),right.best()));
            summaries.put(node,new Summary(nodes,height,minimum,balanced,diameter,downward,best));
        }
        Summary result = summaries.get(root);
        return new Metrics(result.nodes(),result.height(),result.minimum(),result.balanced(),result.diameter(),OptionalLong.of(result.best()));
    }
    public static void main(String[] args) {
        System.out.println(analyze(TreeTraversals.sample()));
        TreeTraversals.Node negative = new TreeTraversals.Node(-3); negative.left = new TreeTraversals.Node(-5);
        System.out.println(analyze(negative));
        System.out.println(analyze(null));
    }
}
