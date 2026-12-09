import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Deque;
import java.util.List;
import java.util.PriorityQueue;

public final class GraphAlgorithms {
    private GraphAlgorithms() { }
    record Edge(int to,long weight) { }
    record State(int node,long distance) { }
    static long[] dijkstra(List<List<Edge>> g,int source) {
        long[] d=new long[g.size()];Arrays.fill(d,Long.MAX_VALUE);d[source]=0;
        PriorityQueue<State> pq=new PriorityQueue<>(Comparator.comparingLong(State::distance));pq.add(new State(source,0));
        while(!pq.isEmpty()){State s=pq.poll();if(s.distance()!=d[s.node()])continue;
            for(Edge e:g.get(s.node())){if(e.weight()<0)throw new IllegalArgumentException("negative edge");
                long nd=Math.addExact(s.distance(),e.weight());if(nd<d[e.to()]){d[e.to()]=nd;pq.add(new State(e.to(),nd));}}
        } return d;
    }
    static int[] bfs(List<List<Integer>> g,int source){
        int[] dist=new int[g.size()];Arrays.fill(dist,-1);dist[source]=0;Deque<Integer> q=new ArrayDeque<>();q.add(source);
        while(!q.isEmpty()){int u=q.remove();for(int v:g.get(u))if(dist[v]<0){dist[v]=dist[u]+1;q.add(v);}}
        return dist;
    }
    static int find(int[] p,int x){if(p[x]!=x)p[x]=find(p,p[x]);return p[x];}
    static boolean union(int[] p,int[] size,int a,int b){a=find(p,a);b=find(p,b);if(a==b)return false;if(size[a]<size[b]){int t=a;a=b;b=t;}p[b]=a;size[a]+=size[b];return true;}
    public static void main(String[] args){
        List<List<Edge>> w=new ArrayList<>();for(int i=0;i<4;i++)w.add(new ArrayList<>());
        w.get(0).add(new Edge(1,4));w.get(0).add(new Edge(2,1));w.get(2).add(new Edge(1,2));w.get(1).add(new Edge(3,1));w.get(2).add(new Edge(3,5));
        if(!Arrays.equals(dijkstra(w,0),new long[]{0,3,1,4}))throw new AssertionError();
        List<List<Integer>> u=new ArrayList<>();for(int i=0;i<4;i++)u.add(new ArrayList<>());u.get(0).add(1);u.get(1).add(0);u.get(1).add(2);u.get(2).add(1);
        if(!Arrays.equals(bfs(u,0),new int[]{0,1,2,-1}))throw new AssertionError();
        int[] p={0,1,2},sz={1,1,1};if(!union(p,sz,0,1)||union(p,sz,1,0)||find(p,0)!=find(p,1))throw new AssertionError();
        System.out.println("GraphAlgorithms checks passed");
    }
}
