import java.math.BigInteger;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class TreeViews {
    private TreeViews() { }
    private record Position(TreeTraversals.Node node,int row,int column) { }
    private record Located(int row,int value) { }
    public record Views(List<List<Integer>> vertical,List<Integer> top,List<Integer> bottom,List<Integer> left,List<Integer> right) {
        public Views {vertical=vertical.stream().map(List::copyOf).toList();top=List.copyOf(top);bottom=List.copyOf(bottom);left=List.copyOf(left);right=List.copyOf(right);}
    }
    /** Vertical ties: row then value. Top first BFS, bottom last BFS (left-to-right ties). */
    public static Views analyze(TreeTraversals.Node root) {
        TreeMetrics.analyze(root); // identity ownership validation
        Map<Integer,List<Located>> columns=new TreeMap<>();Map<Integer,Integer> top=new TreeMap<>(),bottom=new TreeMap<>();
        List<Integer> left=new ArrayList<>(),right=new ArrayList<>();ArrayDeque<Position> queue=new ArrayDeque<>();if(root!=null)queue.add(new Position(root,0,0));
        while(!queue.isEmpty()) {
            int size=queue.size();
            for(int i=0;i<size;i++) {
                Position p=queue.removeFirst();TreeTraversals.Node node=p.node();
                if(i==0)left.add(node.value);if(i==size-1)right.add(node.value);
                top.putIfAbsent(p.column(),node.value);bottom.put(p.column(),node.value);
                columns.computeIfAbsent(p.column(),k->new ArrayList<>()).add(new Located(p.row(),node.value));
                if(node.left!=null)queue.addLast(new Position(node.left,Math.incrementExact(p.row()),Math.decrementExact(p.column())));
                if(node.right!=null)queue.addLast(new Position(node.right,Math.incrementExact(p.row()),Math.incrementExact(p.column())));
            }
        }
        List<List<Integer>> vertical=new ArrayList<>();
        for(List<Located> values:columns.values()){values.sort(Comparator.comparingInt(Located::row).thenComparingInt(Located::value));vertical.add(values.stream().map(Located::value).toList());}
        return new Views(vertical,new ArrayList<>(top.values()),new ArrayList<>(bottom.values()),left,right);
    }
    private static boolean leaf(TreeTraversals.Node node){return node.left==null&&node.right==null;}
    /** Anticlockwise: root,nonleaf left boundary,leaves L->R,nonleaf right boundary reversed. */
    public static List<Integer> boundary(TreeTraversals.Node root) {
        TreeMetrics.analyze(root);if(root==null)return List.of();if(leaf(root))return List.of(root.value);
        List<Integer> result=new ArrayList<>();result.add(root.value);
        for(TreeTraversals.Node node=root.left;node!=null;node=node.left!=null?node.left:node.right)if(!leaf(node))result.add(node.value);
        ArrayDeque<TreeTraversals.Node> stack=new ArrayDeque<>();stack.push(root);
        while(!stack.isEmpty()) {TreeTraversals.Node node=stack.pop();if(leaf(node))result.add(node.value);else{if(node.right!=null)stack.push(node.right);if(node.left!=null)stack.push(node.left);}}
        List<Integer> reversed=new ArrayList<>();
        for(TreeTraversals.Node node=root.right;node!=null;node=node.right!=null?node.right:node.left)if(!leaf(node))reversed.add(node.value);
        for(int i=reversed.size()-1;i>=0;i--)result.add(reversed.get(i));return List.copyOf(result);
    }
    private record Indexed(TreeTraversals.Node node,BigInteger index) { }
    /** Width includes absent positions between endpoints. BigInteger avoids sparse-depth overflow. */
    public static BigInteger maximumWidth(TreeTraversals.Node root) {
        TreeMetrics.analyze(root);if(root==null)return BigInteger.ZERO;
        ArrayDeque<Indexed> queue=new ArrayDeque<>();queue.add(new Indexed(root,BigInteger.ZERO));BigInteger best=BigInteger.ONE;
        while(!queue.isEmpty()) {
            int size=queue.size();BigInteger base=queue.peekFirst().index(),last=BigInteger.ZERO;
            for(int i=0;i<size;i++) {
                Indexed item=queue.removeFirst();BigInteger normalized=item.index().subtract(base);last=normalized;
                if(item.node().left!=null)queue.addLast(new Indexed(item.node().left,normalized.shiftLeft(1).add(BigInteger.ONE)));
                if(item.node().right!=null)queue.addLast(new Indexed(item.node().right,normalized.shiftLeft(1).add(BigInteger.TWO)));
            }
            best=best.max(last.add(BigInteger.ONE));
        }
        return best;
    }
    public static void main(String[] args) {
        TreeTraversals.Node root=TreeTraversals.sample();System.out.println(analyze(root));System.out.println(boundary(root));System.out.println(maximumWidth(root));
    }
}
