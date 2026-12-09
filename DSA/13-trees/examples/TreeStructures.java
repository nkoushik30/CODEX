import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;

public final class TreeStructures {
    private TreeStructures() { }
    private static void validateSlots(Integer[] slots) {
        for(int i=1;i<slots.length;i++) if(slots[i]!=null&&slots[(i-1)/2]==null) throw new IllegalArgumentException("orphan slot");
    }
    /** Heap-position representation, NOT compressed BFS tokens; null means missing subtree. */
    public static TreeTraversals.Node fromSlotsIterative(Integer[] slots) {
        validateSlots(slots);TreeTraversals.Node[] nodes=new TreeTraversals.Node[slots.length];
        for(int i=0;i<slots.length;i++) if(slots[i]!=null) {
            nodes[i]=new TreeTraversals.Node(slots[i]);
            if(i>0){TreeTraversals.Node parent=nodes[(i-1)/2];if((i&1)==1)parent.left=nodes[i];else parent.right=nodes[i];}
        }
        return nodes.length==0?null:nodes[0];
    }
    public static TreeTraversals.Node fromSlotsRecursive(Integer[] slots) {validateSlots(slots);return build(slots,0);}
    private static TreeTraversals.Node build(Integer[] slots,long index) {
        if(index>=slots.length||slots[(int)index]==null)return null;
        TreeTraversals.Node node=new TreeTraversals.Node(slots[(int)index]);
        node.left=build(slots,2*index+1);node.right=build(slots,2*index+2);return node;
    }
    public record Shape(boolean full,boolean complete,boolean perfect,boolean degenerate,int leaves,int maximumChildDegree) { }
    /** Null satisfies all four structural predicates by convention. */
    public static Shape classify(TreeTraversals.Node root) {
        TreeMetrics.Metrics metrics=TreeMetrics.analyze(root); // validates ownership
        if(root==null)return new Shape(true,true,true,true,0,0);
        ArrayDeque<TreeTraversals.Node> queue=new ArrayDeque<>();queue.add(root);
        boolean gap=false,full=true,complete=true,degenerate=true;int leaves=0,maxDegree=0;
        while(!queue.isEmpty()) {
            TreeTraversals.Node node=queue.removeFirst();int degree=(node.left==null?0:1)+(node.right==null?0:1);
            if(degree==0)leaves++;if(degree==1)full=false;if(degree==2)degenerate=false;maxDegree=Math.max(maxDegree,degree);
            for(TreeTraversals.Node child:new TreeTraversals.Node[]{node.left,node.right}) {
                if(child==null)gap=true;else {if(gap)complete=false;queue.addLast(child);}
            }
        }
        return new Shape(full,complete,full&&metrics.maximumDepth()==metrics.minimumDepth(),degenerate,leaves,maxDegree);
    }
    /** Ordered arbitrary-arity node. Immutable child list; shared child ownership still rejects. */
    public record NaryNode(int value,List<NaryNode> children) {
        public NaryNode {children=List.copyOf(children);}
    }
    public record NaryStats(int nodes,int edges,int leaves,int maximumChildDegree,List<Integer> levelSizes) {
        public NaryStats {levelSizes=List.copyOf(levelSizes);}
    }
    public static NaryStats analyzeNary(NaryNode root) {
        if(root==null)return new NaryStats(0,0,0,0,List.of());
        Map<NaryNode,Boolean> seen=new IdentityHashMap<>();ArrayDeque<NaryNode> queue=new ArrayDeque<>();queue.add(root);seen.put(root,true);
        List<Integer> levels=new ArrayList<>();int nodes=0,leaves=0,degree=0;
        while(!queue.isEmpty()) {
            int size=queue.size();levels.add(size);
            for(int i=0;i<size;i++) {
                NaryNode node=queue.removeFirst();nodes=Math.incrementExact(nodes);if(node.children().isEmpty())leaves++;
                degree=Math.max(degree,node.children().size());
                for(NaryNode child:node.children()) {if(seen.put(child,true)!=null)throw new IllegalArgumentException("shared child");queue.addLast(child);}
            }
        }
        return new NaryStats(nodes,nodes-1,leaves,degree,levels);
    }
    public static void main(String[] args) {
        Integer[] slots={1,2,3,4,5,null,6};System.out.println(classify(fromSlotsIterative(slots)));
        System.out.println(TreeTraversals.preorderIterative(fromSlotsRecursive(slots)));
        System.out.println(analyzeNary(new NaryNode(1,List.of(new NaryNode(2,List.of()),new NaryNode(3,List.of()),new NaryNode(4,List.of())))));
    }
}
