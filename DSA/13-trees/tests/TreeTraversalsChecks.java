import java.util.ArrayList;
import java.util.List;

/** Independent small-shape enumeration plus a deep iterative regression. */
public final class TreeTraversalsChecks {
    private static int checks;
    private TreeTraversalsChecks() { }
    private static void equal(Object actual, Object expected) {
        checks++;
        if (!actual.equals(expected)) throw new AssertionError(actual + " != " + expected);
    }
    private static List<TreeTraversals.Node> shapes(int size) {
        List<TreeTraversals.Node> result = new ArrayList<>();
        if (size == 0) { result.add(null); return result; }
        for (int leftSize = 0; leftSize < size; leftSize++) {
            for (TreeTraversals.Node left : shapes(leftSize)) {
                for (TreeTraversals.Node right : shapes(size - leftSize - 1)) {
                    TreeTraversals.Node root = new TreeTraversals.Node(size);
                    root.left = left; root.right = right; result.add(root);
                }
            }
        }
        return result;
    }
    private static void compare(TreeTraversals.Node root) {
        equal(TreeTraversals.preorderIterative(root), TreeTraversals.preorderRecursive(root));
        equal(TreeTraversals.inorderIterative(root), TreeTraversals.inorderRecursive(root));
        equal(TreeTraversals.postorderIterative(root), TreeTraversals.postorderRecursive(root));
        equal(TreeTraversals.levelOrder(root), TreeTraversals.levelOrderRecursive(root));
    }
    public static void main(String[] args) {
        TreeTraversals.Node root = TreeTraversals.sample();
        equal(TreeTraversals.preorderIterative(root), List.of(1,2,4,5,3,6));
        equal(TreeTraversals.inorderIterative(root), List.of(4,2,5,1,3,6));
        equal(TreeTraversals.postorderIterative(root), List.of(4,5,2,6,3,1));
        equal(TreeTraversals.levelOrder(root), List.of(List.of(1),List.of(2,3),List.of(4,5,6)));
        int totalShapes = 0;
        for (int size = 0; size <= 8; size++) {
            for (TreeTraversals.Node shape : shapes(size)) { compare(shape); totalShapes++; }
        }
        TreeTraversals.Node chain = new TreeTraversals.Node(Integer.MIN_VALUE);
        TreeTraversals.Node current = chain;
        for (int i = 1; i < 20000; i++) { current.right = new TreeTraversals.Node(i); current = current.right; }
        List<Integer> pre = TreeTraversals.preorderIterative(chain);
        equal(pre.size(),20000); equal(pre.get(0),Integer.MIN_VALUE); equal(pre.get(19999),19999);
        equal(TreeTraversals.inorderIterative(chain),pre);
        List<Integer> post = TreeTraversals.postorderIterative(chain);
        equal(post.get(0),19999); equal(post.get(19999),Integer.MIN_VALUE);
        equal(TreeTraversals.levelOrder(chain).size(),20000);
        System.out.println("Tree traversal assertions: " + checks + "; exhaustive shapes: " + totalShapes);
    }
}
