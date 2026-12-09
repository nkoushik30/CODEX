import java.util.*;
import java.math.BigInteger;
public final class Solution {
public int findCircleNum(int[][] connected){int n=connected.length;for(int[] row:connected)if(row.length!=n)throw new IllegalArgumentException("square matrix required");List<GraphCore.Edge> edges=new ArrayList<>();for(int i=0;i<n;i++)for(int j=0;j<i;j++){if(connected[i][j]!=connected[j][i])throw new IllegalArgumentException("symmetric required");if(connected[i][j]!=0)edges.add(new GraphCore.Edge(i,j,1));}int[] ids=new GraphCore(n,false,edges).components();int count=0;for(int id:ids)count=Math.max(count,id+1);return count;}
private static final class GraphCore {
    public record Edge(int from,int to,long weight) { }
    public record Arc(int to,int edge,long weight) { }
    private final boolean directed;
    private final List<Edge> edges;
    private final List<List<Arc>> adjacency;
    public GraphCore(int vertices,boolean directed,List<Edge> edges){if(vertices<0)throw new IllegalArgumentException("negative vertices");this.directed=directed;this.edges=List.copyOf(edges);List<List<Arc>> rows=new ArrayList<>();for(int i=0;i<vertices;i++)rows.add(new ArrayList<>());for(int id=0;id<this.edges.size();id++){Edge e=this.edges.get(id);if(e.from()<0||e.from()>=vertices||e.to()<0||e.to()>=vertices)throw new IllegalArgumentException("invalid endpoint");rows.get(e.from()).add(new Arc(e.to(),id,e.weight()));if(!directed)rows.get(e.to()).add(new Arc(e.from(),id,e.weight()));}List<List<Arc>> frozen=new ArrayList<>();for(List<Arc> row:rows)frozen.add(List.copyOf(row));adjacency=List.copyOf(frozen);}
    public int vertices(){return adjacency.size();}
    public boolean directed(){return directed;}
    public List<Edge> edges(){return edges;}
    public List<Arc> neighbors(int vertex){vertex(vertex);return adjacency.get(vertex);}
    private void vertex(int vertex){if(vertex<0||vertex>=vertices())throw new IllegalArgumentException("invalid vertex");}
    private void undirected(){if(directed)throw new IllegalArgumentException("undirected graph required");}
    public int[] components(){undirected();int[] result=new int[vertices()];Arrays.fill(result,-1);ArrayDeque<Integer> queue=new ArrayDeque<>();int component=0;for(int root=0;root<vertices();root++)if(result[root]<0){result[root]=component;queue.add(root);while(!queue.isEmpty()){int v=queue.remove();for(Arc a:adjacency.get(v))if(result[a.to()]<0){result[a.to()]=component;queue.add(a.to());}}component++;}return result;}
}

}
