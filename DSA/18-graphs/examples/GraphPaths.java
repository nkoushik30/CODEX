import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.List;

/** Three shortest-path algorithms with explicit negative-cycle and input contracts. */
public final class GraphPaths {
    private GraphPaths() { }
    public static final long INF = Long.MAX_VALUE / 4;
    public record Edge(int from, int to, long weight) { }
    public record BellmanResult(long[] distance, boolean reachableNegativeCycle) { }
    public record FloydResult(long[][] distance, boolean negativeCycle) { }
    private static void validate(int vertices, List<Edge> edges) {
        if (vertices < 0) throw new IllegalArgumentException("negative vertex count");
        for (Edge e : edges) {
            if (e.from()<0 || e.from()>=vertices || e.to()<0 || e.to()>=vertices)
                throw new IllegalArgumentException("invalid endpoint");
            // Enforce ample headroom; all finite simple paths must remain within sentinel bounds.
            if (e.weight() <= -INF / Math.max(1, vertices) || e.weight() >= INF / Math.max(1,vertices))
                throw new IllegalArgumentException("weight too large for this fixed-width implementation");
        }
    }
    private static long plus(long a,long b) {
        long sum=Math.addExact(a,b);
        if(sum<=-INF || sum>=INF) throw new ArithmeticException("path exceeds supported range");
        return sum;
    }
    /** If the flag is true, returned distances are provisional and must not be used as shortest paths. */
    public static BellmanResult bellmanFord(int vertices, List<Edge> edges, int source) {
        validate(vertices,edges);
        if(source<0||source>=vertices) throw new IllegalArgumentException("source out of range");
        long[] distance=new long[vertices];Arrays.fill(distance,INF);distance[source]=0;
        // Snapshot passes guarantee each round represents walks of at most round edges.
        for(int pass=1;pass<vertices;pass++) {
            long[] next=distance.clone();boolean changed=false;
            for(Edge edge:edges) {
                if(distance[edge.from()]==INF)continue;
                long candidate=plus(distance[edge.from()],edge.weight());
                if(candidate<next[edge.to()]){next[edge.to()]=candidate;changed=true;}
            }
            distance=next;if(!changed)break;
        }
        for(Edge edge:edges) {
            if(distance[edge.from()]!=INF && plus(distance[edge.from()],edge.weight())<distance[edge.to()])
                return new BellmanResult(distance,true);
        }
        return new BellmanResult(distance,false);
    }
    /** All-pairs distances; negative-cycle flag invalidates unqualified shortest-distance use. */
    public static FloydResult floydWarshall(int vertices,List<Edge> edges) {
        validate(vertices,edges);
        long[][] distance=new long[vertices][vertices];
        for(int i=0;i<vertices;i++){Arrays.fill(distance[i],INF);distance[i][i]=0;}
        for(Edge edge:edges)distance[edge.from()][edge.to()]=Math.min(distance[edge.from()][edge.to()],edge.weight());
        // With a negative cycle, repeated updates may underflow meaningful distance bounds.
        // Detect one before starting each stage; the flag, not provisional numbers, is the result then.
        for(int k=0;k<vertices;k++) {
            for(int i=0;i<vertices;i++)if(distance[i][i]<0)return new FloydResult(distance,true);
            for(int i=0;i<vertices;i++)for(int j=0;j<vertices;j++) {
                if(distance[i][k]==INF||distance[k][j]==INF)continue;
                distance[i][j]=Math.min(distance[i][j],plus(distance[i][k],distance[k][j]));
                if(i==j&&distance[i][i]<0)return new FloydResult(distance,true);
            }
        }
        return new FloydResult(distance,false);
    }
    private record Pending(int node,long distance) { }
    public static long[] zeroOneBfs(int vertices,List<Edge> edges,int source) {
        validate(vertices,edges);
        if(source<0||source>=vertices)throw new IllegalArgumentException("invalid source");
        List<List<Edge>> adjacency=new ArrayList<>();for(int i=0;i<vertices;i++)adjacency.add(new ArrayList<>());
        for(Edge e:edges){if(e.weight()!=0&&e.weight()!=1)throw new IllegalArgumentException("requires 0/1 weights");adjacency.get(e.from()).add(e);}
        long[] distance=new long[vertices];Arrays.fill(distance,INF);distance[source]=0;
        Deque<Pending> deque=new ArrayDeque<>();deque.add(new Pending(source,0));
        boolean[] settled=new boolean[vertices];
        while(!deque.isEmpty()) {
            Pending pending=deque.removeFirst();int node=pending.node();
            if(pending.distance()!=distance[node]||settled[node])continue;
            settled[node]=true;
            for(Edge edge:adjacency.get(node)) {
                long candidate=distance[node]+edge.weight();
                if(candidate<distance[edge.to()]) {
                    distance[edge.to()]=candidate;Pending next=new Pending(edge.to(),candidate);
                    if(edge.weight()==0)deque.addFirst(next);else deque.addLast(next);
                }
            }
        }
        return distance;
    }
    public static void main(String[] args) {
        List<Edge> edges=List.of(new Edge(0,1,4),new Edge(0,2,5),new Edge(1,2,-2));
        System.out.println(Arrays.toString(bellmanFord(4,edges,0).distance()));
        System.out.println(Arrays.deepToString(floydWarshall(4,edges).distance()));
        System.out.println(Arrays.toString(zeroOneBfs(3,List.of(new Edge(0,1,1),new Edge(0,2,0),new Edge(2,1,0)),0)));
    }
}
