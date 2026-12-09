import java.util.*;
import java.math.BigInteger;
public final class Solution {
public boolean isBipartite(int[][] graph){List<GraphCore.Edge> edges=new ArrayList<>();for(int v=0;v<graph.length;v++)for(int to:graph[v]){if(to<0||to>=graph.length)throw new IllegalArgumentException("endpoint required");if(v<=to)edges.add(new GraphCore.Edge(v,to,1));}return new GraphCore(graph.length,false,edges).bipartite().isPresent();}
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
    public Optional<int[]> bipartite(){undirected();int[] color=new int[vertices()];Arrays.fill(color,-1);ArrayDeque<Integer> queue=new ArrayDeque<>();for(int root=0;root<vertices();root++)if(color[root]<0){color[root]=0;queue.add(root);while(!queue.isEmpty()){int v=queue.remove();for(Arc a:adjacency.get(v)){if(color[a.to()]<0){color[a.to()]=color[v]^1;queue.add(a.to());}else if(color[a.to()]==color[v])return Optional.empty();}}}return Optional.of(color);}
}

}
