import java.util.*;
public final class BSTIterator {
private final OrderedIterator iterator;
public BSTIterator(TreeNode root){iterator=new OrderedIterator(root,false);}
public boolean hasNext(){return iterator.hasNext();}
public int next(){return iterator.nextInt();}
    public static final class OrderedIterator implements PrimitiveIterator.OfInt {
        private final ArrayDeque<TreeNode> stack=new ArrayDeque<>();private final boolean reverse;
        public OrderedIterator(TreeNode root,boolean reverse){this.reverse=reverse;push(root);}
        private void push(TreeNode node){while(node!=null){stack.push(node);node=reverse?node.right:node.left;}}
        @Override public boolean hasNext(){return!stack.isEmpty();}
        @Override public int nextInt(){if(stack.isEmpty())throw new NoSuchElementException();TreeNode node=stack.pop();push(reverse?node.left:node.right);return node.val;}
    }
}
