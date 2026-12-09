import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.OptionalInt;
import java.util.Random;

public final class BalancedSets {
    private BalancedSets() { }
    public interface OrderedSet {
        boolean add(int key);
        boolean remove(int key);
        boolean contains(int key);
        int size();
        int height();
        int rank(int key);
        OptionalInt select(int rank);
        OptionalInt rootKey();
        List<Integer> keys();
        boolean valid();
    }
    private static final class Node {
        private int key;
        private final long priority;
        private Node left,right;
        private int height=1,size=1;
        private Node(int key,long priority){this.key=key;this.priority=priority;}
    }
    private static int height(Node node){return node==null?0:node.height;}
    private static int size(Node node){return node==null?0:node.size;}
    private static Node fix(Node node){node.height=Math.incrementExact(Math.max(BalancedSets.height(node.left),BalancedSets.height(node.right)));node.size=Math.addExact(1,Math.addExact(size(node.left),size(node.right)));return node;}
    private static Node right(Node node){Node next=node.left;node.left=next.right;next.right=node;fix(node);return fix(next);}
    private static Node left(Node node){Node next=node.right;node.right=next.left;next.left=node;fix(node);return fix(next);}
    private static boolean contains(Node node,int key){while(node!=null){if(key==node.key)return true;node=key<node.key?node.left:node.right;}return false;}
    private static int rank(Node node,int key){int count=0;while(node!=null){if(key<=node.key)node=node.left;else{count=Math.addExact(count,Math.incrementExact(size(node.left)));node=node.right;}}return count;}
    private static OptionalInt select(Node node,int rank){if(rank<0)throw new IllegalArgumentException("negative rank");if(rank>=size(node))return OptionalInt.empty();while(node!=null){int before=size(node.left);if(rank==before)return OptionalInt.of(node.key);if(rank<before)node=node.left;else{rank-=before+1;node=node.right;}}throw new AssertionError();}
    private static List<Integer> keys(Node node){List<Integer> output=new ArrayList<>();ArrayDeque<Node> stack=new ArrayDeque<>();while(node!=null||!stack.isEmpty()){while(node!=null){stack.push(node);node=node.left;}node=stack.pop();output.add(node.key);node=node.right;}return List.copyOf(output);}
    private record Check(boolean valid,int height,int size) { }
    private static boolean higher(Node a,Node b){int comparison=Long.compareUnsigned(a.priority,b.priority);return comparison<0||comparison==0&&a.key<b.key;}
    private static Check audit(Node node,long low,long high,boolean avl){
        if(node==null)return new Check(true,0,0);Check a=audit(node.left,low,node.key,avl),b=audit(node.right,node.key,high,avl);int h=1+Math.max(a.height(),b.height()),n=1+a.size()+b.size();
        boolean policy=avl?Math.abs(a.height()-b.height())<=1:(node.left==null||higher(node,node.left))&&(node.right==null||higher(node,node.right));
        return new Check(a.valid()&&b.valid()&&node.key>low&&node.key<high&&node.height==h&&node.size==n&&policy,h,n);
    }
    public static final class Avl implements OrderedSet {
        private Node root;
        private static Node balance(Node node){
            fix(node);int difference=BalancedSets.height(node.left)-BalancedSets.height(node.right);
            if(difference>1){if(BalancedSets.height(node.left.left)<BalancedSets.height(node.left.right))node.left=left(node.left);return right(node);}
            if(difference< -1){if(BalancedSets.height(node.right.right)<BalancedSets.height(node.right.left))node.right=right(node.right);return left(node);}return node;
        }
        private static Node insert(Node node,int key){if(node==null)return new Node(key,0);if(key<node.key)node.left=insert(node.left,key);else if(key>node.key)node.right=insert(node.right,key);else return node;return balance(node);}
        private static Node delete(Node node,int key){
            if(node==null)return null;
            if(key<node.key)node.left=delete(node.left,key);else if(key>node.key)node.right=delete(node.right,key);
            else{if(node.left==null)return node.right;if(node.right==null)return node.left;Node successor=node.right;while(successor.left!=null)successor=successor.left;node.key=successor.key;node.right=delete(node.right,successor.key);}return balance(node);
        }
        @Override public boolean add(int key){int before=size();root=insert(root,key);return size()!=before;}
        @Override public boolean remove(int key){int before=size();root=delete(root,key);return size()!=before;}
        @Override public boolean contains(int key){return BalancedSets.contains(root,key);}
        @Override public int size(){return BalancedSets.size(root);}
        @Override public int height(){return BalancedSets.height(root);}
        @Override public int rank(int key){return BalancedSets.rank(root,key);}
        @Override public OptionalInt select(int rank){return BalancedSets.select(root,rank);}
        @Override public OptionalInt rootKey(){return root==null?OptionalInt.empty():OptionalInt.of(root.key);}
        @Override public List<Integer> keys(){return BalancedSets.keys(root);}
        @Override public boolean valid(){return audit(root,Long.MIN_VALUE,Long.MAX_VALUE,true).valid();}
    }
    public static final class Treap implements OrderedSet {
        private Node root;
        private final Random random;
        public Treap(long seed){random=new Random(seed);}
        private Node insert(Node node,int key){if(node==null)return new Node(key,random.nextLong());if(key<node.key){node.left=insert(node.left,key);if(higher(node.left,node))node=right(node);}else if(key>node.key){node.right=insert(node.right,key);if(higher(node.right,node))node=left(node);}return fix(node);}
        private static Node merge(Node a,Node b){if(a==null)return b;if(b==null)return a;if(higher(a,b)){a.right=merge(a.right,b);return fix(a);}b.left=merge(a,b.left);return fix(b);}
        private static Node delete(Node node,int key){if(node==null)return null;if(key==node.key)return merge(node.left,node.right);if(key<node.key)node.left=delete(node.left,key);else node.right=delete(node.right,key);return fix(node);}
        private record Cut(Node lower,Node upper) { }
        private static Cut split(Node node,int key){if(node==null)return new Cut(null,null);if(node.key<key){Cut cut=split(node.right,key);node.right=cut.lower();return new Cut(fix(node),cut.upper());}Cut cut=split(node.left,key);node.left=cut.upper();return new Cut(cut.lower(),fix(node));}
        public record Parts(Treap lower,Treap upper) { }
        /** Consumes this set; lower keys < key, upper keys >= key, no node sharing. */
        public Parts partition(int key){Cut cut=split(root,key);Treap lower=new Treap(random.nextLong()),upper=new Treap(random.nextLong());lower.root=cut.lower();upper.root=cut.upper();root=null;return new Parts(lower,upper);}
        /** Consumes both distinct operands; requires every lower key < every upper key. */
        public static Treap joinDisjoint(Treap lower,Treap upper){
            if(lower==upper)throw new IllegalArgumentException("same owner");Node a=lower.root,b=upper.root;
            if(a!=null&&b!=null){while(a.right!=null)a=a.right;while(b.left!=null)b=b.left;if(a.key>=b.key)throw new IllegalArgumentException("overlapping key ranges");}
            Treap result=new Treap(lower.random.nextLong());result.root=merge(lower.root,upper.root);lower.root=null;upper.root=null;return result;
        }
        @Override public boolean add(int key){int before=size();root=insert(root,key);return size()!=before;}
        @Override public boolean remove(int key){int before=size();root=delete(root,key);return size()!=before;}
        @Override public boolean contains(int key){return BalancedSets.contains(root,key);}
        @Override public int size(){return BalancedSets.size(root);}
        @Override public int height(){return BalancedSets.height(root);}
        @Override public int rank(int key){return BalancedSets.rank(root,key);}
        @Override public OptionalInt select(int rank){return BalancedSets.select(root,rank);}
        @Override public OptionalInt rootKey(){return root==null?OptionalInt.empty():OptionalInt.of(root.key);}
        @Override public List<Integer> keys(){return BalancedSets.keys(root);}
        @Override public boolean valid(){return audit(root,Long.MIN_VALUE,Long.MAX_VALUE,false).valid();}
    }
    public static void main(String[] args){
        Avl avl=new Avl();for(int key:new int[]{30,10,20}){avl.add(key);System.out.println("AVL root="+avl.rootKey()+" height="+avl.height());}
        Treap treap=new Treap(42);for(int key:new int[]{10,20,15}){treap.add(key);System.out.println("treap root="+treap.rootKey()+" keys="+treap.keys());}
        Treap.Parts cut=treap.partition(15);System.out.println(cut.lower().keys()+" | "+cut.upper().keys());System.out.println(Treap.joinDisjoint(cut.lower(),cut.upper()).keys());
    }
}
