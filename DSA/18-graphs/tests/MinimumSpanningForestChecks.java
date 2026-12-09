import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public final class MinimumSpanningForestChecks {
    private static int checks;
    private MinimumSpanningForestChecks() { }
    private static void check(boolean ok){checks++;if(!ok)throw new AssertionError("MST check "+checks);}
    // Independent small adjacency reachability, avoiding DSU in the reference oracle.
    private static boolean connected(boolean[][] adjacency,int a,int b){
        boolean[] seen=new boolean[adjacency.length];int[] queue=new int[adjacency.length];int read=0,write=0;queue[write++]=a;seen[a]=true;
        while(read<write){int u=queue[read++];if(u==b)return true;for(int v=0;v<adjacency.length;v++)if(adjacency[u][v]&&!seen[v]){seen[v]=true;queue[write++]=v;}}
        return false;
    }
    private static long oracle(int n,List<MinimumSpanningForest.Edge> edges){
        boolean[][] original=new boolean[n][n];for(var e:edges){original[e.a()][e.b()]=true;original[e.b()][e.a()]=true;}
        long best=Long.MAX_VALUE;
        for(int mask=0;mask<(1<<edges.size());mask++){
            boolean[][] adjacency=new boolean[n][n];long weight=0;boolean cycle=false;
            for(int e=0;e<edges.size();e++)if((mask&(1<<e))!=0){var edge=edges.get(e);if(connected(adjacency,edge.a(),edge.b())){cycle=true;break;}adjacency[edge.a()][edge.b()]=true;adjacency[edge.b()][edge.a()]=true;weight+=edge.weight();}
            if(cycle)continue;boolean same=true;
            for(int a=0;a<n;a++)for(int b=0;b<n;b++)if(connected(original,a,b)!=connected(adjacency,a,b))same=false;
            if(same)best=Math.min(best,weight);
        }
        return best;
    }
    public static void main(String[] args){
        check(MinimumSpanningForest.kruskal(0,List.of()).totalWeight()==0);
        check(MinimumSpanningForest.prim(3,List.of()).components()==3);
        var parallel=List.of(new MinimumSpanningForest.Edge(0,1,9),new MinimumSpanningForest.Edge(0,1,-2),new MinimumSpanningForest.Edge(0,0,-100));
        check(MinimumSpanningForest.kruskal(2,parallel).totalWeight()==-2);check(MinimumSpanningForest.prim(2,parallel).totalWeight()==-2);
        Random random=new Random(86420L);
        for(int trial=0;trial<250;trial++){
            int n=1+random.nextInt(6),m=random.nextInt(10);List<MinimumSpanningForest.Edge> edges=new ArrayList<>();
            for(int i=0;i<m;i++)edges.add(new MinimumSpanningForest.Edge(random.nextInt(n),random.nextInt(n),random.nextInt(21)-10));
            long minimum=oracle(n,edges);var kruskal=MinimumSpanningForest.kruskal(n,edges);var prim=MinimumSpanningForest.prim(n,edges);
            check(kruskal.totalWeight()==minimum);check(prim.totalWeight()==minimum);
            check(kruskal.components()==prim.components());check(kruskal.edges().size()==n-kruskal.components());
            check(prim.edges().size()==n-prim.components());
        }
        System.out.println("Minimum spanning forest assertions: "+checks+"; exhaustive-subset graphs: 250");
    }
}
