import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/** Snapshot of proper rooted topology; node identities retained, later child edits ignored. */
public final class TreeIndex {
    private final TreeTraversals.Node[] nodes;
    private final int[] parent,left,right,depth,tin,tout;
    private final int[][] up;
    private final Map<TreeTraversals.Node,Integer> ids=new IdentityHashMap<>();
    private record Visit(int id,boolean exit) { }
    public TreeIndex(TreeTraversals.Node root) {
        int n=TreeMetrics.analyze(root).nodes();nodes=new TreeTraversals.Node[n];parent=new int[n];left=new int[n];right=new int[n];depth=new int[n];tin=new int[n];tout=new int[n];Arrays.fill(left,-1);Arrays.fill(right,-1);
        int levels=n==0?0:32-Integer.numberOfLeadingZeros(n);up=new int[levels][n];if(n==0)return;
        nodes[0]=root;ids.put(root,0);int next=1;
        for(int i=0;i<next;i++) {
            TreeTraversals.Node node=nodes[i];
            if(node.left!=null){left[i]=next;nodes[next]=node.left;ids.put(node.left,next);parent[next]=i;depth[next]=Math.incrementExact(depth[i]);next++;}
            if(node.right!=null){right[i]=next;nodes[next]=node.right;ids.put(node.right,next);parent[next]=i;depth[next]=Math.incrementExact(depth[i]);next++;}
        }
        System.arraycopy(parent,0,up[0],0,n);
        for(int level=1;level<levels;level++)for(int i=0;i<n;i++)up[level][i]=up[level-1][up[level-1][i]];
        ArrayDeque<Visit> work=new ArrayDeque<>();work.push(new Visit(0,false));int timer=0;
        while(!work.isEmpty()) {
            Visit visit=work.pop();int id=visit.id();if(visit.exit()){tout[id]=timer;continue;}
            tin[id]=timer++;work.push(new Visit(id,true));if(right[id]>=0)work.push(new Visit(right[id],false));if(left[id]>=0)work.push(new Visit(left[id],false));
        }
    }
    public int size(){return nodes.length;}
    private int id(TreeTraversals.Node node){Integer found=ids.get(node);if(found==null)throw new IllegalArgumentException("node outside snapshot");return found;}
    public int depth(TreeTraversals.Node node){return depth[id(node)];}
    public int entry(TreeTraversals.Node node){return tin[id(node)];}
    public int exit(TreeTraversals.Node node){return tout[id(node)];}
    public boolean isAncestor(TreeTraversals.Node ancestor,TreeTraversals.Node descendant){int a=id(ancestor),b=id(descendant);return tin[a]<=tin[b]&&tin[b]<tout[a];}
    private int lift(int node,int steps){for(int bit=0;steps!=0;bit++,steps>>>=1)if((steps&1)!=0)node=up[bit][node];return node;}
    public Optional<TreeTraversals.Node> kthAncestor(TreeTraversals.Node node,long k){int v=id(node);if(k<0)throw new IllegalArgumentException("negative k");return k>depth[v]?Optional.empty():Optional.of(nodes[lift(v,(int)k)]);}
    private int lca(int a,int b){if(depth[a]<depth[b]){int swap=a;a=b;b=swap;}a=lift(a,depth[a]-depth[b]);if(a==b)return a;for(int bit=up.length-1;bit>=0;bit--)if(up[bit][a]!=up[bit][b]){a=up[bit][a];b=up[bit][b];}return parent[a];}
    public TreeTraversals.Node lowestCommonAncestor(TreeTraversals.Node a,TreeTraversals.Node b){return nodes[lca(id(a),id(b))];}
    public int distance(TreeTraversals.Node a,TreeTraversals.Node b){int u=id(a),v=id(b),p=lca(u,v);return Math.toIntExact((long)depth[u]+depth[v]-2L*depth[p]);}
    private int[] distances(int source) {
        int[] distance=new int[nodes.length];Arrays.fill(distance,-1);distance[source]=0;ArrayDeque<Integer> queue=new ArrayDeque<>();queue.add(source);
        while(!queue.isEmpty()){int v=queue.removeFirst();for(int next:new int[]{left[v],right[v],parent[v]})if(next>=0&&distance[next]<0){distance[next]=Math.incrementExact(distance[v]);queue.addLast(next);}}
        return distance;
    }
    /** Returned in original root-BFS snapshot order; k counts edges. */
    public List<TreeTraversals.Node> nodesAtDistance(TreeTraversals.Node source,long k){int start=id(source);if(k<0)throw new IllegalArgumentException("negative k");if(k>=nodes.length)return List.of();int[] distance=distances(start);List<TreeTraversals.Node> output=new ArrayList<>();for(int i=0;i<nodes.length;i++)if(distance[i]==k)output.add(nodes[i]);return List.copyOf(output);}
    /** One unit per edge, simultaneous spread through all neighbors; source must belong. */
    public int burningTime(TreeTraversals.Node source){int best=0;for(int distance:distances(id(source)))best=Math.max(best,distance);return best;}
    public static void main(String[] args) {
        TreeTraversals.Node root=TreeTraversals.sample();TreeIndex index=new TreeIndex(root);
        System.out.println(index.lowestCommonAncestor(root.left.left,root.left.right).value);
        System.out.println(index.distance(root.left.left,root.right.right));System.out.println(index.burningTime(root.left.left));
        System.out.println(index.nodesAtDistance(root.left,2).stream().map(node->node.value).toList());
    }
}
