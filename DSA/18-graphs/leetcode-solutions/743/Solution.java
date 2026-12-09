import java.util.*;
import java.math.BigInteger;
public final class Solution {
public int networkDelayTime(int[][] times,int n,int k){List<GraphCore.Edge> edges=new ArrayList<>();for(int[] time:times){if(time.length!=3)throw new IllegalArgumentException("three values required");edges.add(new GraphCore.Edge(time[0]-1,time[1]-1,time[2]));}BigInteger[] distance=new GraphCore(n,true,edges).dijkstra(k-1);BigInteger maximum=BigInteger.ZERO;for(BigInteger value:distance){if(value==null)return -1;maximum=maximum.max(value);}return maximum.intValueExact();}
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
    private record Pending(int vertex,BigInteger distance) { }
    public BigInteger[] dijkstra(int source){vertex(source);for(Edge e:edges)if(e.weight()<0)throw new IllegalArgumentException("nonnegative weights required");BigInteger[] distance=new BigInteger[vertices()];PriorityQueue<Pending> pending=new PriorityQueue<>(Comparator.comparing(Pending::distance).thenComparingInt(Pending::vertex));distance[source]=BigInteger.ZERO;pending.add(new Pending(source,BigInteger.ZERO));while(!pending.isEmpty()){Pending p=pending.remove();if(!p.distance().equals(distance[p.vertex()]))continue;for(Arc a:adjacency.get(p.vertex())){BigInteger candidate=p.distance().add(BigInteger.valueOf(a.weight()));if(distance[a.to()]==null||candidate.compareTo(distance[a.to()])<0){distance[a.to()]=candidate;pending.add(new Pending(a.to(),candidate));}}}return distance;}
}

}
