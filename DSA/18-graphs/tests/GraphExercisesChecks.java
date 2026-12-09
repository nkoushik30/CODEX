import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

public final class GraphExercisesChecks {
    private static int checks;
    private GraphExercisesChecks() { }
    private static void check(boolean ok){checks++;if(!ok)throw new AssertionError("graph extension "+checks);}
    private static void checkPath(List<Integer> path,int source,int target,long distance,List<GraphPaths.Edge> edges){
        if(distance==GraphPaths.INF){check(path.isEmpty());return;}
        check(!path.isEmpty()&&path.get(0)==source&&path.get(path.size()-1)==target);
        check(path.stream().distinct().count()==path.size());
        long cost=0;
        for(int i=1;i<path.size();i++){
            long minimum=GraphPaths.INF;int from=path.get(i-1),to=path.get(i);
            for(var edge:edges)if(edge.from()==from&&edge.to()==to)minimum=Math.min(minimum,edge.weight());
            check(minimum!=GraphPaths.INF);cost+=minimum;
        }
        check(cost==distance);
    }
    private static long gridOracle(int[][] grid,int r,int c,boolean[][] visited){
        if(r==grid.length-1&&c==grid[0].length-1)return 0;
        visited[r][c]=true;long best=1000000;
        int[] dr={0,0,1,-1},dc={1,-1,0,0};
        for(int i=0;i<4;i++){
            int nr=r+dr[i],nc=c+dc[i];
            if(nr>=0&&nr<grid.length&&nc>=0&&nc<grid[0].length&&!visited[nr][nc])best=Math.min(best,(grid[r][c]==i+1?0:1)+gridOracle(grid,nr,nc,visited));
        }
        visited[r][c]=false;return best;
    }
    public static void main(String[] args){
        var negative=List.of(new GraphPaths.Edge(1,2,-1),new GraphPaths.Edge(2,1,-1));
        check(GraphExercises.anyNegativeCycle(3,negative));check(!GraphExercises.anyNegativeCycle(0,List.of()));
        check(!GraphExercises.bellmanPaths(3,negative,0).negativeCycle());
        boolean rejected=false;try{GraphExercises.bellmanPaths(3,negative,1).pathTo(1);}catch(IllegalStateException expected){rejected=true;}check(rejected);
        var zeros=List.of(new GraphPaths.Edge(0,1,0),new GraphPaths.Edge(1,0,0),new GraphPaths.Edge(1,2,0),new GraphPaths.Edge(2,1,0));
        checkPath(GraphExercises.allPairsPaths(3,zeros).path(0,2),0,2,0,zeros);
        Random random=new Random(981273L);
        for(int trial=0;trial<250;trial++){
            int n=1+random.nextInt(7);List<GraphPaths.Edge> edges=new ArrayList<>();
            boolean dag=trial%2==0;
            for(int u=0;u<n;u++)for(int v=0;v<n;v++)if((!dag||u<v)&&random.nextInt(3)==0)edges.add(new GraphPaths.Edge(u,v,dag?random.nextInt(17)-8:random.nextInt(4)));
            var all=GraphExercises.allPairsPaths(n,edges);check(!all.negativeCycle());
            var closure=GraphExercises.transitiveClosure(n,edges);
            for(int source=0;source<n;source++){
                var paths=GraphExercises.bellmanPaths(n,edges,source);
                check(Arrays.equals(paths.distance(),all.distance()[source]));
                for(int target=0;target<n;target++){
                    checkPath(paths.pathTo(target),source,target,all.distance()[source][target],edges);
                    checkPath(all.path(source,target),source,target,all.distance()[source][target],edges);
                    check(closure[source][target]==(all.distance()[source][target]!=GraphPaths.INF));
                }
            }
        }
        for(int trial=0;trial<200;trial++){
            int rows=1+random.nextInt(3),cols=1+random.nextInt(3);int[][] grid=new int[rows][cols];
            for(int[] row:grid)for(int c=0;c<cols;c++)row[c]=1+random.nextInt(4);
            check(GraphExercises.minArrowChanges(grid)==gridOracle(grid,0,0,new boolean[rows][cols]));
        }
        check(GraphExercises.countWithinBudget(4,zeros,0,0)==3);check(GraphExercises.countWithinBudget(4,zeros,0,-1)==0);
        for(int trial=0;trial<200;trial++){
            int n=random.nextInt(8);Long[][] matrix=new Long[n][n];List<MinimumSpanningForest.Edge> edges=new ArrayList<>();
            for(int i=0;i<n;i++)for(int j=i+1;j<n;j++)if(random.nextBoolean()){
                long weight=random.nextInt(21)-10;matrix[i][j]=weight;matrix[j][i]=weight;edges.add(new MinimumSpanningForest.Edge(i,j,weight));
            }
            var expected=MinimumSpanningForest.kruskal(n,edges);var dense=GraphExercises.densePrim(matrix);
            check(dense.totalWeight()==expected.totalWeight());check(dense.components()==expected.components());
            check(GraphExercises.verifiesForest(n,edges,dense.edges()));
            if(!dense.edges().isEmpty())check(!GraphExercises.verifiesForest(n,edges,dense.edges().subList(1,dense.edges().size())));
        }
        check(!GraphExercises.verifiesForest(1,List.of(new MinimumSpanningForest.Edge(0,0,-1)),List.of(new MinimumSpanningForest.Edge(0,0,-1))));
        System.out.println("Graph extension assertions: "+checks+"; path graphs 250, grids 200, dense forests 200");
    }
}
