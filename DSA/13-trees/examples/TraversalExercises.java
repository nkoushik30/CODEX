import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.Map;
import java.util.IdentityHashMap;
import java.util.NoSuchElementException;

/** Separate worked answers to the four traversal lessons' eight exercises. */
public final class TraversalExercises {
    private TraversalExercises() { }
    public record Visit(int value, int depth) { }
    private record Pending(TreeTraversals.Node node, int depth) { }
    public static List<Visit> preorderDepths(TreeTraversals.Node root) {
        List<Visit> out = new ArrayList<>();
        if (root == null) return out;
        Deque<Pending> stack = new ArrayDeque<>(); stack.push(new Pending(root,0));
        while (!stack.isEmpty()) {
            Pending item=stack.pop(); TreeTraversals.Node node=item.node();
            out.add(new Visit(node.value,item.depth()));
            if (node.right!=null) stack.push(new Pending(node.right,item.depth()+1));
            if (node.left!=null) stack.push(new Pending(node.left,item.depth()+1));
        }
        return out;
    }
    public static String serialize(TreeTraversals.Node node) {
        StringBuilder out=new StringBuilder(); serialize(node,out);
        return out.substring(0,out.length()-1);
    }
    private static void serialize(TreeTraversals.Node node,StringBuilder out) {
        if(node==null){out.append("#,");return;}
        out.append(node.value).append(',');serialize(node.left,out);serialize(node.right,out);
    }
    public static final class BstIterator {
        private final Deque<TreeTraversals.Node> pending=new ArrayDeque<>();
        public BstIterator(TreeTraversals.Node root){pushLeft(root);}
        private void pushLeft(TreeTraversals.Node n){while(n!=null){pending.push(n);n=n.left;}}
        public boolean hasNext(){return !pending.isEmpty();}
        public int next(){if(!hasNext())throw new NoSuchElementException();TreeTraversals.Node n=pending.pop();pushLeft(n.right);return n.value;}
    }
    public static boolean strictBst(TreeTraversals.Node root){
        BstIterator it=new BstIterator(root);Long previous=null;
        while(it.hasNext()){int value=it.next();if(previous!=null&&value<=previous)return false;previous=(long)value;}
        return true;
    }
    /** Identity keys distinguish nodes with the same payload. */
    public static Map<TreeTraversals.Node,Integer> subtreeSizes(TreeTraversals.Node root){
        Map<TreeTraversals.Node,Integer> sizes=new IdentityHashMap<>();size(root,sizes);return sizes;
    }
    private static int size(TreeTraversals.Node n,Map<TreeTraversals.Node,Integer> out){
        if(n==null)return 0;int size=1+size(n.left,out)+size(n.right,out);out.put(n,size);return size;
    }
    public static final class Expression {
        private final Long literal;
        private final char operation;
        private final Expression left,right;
        public Expression(long value){literal=value;operation=' ';left=null;right=null;}
        public Expression(char operation,Expression left,Expression right){
            if("+-*/".indexOf(operation)<0||left==null||right==null)throw new IllegalArgumentException();
            literal=null;this.operation=operation;this.left=left;this.right=right;
        }
    }
    /** Exact long arithmetic except integer division truncates toward zero. */
    public static long evaluate(Expression e){
        if(e.literal!=null)return e.literal;
        long a=evaluate(e.left),b=evaluate(e.right);
        return switch(e.operation){
            case '+' -> Math.addExact(a,b);
            case '-' -> Math.subtractExact(a,b);
            case '*' -> Math.multiplyExact(a,b);
            case '/' -> {if(b==0||(a==Long.MIN_VALUE&&b==-1))throw new ArithmeticException("invalid or overflowing division");yield a/b;}
            default -> throw new IllegalStateException();
        };
    }
    public static List<Long> levelSums(TreeTraversals.Node root){
        List<Long> sums=new ArrayList<>();if(root==null)return sums;
        Deque<TreeTraversals.Node> queue=new ArrayDeque<>();queue.add(root);
        while(!queue.isEmpty()){long sum=0;int count=queue.size();
            for(int i=0;i<count;i++){TreeTraversals.Node n=queue.remove();sum+=n.value;if(n.left!=null)queue.add(n.left);if(n.right!=null)queue.add(n.right);}sums.add(sum);}
        return sums;
    }
    public static List<List<Integer>> zigzag(TreeTraversals.Node root){
        List<List<Integer>> levels=TreeTraversals.levelOrder(root);
        for(int depth=1;depth<levels.size();depth+=2)java.util.Collections.reverse(levels.get(depth));
        return levels;
    }
    public static void main(String[] args){
        System.out.println(preorderDepths(TreeTraversals.sample()));
        System.out.println(serialize(TreeTraversals.sample()));
        System.out.println(levelSums(TreeTraversals.sample()));
        System.out.println(zigzag(TreeTraversals.sample()));
    }
}
