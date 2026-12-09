import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.OptionalInt;

/** Left-leaning red-black unique-key set; all links and colors are private. */
public final class RedBlackSet implements BalancedSets.OrderedSet {
    private static final class Node {
        private int key,size=1;
        private boolean red;
        private Node left,right;
        private Node(int key,boolean red){this.key=key;this.red=red;}
    }
    private Node root;
    private static boolean red(Node node){return node!=null&&node.red;}
    private static int count(Node node){return node==null?0:node.size;}
    private static Node fix(Node node){node.size=Math.addExact(1,Math.addExact(count(node.left),count(node.right)));return node;}
    private static Node left(Node node){Node next=node.right;node.right=next.left;next.left=node;next.red=node.red;node.red=true;fix(node);return fix(next);}
    private static Node right(Node node){Node next=node.left;node.left=next.right;next.right=node;next.red=node.red;node.red=true;fix(node);return fix(next);}
    private static void flip(Node node){node.red=!node.red;node.left.red=!node.left.red;node.right.red=!node.right.red;}
    private static Node balance(Node node){if(red(node.right))node=left(node);if(red(node.left)&&red(node.left.left))node=right(node);if(red(node.left)&&red(node.right))flip(node);return fix(node);}
    private static Node insert(Node node,int key){
        if(node==null)return new Node(key,true);if(key<node.key)node.left=insert(node.left,key);else if(key>node.key)node.right=insert(node.right,key);
        if(red(node.right)&&!red(node.left))node=left(node);if(red(node.left)&&red(node.left.left))node=right(node);if(red(node.left)&&red(node.right))flip(node);return fix(node);
    }
    private static Node moveRedLeft(Node node){flip(node);if(red(node.right.left)){node.right=right(node.right);node=left(node);flip(node);}return node;}
    private static Node moveRedRight(Node node){flip(node);if(red(node.left.left)){node=right(node);flip(node);}return node;}
    private static Node deleteMinimum(Node node){if(node.left==null)return null;if(!red(node.left)&&!red(node.left.left))node=moveRedLeft(node);node.left=deleteMinimum(node.left);return balance(node);}
    private static Node delete(Node node,int key){
        if(key<node.key){if(!red(node.left)&&!red(node.left.left))node=moveRedLeft(node);node.left=delete(node.left,key);}
        else{
            if(red(node.left))node=right(node);
            if(key==node.key&&node.right==null)return null;
            if(!red(node.right)&&!red(node.right.left))node=moveRedRight(node);
            if(key==node.key){Node successor=node.right;while(successor.left!=null)successor=successor.left;node.key=successor.key;node.right=deleteMinimum(node.right);}else node.right=delete(node.right,key);
        }
        return balance(node);
    }
    @Override public boolean add(int key){int before=size();root=insert(root,key);root.red=false;return size()!=before;}
    @Override public boolean remove(int key){if(!contains(key))return false;if(!red(root.left)&&!red(root.right))root.red=true;root=delete(root,key);if(root!=null)root.red=false;return true;}
    @Override public boolean contains(int key){Node node=root;while(node!=null){if(key==node.key)return true;node=key<node.key?node.left:node.right;}return false;}
    @Override public int size(){return count(root);}
    private static int depth(Node node){return node==null?0:1+Math.max(depth(node.left),depth(node.right));}
    @Override public int height(){return depth(root);}
    @Override public OptionalInt rootKey(){return root==null?OptionalInt.empty():OptionalInt.of(root.key);}
    @Override public int rank(int key){int answer=0;Node node=root;while(node!=null){if(key<=node.key)node=node.left;else{answer=Math.addExact(answer,Math.incrementExact(count(node.left)));node=node.right;}}return answer;}
    @Override public OptionalInt select(int rank){if(rank<0)throw new IllegalArgumentException("negative rank");if(rank>=size())return OptionalInt.empty();Node node=root;while(node!=null){int left=count(node.left);if(rank==left)return OptionalInt.of(node.key);if(rank<left)node=node.left;else{rank-=left+1;node=node.right;}}throw new AssertionError();}
    @Override public List<Integer> keys(){List<Integer> output=new ArrayList<>();ArrayDeque<Node> stack=new ArrayDeque<>();Node node=root;while(node!=null||!stack.isEmpty()){while(node!=null){stack.push(node);node=node.left;}node=stack.pop();output.add(node.key);node=node.right;}return List.copyOf(output);}
    private record Check(boolean valid,int blackHeight,int size) { }
    private static Check audit(Node node,long low,long high){
        if(node==null)return new Check(true,0,0);Check a=audit(node.left,low,node.key),b=audit(node.right,node.key,high);int size=1+a.size()+b.size();
        boolean valid=a.valid()&&b.valid()&&node.key>low&&node.key<high&&!red(node.right)&&(!node.red||!red(node.left))&&a.blackHeight()==b.blackHeight()&&node.size==size;
        return new Check(valid,a.blackHeight()+(node.red?0:1),size);
    }
    @Override public boolean valid(){return !red(root)&&audit(root,Long.MIN_VALUE,Long.MAX_VALUE).valid();}
    public static void main(String[] args){RedBlackSet set=new RedBlackSet();for(int key:new int[]{1,2,3}){set.add(key);System.out.println("root="+set.rootKey()+" keys="+set.keys());}set.remove(1);System.out.println("delete1 root="+set.rootKey()+" keys="+set.keys()+" valid="+set.valid());}
}
