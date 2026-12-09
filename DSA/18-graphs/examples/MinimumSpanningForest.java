import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

/** Minimum spanning forest of an undirected graph; permits negative and parallel edges. */
public final class MinimumSpanningForest {
    private MinimumSpanningForest() { }
    public record Edge(int a,int b,long weight) { }
    public record Result(long totalWeight,List<Edge> edges,int components) { }
    public static final class Dsu {
        private final int[] parent;
        private final int[] size;
        private int components;
        public Dsu(int n){
            if(n<0)throw new IllegalArgumentException();parent=new int[n];size=new int[n];components=n;
            for(int i=0;i<n;i++){parent[i]=i;size[i]=1;}
        }
        public int find(int node){
            if(node<0||node>=parent.length)throw new IllegalArgumentException("invalid vertex");
            int root=node;while(root!=parent[root])root=parent[root];
            while(node!=root){int next=parent[node];parent[node]=root;node=next;}return root;
        }
        public boolean union(int a,int b){
            a=find(a);b=find(b);if(a==b)return false;
            if(size[a]<size[b]){int temp=a;a=b;b=temp;}
            parent[b]=a;size[a]+=size[b];components--;return true;
        }
        public int components(){return components;}
    }
    private static void validate(int n,List<Edge> edges){
        if(n<0)throw new IllegalArgumentException("negative n");
        for(Edge e:edges)if(e.a()<0||e.a()>=n||e.b()<0||e.b()>=n)throw new IllegalArgumentException("bad endpoint");
    }
    public static Result kruskal(int n,List<Edge> input){
        validate(n,input);List<Edge> sorted=new ArrayList<>(input);sorted.sort(Comparator.comparingLong(Edge::weight));
        Dsu dsu=new Dsu(n);List<Edge> forest=new ArrayList<>();long total=0;
        for(Edge edge:sorted)if(dsu.union(edge.a(),edge.b())){forest.add(edge);total=Math.addExact(total,edge.weight());}
        return new Result(total,List.copyOf(forest),dsu.components());
    }
    private record Candidate(int from,int to,long weight) { }
    public static Result prim(int n,List<Edge> edges){
        validate(n,edges);List<List<Candidate>> adjacency=new ArrayList<>();
        for(int i=0;i<n;i++)adjacency.add(new ArrayList<>());
        for(Edge edge:edges){adjacency.get(edge.a()).add(new Candidate(edge.a(),edge.b(),edge.weight()));adjacency.get(edge.b()).add(new Candidate(edge.b(),edge.a(),edge.weight()));}
        boolean[] visited=new boolean[n];List<Edge> forest=new ArrayList<>();long total=0;int components=0;
        PriorityQueue<Candidate> queue=new PriorityQueue<>(Comparator.comparingLong(Candidate::weight));
        for(int start=0;start<n;start++){
            if(visited[start])continue;components++;visited[start]=true;queue.addAll(adjacency.get(start));
            while(!queue.isEmpty()){
                Candidate edge=queue.remove();if(visited[edge.to()])continue;
                visited[edge.to()]=true;forest.add(new Edge(edge.from(),edge.to(),edge.weight()));total=Math.addExact(total,edge.weight());
                for(Candidate next:adjacency.get(edge.to()))if(!visited[next.to()])queue.add(next);
            }
        }
        return new Result(total,List.copyOf(forest),components);
    }
    public static void main(String[] args){
        List<Edge> edges=List.of(new Edge(0,1,4),new Edge(0,2,1),new Edge(1,2,2),new Edge(3,4,-3));
        System.out.println(kruskal(5,edges));System.out.println(prim(5,edges));
    }
}
