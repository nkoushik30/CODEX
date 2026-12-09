import java.util.*;
class Solution {
public int amountOfTime(TreeNode root,int start){ArrayDeque<TreeNode> work=new ArrayDeque<>();if(root!=null)work.push(root);while(!work.isEmpty()){TreeNode node=work.pop();if(node.val==start)return new Engine(root).burningTime(node);if(node.left!=null)work.push(node.left);if(node.right!=null)work.push(node.right);}throw new IllegalArgumentException("start missing");}
private static final class Engine {
private static int countNodes(TreeNode root){if(root==null)return 0;ArrayDeque<TreeNode> work=new ArrayDeque<>();work.push(root);int count=0;while(!work.isEmpty()){TreeNode node=work.pop();count=Math.incrementExact(count);if(node.left!=null)work.push(node.left);if(node.right!=null)work.push(node.right);}return count;}
    private final TreeNode[] nodes;
    private final int[] parent,left,right,depth,tin,tout;
    private final int[][] up;
    private final Map<TreeNode,Integer> ids=new IdentityHashMap<>();
    private record Visit(int id,boolean exit) { }
    public Engine(TreeNode root) {
        int n=countNodes(root);nodes=new TreeNode[n];parent=new int[n];left=new int[n];right=new int[n];depth=new int[n];tin=new int[n];tout=new int[n];Arrays.fill(left,-1);Arrays.fill(right,-1);
        int levels=n==0?0:32-Integer.numberOfLeadingZeros(n);up=new int[levels][n];if(n==0)return;
        nodes[0]=root;ids.put(root,0);int next=1;
        for(int i=0;i<next;i++) {
            TreeNode node=nodes[i];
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
    private int id(TreeNode node){Integer found=ids.get(node);if(found==null)throw new IllegalArgumentException("node outside snapshot");return found;}
    public int depth(TreeNode node){return depth[id(node)];}
    public int entry(TreeNode node){return tin[id(node)];}
    public int exit(TreeNode node){return tout[id(node)];}
    public boolean isAncestor(TreeNode ancestor,TreeNode descendant){int a=id(ancestor),b=id(descendant);return tin[a]<=tin[b]&&tin[b]<tout[a];}
    private int lift(int node,int steps){for(int bit=0;steps!=0;bit++,steps>>>=1)if((steps&1)!=0)node=up[bit][node];return node;}
    public Optional<TreeNode> kthAncestor(TreeNode node,long k){int v=id(node);if(k<0)throw new IllegalArgumentException("negative k");return k>depth[v]?Optional.empty():Optional.of(nodes[lift(v,(int)k)]);}
    private int lca(int a,int b){if(depth[a]<depth[b]){int swap=a;a=b;b=swap;}a=lift(a,depth[a]-depth[b]);if(a==b)return a;for(int bit=up.length-1;bit>=0;bit--)if(up[bit][a]!=up[bit][b]){a=up[bit][a];b=up[bit][b];}return parent[a];}
    public TreeNode lowestCommonAncestor(TreeNode a,TreeNode b){return nodes[lca(id(a),id(b))];}
    public int distance(TreeNode a,TreeNode b){int u=id(a),v=id(b),p=lca(u,v);return Math.toIntExact((long)depth[u]+depth[v]-2L*depth[p]);}
    private int[] distances(int source) {
        int[] distance=new int[nodes.length];Arrays.fill(distance,-1);distance[source]=0;ArrayDeque<Integer> queue=new ArrayDeque<>();queue.add(source);
        while(!queue.isEmpty()){int v=queue.removeFirst();for(int next:new int[]{left[v],right[v],parent[v]})if(next>=0&&distance[next]<0){distance[next]=Math.incrementExact(distance[v]);queue.addLast(next);}}
        return distance;
    }
    /** Returned in original root-BFS snapshot order; k counts edges. */
    public List<TreeNode> nodesAtDistance(TreeNode source,long k){int start=id(source);if(k<0)throw new IllegalArgumentException("negative k");if(k>=nodes.length)return List.of();int[] distance=distances(start);List<TreeNode> output=new ArrayList<>();for(int i=0;i<nodes.length;i++)if(distance[i]==k)output.add(nodes[i]);return List.copyOf(output);}
    /** One unit per edge, simultaneous spread through all neighbors; source must belong. */
    public int burningTime(TreeNode source){int best=0;for(int distance:distances(id(source)))best=Math.max(best,distance);return best;}
}

}
