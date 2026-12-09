import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;

public final class TreeDynamic {
    private TreeDynamic() { }
    private record Topology(List<TreeTraversals.Node> nodes,int[] parent,int[] left,int[] right,int[] depth) { }
    private static Topology capture(TreeTraversals.Node root) {
        int n=TreeMetrics.analyze(root).nodes();List<TreeTraversals.Node> nodes=new ArrayList<>(n);int[] parent=new int[n],left=new int[n],right=new int[n],depth=new int[n];java.util.Arrays.fill(left,-1);java.util.Arrays.fill(right,-1);if(root!=null)nodes.add(root);
        for(int i=0;i<nodes.size();i++) {
            TreeTraversals.Node node=nodes.get(i);
            if(node.left!=null){left[i]=nodes.size();parent[nodes.size()]=i;depth[nodes.size()]=depth[i]+1;nodes.add(node.left);}
            if(node.right!=null){right[i]=nodes.size();parent[nodes.size()]=i;depth[nodes.size()]=depth[i]+1;nodes.add(node.right);}
        }
        return new Topology(List.copyOf(nodes),parent,left,right,depth);
    }
    /** Maximum-weight independent set; weights are node int values, empty set allowed. */
    public static long independentSet(TreeTraversals.Node root) {
        Topology t=capture(root);int n=t.nodes().size();if(n==0)return 0;long[] take=new long[n],skip=new long[n];
        for(int i=n-1;i>=0;i--) {
            take[i]=t.nodes().get(i).value;
            for(int child:new int[]{t.left()[i],t.right()[i]})if(child>=0){take[i]=Math.addExact(take[i],skip[child]);skip[i]=Math.addExact(skip[i],Math.max(take[child],skip[child]));}
        }
        return Math.max(take[0],skip[0]);
    }
    /** Minimum number of chosen vertices covering every edge. Isolated root needs none. */
    public static int minimumVertexCover(TreeTraversals.Node root) {
        Topology t=capture(root);int n=t.nodes().size();if(n==0)return 0;int[] take=new int[n],skip=new int[n];
        for(int i=n-1;i>=0;i--) {
            take[i]=1;
            for(int child:new int[]{t.left()[i],t.right()[i]})if(child>=0){take[i]=Math.addExact(take[i],Math.min(take[child],skip[child]));skip[i]=Math.addExact(skip[i],take[child]);}
        }
        return Math.min(take[0],skip[0]);
    }
    /** Sum of unit-edge distances from EVERY node; reroot across each edge once. */
    public static Map<TreeTraversals.Node,Long> distanceSums(TreeTraversals.Node root) {
        Topology t=capture(root);int n=t.nodes().size();Map<TreeTraversals.Node,Long> output=new IdentityHashMap<>();if(n==0)return Collections.unmodifiableMap(output);
        int[] size=new int[n];java.util.Arrays.fill(size,1);long[] answer=new long[n];
        for(int depth:t.depth())answer[0]=Math.addExact(answer[0],depth);
        for(int i=n-1;i>0;i--)size[t.parent()[i]]=Math.addExact(size[t.parent()[i]],size[i]);
        for(int i=1;i<n;i++)answer[i]=Math.addExact(answer[t.parent()[i]],(long)n-2L*size[i]);
        for(int i=0;i<n;i++)output.put(t.nodes().get(i),answer[i]);return Collections.unmodifiableMap(output);
    }
    /** General unweighted undirected tree; validates n-1 edges, ownership and connectivity. */
    public static long[] distanceSumsGraph(int n,int[][] edges) {
        if(n<0||edges.length!=(n==0?0:n-1))throw new IllegalArgumentException("invalid size/edge count");
        List<List<Integer>> graph=new ArrayList<>(n);for(int i=0;i<n;i++)graph.add(new ArrayList<>());
        for(int[] edge:edges){if(edge.length!=2||edge[0]<0||edge[0]>=n||edge[1]<0||edge[1]>=n||edge[0]==edge[1])throw new IllegalArgumentException("invalid edge");graph.get(edge[0]).add(edge[1]);graph.get(edge[1]).add(edge[0]);}
        if(n==0)return new long[0];int[] parent=new int[n],depth=new int[n],order=new int[n];java.util.Arrays.fill(parent,-1);parent[0]=0;order[0]=0;int count=1;
        for(int at=0;at<count;at++) {int v=order[at];for(int next:graph.get(v)){if(next==parent[v])continue;if(parent[next]!=-1)throw new IllegalArgumentException("cycle or duplicate edge");parent[next]=v;depth[next]=Math.incrementExact(depth[v]);order[count++]=next;}}
        if(count!=n)throw new IllegalArgumentException("disconnected tree");int[] size=new int[n];java.util.Arrays.fill(size,1);long[] answer=new long[n];
        for(int value:depth)answer[0]=Math.addExact(answer[0],value);
        for(int at=n-1;at>0;at--){int v=order[at];size[parent[v]]=Math.addExact(size[parent[v]],size[v]);}
        for(int at=1;at<n;at++){int v=order[at];answer[v]=Math.addExact(answer[parent[v]],(long)n-2L*size[v]);}
        return answer;
    }
    public static void main(String[] args) {
        TreeTraversals.Node root=TreeTraversals.sample();System.out.println(independentSet(root));System.out.println(minimumVertexCover(root));
        Map<TreeTraversals.Node,Long> sums=distanceSums(root);System.out.println(sums.get(root)+" "+sums.get(root.left)+" "+sums.get(root.right));
    }
}
