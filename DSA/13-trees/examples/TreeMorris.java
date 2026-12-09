import java.util.ArrayList;
import java.util.List;

/** Trusted finite proper tree, exclusive access; restores temporary links on normal completion. */
public final class TreeMorris {
    private TreeMorris() { }
    public static List<Integer> inorder(TreeTraversals.Node root) {return traverse(root,false);}
    public static List<Integer> preorder(TreeTraversals.Node root) {return traverse(root,true);}
    private static List<Integer> traverse(TreeTraversals.Node root,boolean preorder) {
        List<Integer> output=new ArrayList<>();TreeTraversals.Node current=root;
        while(current!=null) {
            if(current.left==null) {output.add(current.value);current=current.right;}
            else {
                TreeTraversals.Node predecessor=current.left;
                while(predecessor.right!=null&&predecessor.right!=current)predecessor=predecessor.right;
                if(predecessor.right==null) {
                    if(preorder)output.add(current.value);
                    predecessor.right=current;current=current.left;
                } else {
                    predecessor.right=null;
                    if(!preorder)output.add(current.value);
                    current=current.right;
                }
            }
        }
        return output;
    }
    public static void main(String[] args) {
        TreeTraversals.Node root=TreeTraversals.sample();System.out.println(inorder(root));System.out.println(preorder(root));
        System.out.println(TreeTraversals.levelOrder(root));
    }
}
