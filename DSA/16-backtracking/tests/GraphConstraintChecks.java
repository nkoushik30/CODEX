import java.math.BigInteger;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Random;

public final class GraphConstraintChecks {
    private static int checks;
    private static final BacktrackingGenerators.Limits LIMITS=BacktrackingGenerators.Limits.standard();
    private GraphConstraintChecks() { }
    private static void check(boolean condition){checks++;if(!condition)throw new AssertionError("check "+checks);}
    private static void rejects(Runnable action){boolean failed=false;try{action.run();}catch(IllegalArgumentException e){failed=true;}check(failed);}
    private static void limit(Runnable action){boolean failed=false;try{action.run();}catch(IllegalStateException e){failed=true;}check(failed);}
    private static boolean next(int[] a){int i=a.length-2;while(i>=0&&a[i]>=a[i+1])i--;if(i<0)return false;int j=a.length-1;while(a[j]<=a[i])j--;int swap=a[i];a[i]=a[j];a[j]=swap;for(int l=i+1,r=a.length-1;l<r;l++,r--){swap=a[l];a[l]=a[r];a[r]=swap;}return true;}
    private static boolean bruteColor(boolean[][] graph,int colors){if(graph.length==0)return true;if(colors==0)return false;long count=1;for(int i=0;i<graph.length;i++)count*=colors;for(long code=0;code<count;code++){long value=code;int[] assigned=new int[graph.length];for(int i=0;i<assigned.length;i++){assigned[i]=(int)(value%colors);value/=colors;}boolean valid=true;for(int i=0;i<graph.length;i++)for(int j=i+1;j<graph.length;j++)if(graph[i][j]&&assigned[i]==assigned[j])valid=false;if(valid)return true;}return false;}
    public static void main(String[] args){
        for(int n=0;n<=5;n++){int edges=n*(n-1)/2;for(int mask=0;mask<(1<<edges);mask++){boolean[][] graph=new boolean[n][n];int at=0;for(int i=0;i<n;i++)for(int j=i+1;j<n;j++){graph[i][j]=graph[j][i]=(mask&(1<<at))!=0;at++;}for(int colors=0;colors<=n+1;colors++){Optional<int[]> actual=GraphConstraints.coloring(graph,colors,LIMITS);check(actual.isPresent()==bruteColor(graph,colors));if(actual.isPresent()){int[] result=actual.get();check(result.length==n);for(int i=0;i<n;i++){check(result[i]>=0&&result[i]<colors);for(int j=i+1;j<n;j++)if(graph[i][j])check(result[i]!=result[j]);}}}}}
        Random random=new Random(1603);for(int trial=0;trial<250;trial++){int n=random.nextInt(8);boolean[][] graph=new boolean[n][n];long[][] cost=new long[n][n];for(int i=0;i<n;i++)for(int j=0;j<n;j++){graph[i][j]=i!=j&&random.nextInt(4)!=0;cost[i][j]=i==j?0:graph[i][j]?random.nextInt(10):-1;}boolean[][] graphBefore=Arrays.stream(graph).map(boolean[]::clone).toArray(boolean[][]::new);long[][] costBefore=Arrays.stream(cost).map(long[]::clone).toArray(long[][]::new);int[] order=new int[n];for(int i=0;i<n;i++)order[i]=i;boolean exists=false;BigInteger best=null;
            do{boolean valid=true;BigInteger total=BigInteger.ZERO;for(int i=1;i<n;i++){if(!graph[order[i-1]][order[i]])valid=false;else total=total.add(BigInteger.valueOf(cost[order[i-1]][order[i]]));}if(valid){exists=true;if(best==null||total.compareTo(best)<0)best=total;}}while(next(order));
            Optional<List<Integer>> path=GraphConstraints.hamiltonianPath(graph,LIMITS);check(path.isPresent()==exists);if(path.isPresent()){List<Integer> result=path.get();check(result.size()==n&&new HashSet<>(result).size()==n);for(int i=1;i<n;i++)check(graph[result.get(i-1)][result.get(i)]);}
            Optional<GraphConstraints.CostPath> optimum=GraphConstraints.minimumHamiltonianPath(cost,LIMITS);check(optimum.isPresent()==exists);if(optimum.isPresent()){GraphConstraints.CostPath result=optimum.get();check(result.cost().equals(best));check(result.path().size()==n&&new HashSet<>(result.path()).size()==n);BigInteger sum=BigInteger.ZERO;for(int i=1;i<n;i++){long edge=cost[result.path().get(i-1)][result.path().get(i)];check(edge>=0);sum=sum.add(BigInteger.valueOf(edge));}check(sum.equals(result.cost()));}check(Arrays.deepEquals(graph,graphBefore));check(Arrays.deepEquals(cost,costBefore));
        }
        long[][] extremes={{0,Long.MAX_VALUE,Long.MAX_VALUE},{Long.MAX_VALUE,0,Long.MAX_VALUE},{Long.MAX_VALUE,Long.MAX_VALUE,0}};check(GraphConstraints.minimumHamiltonianPath(extremes,LIMITS).orElseThrow().cost().equals(BigInteger.valueOf(Long.MAX_VALUE).multiply(BigInteger.TWO)));
        boolean[][] complete={{false,true,true,true},{true,false,true,true},{true,true,false,true},{true,true,true,false}};long[][] unfinished={{0,1,2,100},{100,0,1,1},{100,1,0,100},{100,100,100,0}};check(GraphConstraints.minimumHamiltonianPath(unfinished,LIMITS).orElseThrow().cost().equals(BigInteger.valueOf(4)));limit(()->GraphConstraints.minimumHamiltonianPath(unfinished,new BacktrackingGenerators.Limits(4,10,128)));limit(()->GraphConstraints.hamiltonianPath(complete,new BacktrackingGenerators.Limits(1,1,128)));limit(()->GraphConstraints.coloring(complete,4,new BacktrackingGenerators.Limits(100,0,128)));
        rejects(()->GraphConstraints.coloring(new boolean[][]{{true}},1,LIMITS));rejects(()->GraphConstraints.coloring(new boolean[][]{{false,true},{false,false}},2,LIMITS));rejects(()->GraphConstraints.coloring(new boolean[][]{},-1,LIMITS));rejects(()->GraphConstraints.hamiltonianPath(new boolean[][]{{false},{true,false}},LIMITS));rejects(()->GraphConstraints.minimumHamiltonianPath(new long[][]{{-2}},LIMITS));
        System.out.println("Graph coloring assignment / Hamiltonian permutation / BigInteger bound checks passed: "+checks);
    }
}
