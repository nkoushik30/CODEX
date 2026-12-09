import java.util.*;
import java.math.BigInteger;
public final class Solution {
private GraphCore courses(int n,int[][] prerequisites){List<GraphCore.Edge> edges=new ArrayList<>();for(int[] pair:prerequisites){if(pair.length!=2)throw new IllegalArgumentException("pair required");edges.add(new GraphCore.Edge(pair[1],pair[0],1));}return new GraphCore(n,true,edges);}public int[] findOrder(int n,int[][] prerequisites){return courses(n,prerequisites).kahn().orElse(List.of()).stream().mapToInt(Integer::intValue).toArray();}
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
    private void directedOnly(){if(!directed)throw new IllegalArgumentException("directed graph required");}
    public Optional<List<Integer>> kahn(){directedOnly();long[] indegree=new long[vertices()];for(List<Arc> row:adjacency)for(Arc a:row)indegree[a.to()]++;ArrayDeque<Integer> ready=new ArrayDeque<>();for(int v=0;v<vertices();v++)if(indegree[v]==0)ready.add(v);List<Integer> result=new ArrayList<>();while(!ready.isEmpty()){int v=ready.remove();result.add(v);for(Arc a:adjacency.get(v))if(--indegree[a.to()]==0)ready.add(a.to());}return result.size()==vertices()?Optional.of(List.copyOf(result)):Optional.empty();}
}

}
