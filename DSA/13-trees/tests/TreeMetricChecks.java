import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

public final class TreeMetricChecks {
    private static int checks;
    private TreeMetricChecks() { }
    private static void check(boolean condition) { checks++; if (!condition) throw new AssertionError("check " + checks); }
    private static int height(TreeTraversals.Node node) { return node == null ? 0 : 1+Math.max(height(node.left),height(node.right)); }
    private static boolean balanced(TreeTraversals.Node node) { return node == null || Math.abs(height(node.left)-height(node.right))<=1 && balanced(node.left) && balanced(node.right); }
    private record Step(TreeTraversals.Node node, TreeTraversals.Node parent, int edges, long sum) { }
    private static void compare(TreeTraversals.Node root) {
        TreeMetrics.Metrics got = TreeMetrics.analyze(root);
        if (root == null) { check(got.nodes()==0&&got.maximumDepth()==0&&got.minimumDepth()==0&&got.balanced()&&got.diameterEdges()==0&&got.maximumPathSum().isEmpty()); return; }
        Map<TreeTraversals.Node,List<TreeTraversals.Node>> adjacency = new IdentityHashMap<>();
        ArrayDeque<TreeTraversals.Node> queue = new ArrayDeque<>(); queue.add(root); int depth=0,minimum=0;
        while (!queue.isEmpty()) {
            depth++; int size=queue.size();
            for (int i=0;i<size;i++) {
                TreeTraversals.Node node=queue.remove(); adjacency.computeIfAbsent(node,k->new ArrayList<>());
                if (minimum==0&&node.left==null&&node.right==null) minimum=depth;
                for (TreeTraversals.Node child:new TreeTraversals.Node[]{node.left,node.right}) if(child!=null) {
                    adjacency.get(node).add(child);adjacency.computeIfAbsent(child,k->new ArrayList<>()).add(node);queue.add(child);
                }
            }
        }
        int diameter=0;long best=Long.MIN_VALUE;
        for (TreeTraversals.Node start:adjacency.keySet()) {
            ArrayDeque<Step> work=new ArrayDeque<>();work.push(new Step(start,null,0,start.value));
            while(!work.isEmpty()) {
                Step step=work.pop();diameter=Math.max(diameter,step.edges());best=Math.max(best,step.sum());
                for(TreeTraversals.Node next:adjacency.get(step.node())) if(next!=step.parent())work.push(new Step(next,step.node(),step.edges()+1,step.sum()+next.value));
            }
        }
        check(got.nodes()==adjacency.size());check(got.maximumDepth()==depth);check(got.minimumDepth()==minimum);check(got.balanced()==balanced(root));check(got.diameterEdges()==diameter);check(got.maximumPathSum().orElseThrow()==best);
    }
    private static void rejects(TreeTraversals.Node root) {boolean failed=false;try{TreeMetrics.analyze(root);}catch(IllegalArgumentException e){failed=true;}check(failed);}
    public static void main(String[] args) {
        compare(null);compare(TreeTraversals.sample());Random random=new Random(1301);
        for(int trial=0;trial<3000;trial++) {
            int count=1+random.nextInt(24);List<TreeTraversals.Node> available=new ArrayList<>();TreeTraversals.Node root=new TreeTraversals.Node(random.nextInt(31)-15);available.add(root);
            for(int i=1;i<count;i++) {
                TreeTraversals.Node parent=available.get(random.nextInt(available.size())),child=new TreeTraversals.Node(random.nextInt(31)-15);
                if(parent.left==null&&parent.right==null){if(random.nextBoolean())parent.left=child;else parent.right=child;}
                else if(parent.left==null)parent.left=child;else parent.right=child;
                if(parent.left!=null&&parent.right!=null)available.remove(parent);available.add(child);
            }
            compare(root);
        }
        TreeTraversals.Node root=new TreeTraversals.Node(Integer.MAX_VALUE);root.left=new TreeTraversals.Node(Integer.MAX_VALUE);root.right=new TreeTraversals.Node(Integer.MAX_VALUE);compare(root);
        TreeTraversals.Node cycle=new TreeTraversals.Node(1);cycle.left=cycle;rejects(cycle);
        TreeTraversals.Node shared=new TreeTraversals.Node(1);shared.left=new TreeTraversals.Node(2);shared.right=shared.left;rejects(shared);
        TreeTraversals.Node chain=new TreeTraversals.Node(-1),tail=chain;for(int i=1;i<20000;i++){tail.left=new TreeTraversals.Node(-1);tail=tail.left;}
        TreeMetrics.Metrics deep=TreeMetrics.analyze(chain);check(deep.maximumDepth()==20000&&deep.minimumDepth()==20000&&deep.diameterEdges()==19999&&!deep.balanced()&&deep.maximumPathSum().orElseThrow()==-1);
        System.out.println("Tree metrics / all-pairs path / level-depth independent checks passed: "+checks);
    }
}
