import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.OptionalInt;
import java.util.PrimitiveIterator;

/** Unique int keys. Except validate/recover/build, operations trust a proper strict BST. */
public final class BstAlgorithms {
    private BstAlgorithms() { }
    public static final class Node {
        public int key;
        public Node left,right;
        public Node(int key){this.key=key;}
    }
    public static Node search(Node root,int key){while(root!=null&&root.key!=key)root=key<root.key?root.left:root.right;return root;}
    public static Node insert(Node root,int key){if(root==null)return new Node(key);Node current=root;while(true){if(key==current.key)return root;if(key<current.key){if(current.left==null){current.left=new Node(key);return root;}current=current.left;}else{if(current.right==null){current.right=new Node(key);return root;}current=current.right;}}}
    /** Transplant existing nodes, detach the removed node; caller must retain returned root. */
    public static Node delete(Node root,int key){
        Node dummy=new Node(0);dummy.left=root;Node parent=dummy,node=root;
        while(node!=null&&node.key!=key){parent=node;node=key<node.key?node.left:node.right;}if(node==null)return root;
        Node replacement;
        if(node.left==null)replacement=node.right;else if(node.right==null)replacement=node.left;
        else{Node successorParent=node,successor=node.right;while(successor.left!=null){successorParent=successor;successor=successor.left;}if(successorParent!=node){successorParent.left=successor.right;successor.right=node.right;}successor.left=node.left;replacement=successor;}
        if(parent.left==node)parent.left=replacement;else parent.right=replacement;node.left=null;node.right=null;return dummy.left;
    }
    public static OptionalInt minimum(Node root){if(root==null)return OptionalInt.empty();while(root.left!=null)root=root.left;return OptionalInt.of(root.key);}
    public static OptionalInt maximum(Node root){if(root==null)return OptionalInt.empty();while(root.right!=null)root=root.right;return OptionalInt.of(root.key);}
    public static OptionalInt floor(Node root,int key){return bound(root,key,true,true);}
    public static OptionalInt ceiling(Node root,int key){return bound(root,key,false,true);}
    public static OptionalInt predecessor(Node root,int key){return bound(root,key,true,false);}
    public static OptionalInt successor(Node root,int key){return bound(root,key,false,false);}
    private static OptionalInt bound(Node root,int key,boolean lower,boolean inclusive){OptionalInt answer=OptionalInt.empty();while(root!=null){boolean eligible=lower?(root.key<key||inclusive&&root.key==key):(root.key>key||inclusive&&root.key==key);if(eligible){answer=OptionalInt.of(root.key);root=lower?root.right:root.left;}else root=lower?root.left:root.right;}return answer;}
    private record Range(Node node,long low,long high) { }
    private static void proper(Node root){IdentityHashMap<Node,Boolean> seen=new IdentityHashMap<>();ArrayDeque<Node> work=new ArrayDeque<>();if(root!=null)work.push(root);while(!work.isEmpty()){Node node=work.pop();if(seen.put(node,true)!=null)throw new IllegalArgumentException("cycle/shared child");if(node.left!=null)work.push(node.left);if(node.right!=null)work.push(node.right);}}
    public static boolean validate(Node root){proper(root);ArrayDeque<Range> work=new ArrayDeque<>();if(root!=null)work.push(new Range(root,Long.MIN_VALUE,Long.MAX_VALUE));while(!work.isEmpty()){Range range=work.pop();Node node=range.node();if(node.key<=range.low()||node.key>=range.high())return false;if(node.right!=null)work.push(new Range(node.right,node.key,range.high()));if(node.left!=null)work.push(new Range(node.left,range.low(),node.key));}return true;}
    public static final class Iterator implements PrimitiveIterator.OfInt {
        private final ArrayDeque<Node> stack=new ArrayDeque<>();private final boolean reverse;
        public Iterator(Node root,boolean reverse){this.reverse=reverse;push(root);}
        private void push(Node node){while(node!=null){stack.push(node);node=reverse?node.right:node.left;}}
        @Override public boolean hasNext(){return!stack.isEmpty();}
        @Override public int nextInt(){if(stack.isEmpty())throw new NoSuchElementException();Node node=stack.pop();push(reverse?node.left:node.right);return node.key;}
    }
    public static List<Integer> inorder(Node root){List<Integer> output=new ArrayList<>();Iterator iterator=new Iterator(root,false);while(iterator.hasNext())output.add(iterator.nextInt());return List.copyOf(output);}
    public static OptionalInt kth(Node root,long k,boolean largest){if(k<=0)throw new IllegalArgumentException("rank must be positive");Iterator iterator=new Iterator(root,largest);while(iterator.hasNext()){int key=iterator.nextInt();if(--k==0)return OptionalInt.of(key);}return OptionalInt.empty();}
    public static long rangeSum(Node root,int low,int high){if(low>high)return 0;long sum=0;ArrayDeque<Node> work=new ArrayDeque<>();if(root!=null)work.push(root);while(!work.isEmpty()){Node node=work.pop();if(node.key>=low&&node.key<=high)sum=Math.addExact(sum,node.key);if(node.left!=null&&node.key>low)work.push(node.left);if(node.right!=null&&node.key<high)work.push(node.right);}return sum;}
    public static Node lowestCommonAncestor(Node root,int a,int b){if(search(root,a)==null||search(root,b)==null)return null;int low=Math.min(a,b),high=Math.max(a,b);while(root!=null){if(root.key<low)root=root.right;else if(root.key>high)root=root.left;else return root;}throw new AssertionError();}
    public static Node fromSorted(int[] values){for(int i=1;i<values.length;i++)if(values[i-1]>=values[i])throw new IllegalArgumentException("not strictly increasing");return balanced(values,0,values.length);}
    private static Node balanced(int[] values,int start,int end){if(start==end)return null;int middle=start+(end-start)/2;Node node=new Node(values[middle]);node.left=balanced(values,start,middle);node.right=balanced(values,middle+1,end);return node;}
    /** Repair exactly two swapped keys; already valid => false; unrepairable => rollback then reject. */
    public static boolean recoverSwapped(Node root){
        proper(root);ArrayDeque<Node> stack=new ArrayDeque<>();Node current=root,previous=null,first=null,second=null;
        while(current!=null||!stack.isEmpty()){while(current!=null){stack.push(current);current=current.left;}current=stack.pop();if(previous!=null&&previous.key>=current.key){if(first==null)first=previous;second=current;}previous=current;current=current.right;}
        if(first==null)return false;int swap=first.key;first.key=second.key;second.key=swap;
        if(validate(root))return true;swap=first.key;first.key=second.key;second.key=swap;throw new IllegalArgumentException("not repairable by detected key swap");
    }
    public static void main(String[] args){Node root=fromSorted(new int[]{1,2,3,4,5,6,7});System.out.println(inorder(root));Node removed=search(root,4);root=delete(root,4);System.out.println(inorder(root)+" detached="+(removed.left==null&&removed.right==null));System.out.println(floor(root,4)+" "+ceiling(root,4));}
}
