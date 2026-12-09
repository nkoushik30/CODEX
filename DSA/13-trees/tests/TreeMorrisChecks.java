import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

public final class TreeMorrisChecks {
    private static int checks;
    private TreeMorrisChecks() { }
    private record Links(TreeTraversals.Node left,TreeTraversals.Node right) { }
    private static void check(boolean condition){checks++;if(!condition)throw new AssertionError("check "+checks);}
    private static void compare(TreeTraversals.Node root) {
        Map<TreeTraversals.Node,Links> before=new IdentityHashMap<>();ArrayDeque<TreeTraversals.Node> queue=new ArrayDeque<>();if(root!=null)queue.add(root);
        while(!queue.isEmpty()){TreeTraversals.Node node=queue.remove();before.put(node,new Links(node.left,node.right));if(node.left!=null)queue.add(node.left);if(node.right!=null)queue.add(node.right);}
        List<Integer> inorder=TreeTraversals.inorderIterative(root),preorder=TreeTraversals.preorderIterative(root);
        check(TreeMorris.inorder(root).equals(inorder));
        for(Map.Entry<TreeTraversals.Node,Links> e:before.entrySet()){check(e.getKey().left==e.getValue().left());check(e.getKey().right==e.getValue().right());}
        check(TreeMorris.preorder(root).equals(preorder));
        for(Map.Entry<TreeTraversals.Node,Links> e:before.entrySet()){check(e.getKey().left==e.getValue().left());check(e.getKey().right==e.getValue().right());}
        check(TreeMorris.inorder(root).equals(inorder));
    }
    public static void main(String[] args) {
        compare(null);compare(TreeTraversals.sample());Random random=new Random(1303);
        for(int trial=0;trial<3000;trial++) {
            TreeTraversals.Node root=new TreeTraversals.Node(0);List<TreeTraversals.Node> available=new ArrayList<>();available.add(root);
            for(int i=1,n=1+random.nextInt(40);i<n;i++) {
                TreeTraversals.Node parent=available.get(random.nextInt(available.size())),child=new TreeTraversals.Node(random.nextInt(5)-2);
                if(parent.left==null&&parent.right==null){if(random.nextBoolean())parent.left=child;else parent.right=child;}
                else if(parent.left==null)parent.left=child;else parent.right=child;
                if(parent.left!=null&&parent.right!=null)available.remove(parent);available.add(child);
            }
            compare(root);
        }
        TreeTraversals.Node root=new TreeTraversals.Node(1),tail=root;for(int i=1;i<20000;i++){tail.left=new TreeTraversals.Node(1);tail=tail.left;}compare(root);
        System.out.println("Morris output / exact link restoration / repeated traversal checks passed: "+checks);
    }
}
