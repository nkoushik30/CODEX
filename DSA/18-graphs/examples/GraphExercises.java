import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.List;

/** Separate worked extensions for path and connectivity lessons. */
public final class GraphExercises {
    private GraphExercises() { }
    public record Paths(int source,long[] distance,int[] parent,boolean negativeCycle) {
        public List<Integer> pathTo(int target){
            if(target<0||target>=distance.length)throw new IllegalArgumentException();
            if(negativeCycle)throw new IllegalStateException("provisional distances: negative cycle");
            if(distance[target]==GraphPaths.INF)return List.of();
            List<Integer> reverse=new ArrayList<>();int current=target;
            for(int steps=0;steps<=distance.length;steps++){
                reverse.add(current);
                if(current==source){java.util.Collections.reverse(reverse);return List.copyOf(reverse);}
                current=parent[current];if(current<0)throw new IllegalStateException("broken predecessor");
            }
            throw new IllegalStateException("predecessor cycle");
        }
    }
    /** Build predecessors by BFS on tight edges, avoiding zero-weight predecessor cycles. */
    public static Paths bellmanPaths(int vertices,List<GraphPaths.Edge> edges,int source){
        GraphPaths.BellmanResult result=GraphPaths.bellmanFord(vertices,edges,source);
        int[] parent=new int[vertices];Arrays.fill(parent,-1);
        if(result.reachableNegativeCycle())return new Paths(source,result.distance(),parent,true);
        List<List<GraphPaths.Edge>> adjacency=new ArrayList<>();for(int i=0;i<vertices;i++)adjacency.add(new ArrayList<>());
        for(var edge:edges)adjacency.get(edge.from()).add(edge);
        Deque<Integer> queue=new ArrayDeque<>();queue.add(source);parent[source]=source;
        while(!queue.isEmpty()){
            int u=queue.remove();
            for(var edge:adjacency.get(u))if(parent[edge.to()]<0&&result.distance()[u]+edge.weight()==result.distance()[edge.to()]){
                parent[edge.to()]=u;queue.add(edge.to());
            }
        }
        return new Paths(source,result.distance(),parent,false);
    }
    public static boolean anyNegativeCycle(int vertices,List<GraphPaths.Edge> edges){
        if(vertices<0)throw new IllegalArgumentException();
        List<GraphPaths.Edge> augmented=new ArrayList<>(edges);
        for(int v=0;v<vertices;v++)augmented.add(new GraphPaths.Edge(vertices,v,0));
        return GraphPaths.bellmanFord(vertices+1,augmented,vertices).reachableNegativeCycle();
    }
    public record AllPairs(long[][] distance,int[][] next,boolean negativeCycle){
        public List<Integer> path(int from,int to){
            if(from<0||to<0||from>=distance.length||to>=distance.length)throw new IllegalArgumentException();
            if(negativeCycle)throw new IllegalStateException("negative cycle");
            if(next[from][to]<0)return List.of();
            List<Integer> path=new ArrayList<>();path.add(from);
            for(int steps=0;from!=to&&steps<distance.length;steps++){from=next[from][to];path.add(from);}
            if(from!=to)throw new IllegalStateException("next-hop cycle");
            return List.copyOf(path);
        }
    }
    /** Derive acyclic next-hop paths per destination by reverse BFS over tight edges. */
    public static AllPairs allPairsPaths(int vertices,List<GraphPaths.Edge> edges){
        var result=GraphPaths.floydWarshall(vertices,edges);
        int[][] next=new int[vertices][vertices];for(int[] row:next)Arrays.fill(row,-1);
        if(result.negativeCycle())return new AllPairs(result.distance(),next,true);
        List<List<GraphPaths.Edge>> incoming=new ArrayList<>();for(int i=0;i<vertices;i++)incoming.add(new ArrayList<>());
        for(var edge:edges)incoming.get(edge.to()).add(edge);
        for(int target=0;target<vertices;target++){
            Deque<Integer> queue=new ArrayDeque<>();queue.add(target);next[target][target]=target;
            while(!queue.isEmpty()){
                int u=queue.remove();
                for(var edge:incoming.get(u))if(next[edge.from()][target]<0
                    &&result.distance()[edge.from()][target]!=GraphPaths.INF
                    &&result.distance()[edge.from()][target]==edge.weight()+result.distance()[u][target]){
                    next[edge.from()][target]=u;queue.add(edge.from());
                }
            }
        }
        return new AllPairs(result.distance(),next,false);
    }
    /** Zero-length reachability is true on the diagonal, even for isolated vertices. */
    public static boolean[][] transitiveClosure(int vertices,List<GraphPaths.Edge> edges){
        if(vertices<0)throw new IllegalArgumentException();boolean[][] reach=new boolean[vertices][vertices];
        for(int i=0;i<vertices;i++)reach[i][i]=true;
        for(var edge:edges){if(edge.from()<0||edge.to()<0||edge.from()>=vertices||edge.to()>=vertices)throw new IllegalArgumentException();reach[edge.from()][edge.to()]=true;}
        for(int k=0;k<vertices;k++)for(int i=0;i<vertices;i++)for(int j=0;j<vertices;j++)reach[i][j]|=reach[i][k]&&reach[k][j];
        return reach;
    }
    /** 1=right, 2=left, 3=down, 4=up. Pay one each time a move disagrees with its source arrow. */
    public static long minArrowChanges(int[][] grid){
        if(grid.length==0||grid[0]==null||grid[0].length==0)throw new IllegalArgumentException();
        int rows=grid.length,cols=grid[0].length;int count=Math.multiplyExact(rows,cols);
        for(int[] row:grid){if(row==null||row.length!=cols)throw new IllegalArgumentException();for(int arrow:row)if(arrow<1||arrow>4)throw new IllegalArgumentException();}
        int[] dr={0,0,1,-1},dc={1,-1,0,0};List<GraphPaths.Edge> edges=new ArrayList<>();
        for(int r=0;r<rows;r++)for(int c=0;c<cols;c++)for(int direction=0;direction<4;direction++){
            int nr=r+dr[direction],nc=c+dc[direction];
            if(nr>=0&&nr<rows&&nc>=0&&nc<cols)edges.add(new GraphPaths.Edge(r*cols+c,nr*cols+nc,grid[r][c]==direction+1?0:1));
        }
        return GraphPaths.zeroOneBfs(count,edges,0)[count-1];
    }
    public static int countWithinBudget(int vertices,List<GraphPaths.Edge> edges,int source,long budget){
        long[] distances=GraphPaths.zeroOneBfs(vertices,edges,source);int count=0;
        for(long distance:distances)if(distance!=GraphPaths.INF&&distance<=budget)count++;
        return count;
    }
    /** Verify that an acyclic input-edge subset spans every original connected component. */
    public static boolean verifiesForest(int vertices,List<MinimumSpanningForest.Edge> input,List<MinimumSpanningForest.Edge> forest){
        if(vertices<0)throw new IllegalArgumentException();
        List<MinimumSpanningForest.Edge> available=new ArrayList<>(input);
        List<List<Integer>> adjacency=new ArrayList<>();for(int i=0;i<vertices;i++)adjacency.add(new ArrayList<>());
        for(var edge:input)if(edge.a()<0||edge.b()<0||edge.a()>=vertices||edge.b()>=vertices)throw new IllegalArgumentException();
        for(var edge:forest){
            int index=-1;
            for(int i=0;i<available.size();i++){
                var e=available.get(i);
                if(e.weight()==edge.weight()&&((e.a()==edge.a()&&e.b()==edge.b())||(e.a()==edge.b()&&e.b()==edge.a()))){index=i;break;}
            }
            if(index<0)return false;available.remove(index);
            adjacency.get(edge.a()).add(edge.b());adjacency.get(edge.b()).add(edge.a());
        }
        int[] component=new int[vertices];Arrays.fill(component,-1);int count=0;
        for(int start=0;start<vertices;start++)if(component[start]<0){
            Deque<Integer> queue=new ArrayDeque<>();queue.add(start);component[start]=count;
            while(!queue.isEmpty()){int u=queue.remove();for(int v:adjacency.get(u))if(component[v]<0){component[v]=count;queue.add(v);}}
            count++;
        }
        if(forest.size()!=vertices-count)return false; // Each connected subgraph must be a tree.
        for(var edge:input)if(component[edge.a()]!=component[edge.b()])return false;
        return true;
    }
    /** Null matrix entry means absent edge; zero and negative values are genuine weights. */
    public static MinimumSpanningForest.Result densePrim(Long[][] matrix){
        int n=matrix.length;
        for(int i=0;i<n;i++){
            if(matrix[i]==null||matrix[i].length!=n)throw new IllegalArgumentException();
        }
        for(int i=0;i<n;i++)for(int j=0;j<n;j++)if(!java.util.Objects.equals(matrix[i][j],matrix[j][i]))throw new IllegalArgumentException("asymmetric matrix");
        Long[] best=new Long[n];int[] parent=new int[n];Arrays.fill(parent,-1);boolean[] visited=new boolean[n];
        List<MinimumSpanningForest.Edge> chosen=new ArrayList<>();long total=0;int components=0;
        for(int step=0;step<n;step++){
            int next=-1;
            for(int v=0;v<n;v++)if(!visited[v]&&best[v]!=null&&(next<0||best[v]<best[next]))next=v;
            if(next<0){for(int v=0;v<n;v++)if(!visited[v]){next=v;break;}components++;best[next]=0L;}
            visited[next]=true;
            if(parent[next]>=0){chosen.add(new MinimumSpanningForest.Edge(parent[next],next,best[next]));total=Math.addExact(total,best[next]);}
            for(int v=0;v<n;v++)if(!visited[v]&&matrix[next][v]!=null&&(best[v]==null||matrix[next][v]<best[v])){best[v]=matrix[next][v];parent[v]=next;}
        }
        return new MinimumSpanningForest.Result(total,List.copyOf(chosen),components);
    }
    public static void main(String[] args){
        var edges=List.of(new GraphPaths.Edge(0,1,4),new GraphPaths.Edge(0,2,5),new GraphPaths.Edge(1,2,-2));
        System.out.println(bellmanPaths(4,edges,0).pathTo(2));
        System.out.println(allPairsPaths(4,edges).path(0,2));
        System.out.println(minArrowChanges(new int[][]{{1,1,3},{3,2,2},{1,1,4}}));
    }
}
