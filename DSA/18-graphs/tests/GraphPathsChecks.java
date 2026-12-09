import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

public final class GraphPathsChecks {
    private static int checks;
    private GraphPathsChecks() { }
    private static void check(boolean condition){checks++;if(!condition)throw new AssertionError("check "+checks);}
    private static void expectIllegal(Runnable action){checks++;try{action.run();}catch(IllegalArgumentException good){return;}throw new AssertionError("expected invalid-input rejection");}
    public static void main(String[] args){
        var edges=List.of(new GraphPaths.Edge(0,1,4),new GraphPaths.Edge(0,2,5),new GraphPaths.Edge(1,2,-2));
        check(Arrays.equals(GraphPaths.bellmanFord(4,edges,0).distance(),new long[]{0,4,2,GraphPaths.INF}));
        check(!GraphPaths.bellmanFord(4,edges,0).reachableNegativeCycle());
        var negative=List.of(new GraphPaths.Edge(1,2,-1),new GraphPaths.Edge(2,1,-1));
        check(!GraphPaths.bellmanFord(3,negative,0).reachableNegativeCycle());
        check(GraphPaths.bellmanFord(3,negative,1).reachableNegativeCycle());
        check(GraphPaths.floydWarshall(3,negative).negativeCycle());
        check(GraphPaths.floydWarshall(1,List.of(new GraphPaths.Edge(0,0,-1))).negativeCycle());
        expectIllegal(()->GraphPaths.zeroOneBfs(2,List.of(new GraphPaths.Edge(0,1,2)),0));
        expectIllegal(()->GraphPaths.bellmanFord(2,List.of(new GraphPaths.Edge(0,2,1)),0));
        expectIllegal(()->GraphPaths.bellmanFord(0,List.of(),0));
        Random random=new Random(20261209L);
        for(int trial=0;trial<500;trial++){
            int n=1+random.nextInt(8);List<GraphPaths.Edge> graph=new ArrayList<>();
            boolean binary=trial%2==0;
            for(int u=0;u<n;u++)for(int v=0;v<n;v++)if(random.nextInt(4)==0)
                graph.add(new GraphPaths.Edge(u,v,random.nextInt(binary?2:10)));
            var all=GraphPaths.floydWarshall(n,graph);check(!all.negativeCycle());
            for(int source=0;source<n;source++){
                var bf=GraphPaths.bellmanFord(n,graph,source);check(!bf.reachableNegativeCycle());
                check(Arrays.equals(bf.distance(),all.distance()[source]));
                if(binary)check(Arrays.equals(GraphPaths.zeroOneBfs(n,graph,source),all.distance()[source]));
            }
        }
        // DAGs permit negative edges without cycles; compare two independent recurrence orders.
        for(int trial=0;trial<200;trial++){
            int n=2+random.nextInt(7);List<GraphPaths.Edge> graph=new ArrayList<>();
            for(int u=0;u<n;u++)for(int v=u+1;v<n;v++)if(random.nextBoolean())graph.add(new GraphPaths.Edge(u,v,random.nextInt(19)-9));
            var all=GraphPaths.floydWarshall(n,graph);check(!all.negativeCycle());
            for(int s=0;s<n;s++)check(Arrays.equals(GraphPaths.bellmanFord(n,graph,s).distance(),all.distance()[s]));
        }
        System.out.println("Shortest path assertions: "+checks+"; random graphs: 700");
    }
}
