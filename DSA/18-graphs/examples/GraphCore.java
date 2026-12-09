import java.math.BigInteger;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.OptionalInt;
import java.util.PriorityQueue;

/** Immutable directed/undirected weighted multigraph; parallel edges and self-loops are retained. */
public final class GraphCore {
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
    /** Arc multiplicities; undirected self-loop has two incidences and contributes two on diagonal. */
    public long[][] matrix(){long[][] result=new long[vertices()][vertices()];for(int v=0;v<vertices();v++)for(Arc a:adjacency.get(v))result[v][a.to()]++;return result;}
    public GraphCore reverse(){if(!directed)return this;List<Edge> result=new ArrayList<>();for(Edge e:edges)result.add(new Edge(e.to(),e.from(),e.weight()));return new GraphCore(vertices(),true,result);}
    public static final class Bfs {
        private final int[] distance,parent;
        private Bfs(int[] distance,int[] parent){this.distance=distance;this.parent=parent;}
        public int[] distances(){return distance.clone();}
        /** Empty for unreachable, source singleton for a source. Parent roots identify any multi-source origin. */
        public List<Integer> pathTo(int target){if(target<0||target>=distance.length)throw new IllegalArgumentException("invalid vertex");if(distance[target]<0)return List.of();List<Integer> path=new ArrayList<>();for(int v=target;;v=parent[v]){path.add(v);if(parent[v]==v)break;}Collections.reverse(path);return List.copyOf(path);}
    }
    /** Unweighted distances ignore numeric edge weights. Duplicate sources are harmless. */
    public Bfs bfs(int... sources){int[] distance=new int[vertices()],parent=new int[vertices()];Arrays.fill(distance,-1);Arrays.fill(parent,-1);for(int source:sources)vertex(source);ArrayDeque<Integer> queue=new ArrayDeque<>();for(int source:sources)if(distance[source]<0){distance[source]=0;parent[source]=source;queue.addLast(source);}while(!queue.isEmpty()){int v=queue.removeFirst();for(Arc a:adjacency.get(v))if(distance[a.to()]<0){distance[a.to()]=distance[v]+1;parent[a.to()]=v;queue.addLast(a.to());}}return new Bfs(distance,parent);}
    private static final class Frame {final int vertex,parentEdge;int next;Frame(int vertex,int parentEdge){this.vertex=vertex;this.parentEdge=parentEdge;}}
    /** Recursive-style preorder, using explicit frames and insertion-order neighbors. */
    public List<Integer> dfs(int source){vertex(source);boolean[] seen=new boolean[vertices()];List<Integer> order=new ArrayList<>();ArrayDeque<Frame> stack=new ArrayDeque<>();seen[source]=true;order.add(source);stack.push(new Frame(source,-1));while(!stack.isEmpty()){Frame frame=stack.peek();if(frame.next==adjacency.get(frame.vertex).size()){stack.pop();continue;}Arc a=adjacency.get(frame.vertex).get(frame.next++);if(!seen[a.to()]){seen[a.to()]=true;order.add(a.to());stack.push(new Frame(a.to(),a.edge()));}}return List.copyOf(order);}
    /** Component IDs follow smallest unassigned vertex; not SCC labels on a directed graph. */
    public int[] components(){undirected();int[] result=new int[vertices()];Arrays.fill(result,-1);ArrayDeque<Integer> queue=new ArrayDeque<>();int component=0;for(int root=0;root<vertices();root++)if(result[root]<0){result[root]=component;queue.add(root);while(!queue.isEmpty()){int v=queue.remove();for(Arc a:adjacency.get(v))if(result[a.to()]<0){result[a.to()]=component;queue.add(a.to());}}component++;}return result;}
    /** Self-loop or a pair of parallel edges is a cycle; skip parent EDGE, not parent vertex. */
    public boolean undirectedCycle(){undirected();boolean[] seen=new boolean[vertices()];ArrayDeque<Frame> stack=new ArrayDeque<>();for(int root=0;root<vertices();root++)if(!seen[root]){seen[root]=true;stack.push(new Frame(root,-1));while(!stack.isEmpty()){Frame f=stack.peek();if(f.next==adjacency.get(f.vertex).size()){stack.pop();continue;}Arc a=adjacency.get(f.vertex).get(f.next++);if(a.edge()==f.parentEdge)continue;if(seen[a.to()])return true;seen[a.to()]=true;stack.push(new Frame(a.to(),a.edge()));}}return false;}
    /** One two-color assignment or absence. Caller owns returned fresh array. */
    public Optional<int[]> bipartite(){undirected();int[] color=new int[vertices()];Arrays.fill(color,-1);ArrayDeque<Integer> queue=new ArrayDeque<>();for(int root=0;root<vertices();root++)if(color[root]<0){color[root]=0;queue.add(root);while(!queue.isEmpty()){int v=queue.remove();for(Arc a:adjacency.get(v)){if(color[a.to()]<0){color[a.to()]=color[v]^1;queue.add(a.to());}else if(color[a.to()]==color[v])return Optional.empty();}}}return Optional.of(color);}
    private void directedOnly(){if(!directed)throw new IllegalArgumentException("directed graph required");}
    /** FIFO Kahn order; every parallel arc contributes to indegree. */
    public Optional<List<Integer>> kahn(){directedOnly();long[] indegree=new long[vertices()];for(List<Arc> row:adjacency)for(Arc a:row)indegree[a.to()]++;ArrayDeque<Integer> ready=new ArrayDeque<>();for(int v=0;v<vertices();v++)if(indegree[v]==0)ready.add(v);List<Integer> result=new ArrayList<>();while(!ready.isEmpty()){int v=ready.remove();result.add(v);for(Arc a:adjacency.get(v))if(--indegree[a.to()]==0)ready.add(a.to());}return result.size()==vertices()?Optional.of(List.copyOf(result)):Optional.empty();}
    /** Gray-edge detection plus reverse postorder, implemented without JVM recursion. */
    public Optional<List<Integer>> dfsTopological(){directedOnly();byte[] color=new byte[vertices()];List<Integer> post=new ArrayList<>();ArrayDeque<Frame> stack=new ArrayDeque<>();for(int root=0;root<vertices();root++)if(color[root]==0){color[root]=1;stack.push(new Frame(root,-1));while(!stack.isEmpty()){Frame f=stack.peek();if(f.next==adjacency.get(f.vertex).size()){color[f.vertex]=2;post.add(f.vertex);stack.pop();continue;}Arc a=adjacency.get(f.vertex).get(f.next++);if(color[a.to()]==1)return Optional.empty();if(color[a.to()]==0){color[a.to()]=1;stack.push(new Frame(a.to(),a.edge()));}}}Collections.reverse(post);return Optional.of(List.copyOf(post));}
    public boolean directedCycle(){return dfsTopological().isEmpty();}
    /** Exact DAG distances; null means unreachable. Negative edge weights are allowed. */
    public BigInteger[] dagDistances(int source){vertex(source);List<Integer> order=kahn().orElseThrow(()->new IllegalArgumentException("DAG required"));BigInteger[] distance=new BigInteger[vertices()];distance[source]=BigInteger.ZERO;for(int v:order)if(distance[v]!=null)for(Arc a:adjacency.get(v)){BigInteger candidate=distance[v].add(BigInteger.valueOf(a.weight()));if(distance[a.to()]==null||candidate.compareTo(distance[a.to()])<0)distance[a.to()]=candidate;}return distance;}
    private record Pending(int vertex,BigInteger distance) { }
    /** Nonnegative weights; exact costs and lazy stale entries, no finite-distance sentinel. */
    public BigInteger[] dijkstra(int source){vertex(source);for(Edge e:edges)if(e.weight()<0)throw new IllegalArgumentException("nonnegative weights required");BigInteger[] distance=new BigInteger[vertices()];PriorityQueue<Pending> pending=new PriorityQueue<>(Comparator.comparing(Pending::distance).thenComparingInt(Pending::vertex));distance[source]=BigInteger.ZERO;pending.add(new Pending(source,BigInteger.ZERO));while(!pending.isEmpty()){Pending p=pending.remove();if(!p.distance().equals(distance[p.vertex()]))continue;for(Arc a:adjacency.get(p.vertex())){BigInteger candidate=p.distance().add(BigInteger.valueOf(a.weight()));if(distance[a.to()]==null||candidate.compareTo(distance[a.to()])<0){distance[a.to()]=candidate;pending.add(new Pending(a.to(),candidate));}}}return distance;}
    /** Directed-safe bidirectional BFS: reverse edges on target side, complete layers, proven bound stop. */
    public OptionalInt bidirectionalDistance(int source,int target){vertex(source);vertex(target);if(source==target)return OptionalInt.of(0);GraphCore backward=reverse();int[] a=new int[vertices()],b=new int[vertices()];Arrays.fill(a,-1);Arrays.fill(b,-1);a[source]=0;b[target]=0;List<Integer> frontA=List.of(source),frontB=List.of(target);int depthA=0,depthB=0,best=Integer.MAX_VALUE;while(!frontA.isEmpty()&&!frontB.isEmpty()){if(best!=Integer.MAX_VALUE&&(long)depthA+depthB>=best)break;boolean forward=frontA.size()<=frontB.size();List<Integer> current=forward?frontA:frontB,next=new ArrayList<>();int[] own=forward?a:b,other=forward?b:a;GraphCore graph=forward?this:backward;for(int v:current){if(other[v]>=0)best=(int)Math.min(best,(long)own[v]+other[v]);for(Arc arc:graph.adjacency.get(v)){int to=arc.to();if(own[to]<0){own[to]=own[v]+1;next.add(to);}if(other[to]>=0)best=(int)Math.min(best,(long)own[to]+other[to]);}}if(forward){frontA=next;depthA++;}else{frontB=next;depthB++;}}return best==Integer.MAX_VALUE?OptionalInt.empty():OptionalInt.of(best);}
    public static void main(String[] args){GraphCore g=new GraphCore(5,true,List.of(new Edge(0,1,4),new Edge(0,2,1),new Edge(2,1,1),new Edge(1,3,2)));System.out.println(Arrays.toString(g.bfs(0).distances()));System.out.println(g.dfs(0));System.out.println(g.kahn());System.out.println(Arrays.toString(g.dijkstra(0)));System.out.println(g.bidirectionalDistance(0,3));}
}
