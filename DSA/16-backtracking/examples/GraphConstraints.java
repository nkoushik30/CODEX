import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public final class GraphConstraints {
    private GraphConstraints() { }
    private static int graph(boolean[][] graph,boolean undirected,BacktrackingGenerators.Limits limits){int n=graph.length;for(boolean[] row:graph)if(row.length!=n)throw new IllegalArgumentException("square graph required");if(undirected)for(int i=0;i<n;i++)for(int j=0;j<n;j++)if(i==j&&graph[i][j]||graph[i][j]!=graph[j][i])throw new IllegalArgumentException("simple undirected graph required");if(n>limits.depth())throw new IllegalStateException("required depth exceeds limit");return n;}
    /** One coloring with labels0..colors-1, or absent; graph must be simple undirected. */
    public static Optional<int[]> coloring(boolean[][] graph,int colors,BacktrackingGenerators.Limits limits){if(colors<0)throw new IllegalArgumentException("negative colors");int n=graph(graph,true,limits);int[] assigned=new int[n];Arrays.fill(assigned,-1);return Optional.ofNullable(color(graph,Math.min(colors,n),assigned,0,new BacktrackingGenerators.Guard(limits)));}
    private static int[] color(boolean[][] graph,int palette,int[] assigned,int done,BacktrackingGenerators.Guard guard){
        guard.enter(done);if(done==graph.length){guard.result();return assigned.clone();}int best=-1,minimum=Integer.MAX_VALUE;boolean[] blockedBest=null;
        for(int v=0;v<graph.length;v++)if(assigned[v]<0){boolean[] blocked=new boolean[palette];for(int u=0;u<graph.length;u++)if(graph[v][u]&&assigned[u]>=0)blocked[assigned[u]]=true;int available=0;for(boolean no:blocked)if(!no)available++;if(available==0)return null;if(available<minimum){minimum=available;best=v;blockedBest=blocked;}}
        if(best<0)throw new AssertionError();for(int value=0;value<palette;value++)if(!blockedBest[value]){assigned[best]=value;try{int[] result=color(graph,palette,assigned,done+1,guard);if(result!=null)return result;}finally{assigned[best]=-1;}}return null;
    }
    /** Directed edges allowed; one simple path visiting every vertex exactly once. */
    public static Optional<List<Integer>> hamiltonianPath(boolean[][] graph,BacktrackingGenerators.Limits limits){
        int n=graph(graph,false,limits);boolean[] used=new boolean[n];List<Integer> path=new ArrayList<>();BacktrackingGenerators.Guard guard=new BacktrackingGenerators.Guard(limits);if(n==0){guard.enter(0);guard.result();return Optional.of(List.of());}
        for(int start=0;start<n;start++){used[start]=true;path.add(start);try{List<Integer> result=hamiltonian(graph,used,path,guard);if(result!=null)return Optional.of(result);}finally{path.remove(path.size()-1);used[start]=false;}}return Optional.empty();
    }
    private static List<Integer> hamiltonian(boolean[][] graph,boolean[] used,List<Integer> path,BacktrackingGenerators.Guard guard){
        guard.enter(path.size());if(path.size()==graph.length){guard.result();return List.copyOf(path);}int last=path.get(path.size()-1);
        for(int next=0;next<graph.length;next++)if(!used[next]&&graph[last][next]){used[next]=true;path.add(next);try{List<Integer> result=hamiltonian(graph,used,path,guard);if(result!=null)return result;}finally{path.remove(path.size()-1);used[next]=false;}}return null;
    }
    public record CostPath(BigInteger cost,List<Integer> path) {public CostPath {path=List.copyOf(path);}}
    private static final class Best {private CostPath value;}
    /** Nonnegative weights, -1 absent; exact optimum or absence, never a partial best on limit. */
    public static Optional<CostPath> minimumHamiltonianPath(long[][] cost,BacktrackingGenerators.Limits limits){
        int n=cost.length;for(long[] row:cost)if(row.length!=n)throw new IllegalArgumentException("square costs required");for(long[] row:cost)for(long value:row)if(value< -1)throw new IllegalArgumentException("weights nonnegative or -1 absent");if(n>limits.depth())throw new IllegalStateException("required depth exceeds limit");BacktrackingGenerators.Guard guard=new BacktrackingGenerators.Guard(limits);
        if(n==0){guard.enter(0);guard.result();return Optional.of(new CostPath(BigInteger.ZERO,List.of()));}BigInteger[] outgoing=new BigInteger[n];
        for(int v=0;v<n;v++){Long minimum=null;for(int u=0;u<n;u++)if(v!=u&&cost[v][u]>=0&&(minimum==null||cost[v][u]<minimum))minimum=cost[v][u];outgoing[v]=minimum==null?BigInteger.ZERO:BigInteger.valueOf(minimum);}
        Best best=new Best();boolean[] used=new boolean[n];List<Integer> path=new ArrayList<>();
        for(int start=0;start<n;start++){used[start]=true;path.add(start);try{optimize(cost,outgoing,used,path,BigInteger.ZERO,best,guard);}finally{path.remove(path.size()-1);used[start]=false;}}
        if(best.value!=null)guard.result();return Optional.ofNullable(best.value);
    }
    private static void optimize(long[][] cost,BigInteger[] outgoing,boolean[] used,List<Integer> path,BigInteger current,Best best,BacktrackingGenerators.Guard guard){
        guard.enter(path.size());if(path.size()==cost.length){if(best.value==null||current.compareTo(best.value.cost())<0)best.value=new CostPath(current,path);return;}int last=path.get(path.size()-1);Long firstEdge=null;BigInteger sum=BigInteger.ZERO,maximum=BigInteger.ZERO;
        List<Integer> choices=new ArrayList<>();for(int v=0;v<cost.length;v++)if(!used[v]){sum=sum.add(outgoing[v]);maximum=maximum.max(outgoing[v]);if(cost[last][v]>=0){choices.add(v);if(firstEdge==null||cost[last][v]<firstEdge)firstEdge=cost[last][v];}}
        if(firstEdge==null)return;BigInteger bound=current.add(BigInteger.valueOf(firstEdge)).add(sum).subtract(maximum);if(best.value!=null&&bound.compareTo(best.value.cost())>=0)return;
        choices.sort(Comparator.comparingLong((Integer v)->cost[last][v]).thenComparingInt(Integer::intValue));
        for(int next:choices){used[next]=true;path.add(next);try{optimize(cost,outgoing,used,path,current.add(BigInteger.valueOf(cost[last][next])),best,guard);}finally{path.remove(path.size()-1);used[next]=false;}}
    }
    public static void main(String[] args){BacktrackingGenerators.Limits limits=BacktrackingGenerators.Limits.standard();boolean[][] triangle={{false,true,true},{true,false,true},{true,true,false}};System.out.println(coloring(triangle,2,limits).isPresent()+" "+coloring(triangle,3,limits).isPresent());System.out.println(hamiltonianPath(triangle,limits));System.out.println(minimumHamiltonianPath(new long[][]{{0,4,1},{2,0,3},{5,1,0}},limits));}
}
