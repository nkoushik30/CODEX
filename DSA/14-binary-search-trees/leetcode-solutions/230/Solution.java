import java.util.*;
public final class Solution {
public int kthSmallest(TreeNode root,int k){return kth(root,k,false).orElseThrow();}
    public static final class OrderedIterator implements PrimitiveIterator.OfInt {
        private final ArrayDeque<TreeNode> stack=new ArrayDeque<>();private final boolean reverse;
        public OrderedIterator(TreeNode root,boolean reverse){this.reverse=reverse;push(root);}
        private void push(TreeNode node){while(node!=null){stack.push(node);node=reverse?node.right:node.left;}}
        @Override public boolean hasNext(){return!stack.isEmpty();}
        @Override public int nextInt(){if(stack.isEmpty())throw new NoSuchElementException();TreeNode node=stack.pop();push(reverse?node.left:node.right);return node.val;}
    }
    public static OptionalInt kth(TreeNode root,long k,boolean largest){if(k<=0)throw new IllegalArgumentException("rank must be positive");OrderedIterator iterator=new OrderedIterator(root,largest);while(iterator.hasNext()){int key=iterator.nextInt();if(--k==0)return OptionalInt.of(key);}return OptionalInt.empty();}
}
