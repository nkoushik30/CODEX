import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.OptionalInt;

/** Each vertex has exactly one successor, immutable captured topology; supports all nonnegative long jumps. */
public final class FunctionalGraph {
    private final int[] next,cycle,position,distance,entry;
    private final int[][] up;
    private final List<List<Integer>> cycles;
    public FunctionalGraph(int[] successor){next=successor.clone();int n=next.length;int[] indegree=new int[n];for(int to:next){if(to<0||to>=n)throw new IllegalArgumentException("successor0..n-1 required");indegree[to]++;}ArrayDeque<Integer> queue=new ArrayDeque<>();for(int v=0;v<n;v++)if(indegree[v]==0)queue.add(v);List<Integer> peeled=new ArrayList<>();while(!queue.isEmpty()){int v=queue.remove();peeled.add(v);if(--indegree[next[v]]==0)queue.add(next[v]);}cycle=new int[n];position=new int[n];distance=new int[n];entry=new int[n];Arrays.fill(cycle,-1);Arrays.fill(position,-1);List<List<Integer>> all=new ArrayList<>();for(int start=0;start<n;start++)if(indegree[start]>0&&cycle[start]<0){List<Integer> vertices=new ArrayList<>();int v=start;do{cycle[v]=all.size();position[v]=vertices.size();entry[v]=v;vertices.add(v);v=next[v];}while(v!=start);all.add(List.copyOf(vertices));}cycles=List.copyOf(all);for(int i=peeled.size()-1;i>=0;i--){int v=peeled.get(i),to=next[v];cycle[v]=cycle[to];entry[v]=entry[to];distance[v]=distance[to]+1;}int levels=Math.max(1,32-Integer.numberOfLeadingZeros(n));up=new int[levels][n];System.arraycopy(next,0,up[0],0,n);for(int p=1;p<levels;p++)for(int v=0;v<n;v++)up[p][v]=up[p-1][up[p-1][v]];}
    private void vertex(int v){if(v<0||v>=next.length)throw new IllegalArgumentException("invalid vertex");}
    public int distanceToCycle(int v){vertex(v);return distance[v];}
    public int cycleEntry(int v){vertex(v);return entry[v];}
    public List<List<Integer>> cycles(){return cycles;}
    public int kth(int v,long steps){vertex(v);if(steps<0)throw new IllegalArgumentException("nonnegative steps");if(steps>=distance[v]){List<Integer> ring=cycles.get(cycle[v]);long offset=(steps-distance[v])%ring.size();return ring.get((int)((position[entry[v]]+offset)%ring.size()));}int count=(int)steps;for(int p=0;count!=0;p++,count>>>=1)if((count&1)!=0)v=up[p][v];return v;}
    /** Minimum forward edges from from to to, or absent; never follows reverse edges. */
    public OptionalInt forwardDistance(int from,int to){vertex(from);vertex(to);if(cycle[from]!=cycle[to])return OptionalInt.empty();if(distance[to]>0){int delta=distance[from]-distance[to];return delta>=0&&kth(from,delta)==to?OptionalInt.of(delta):OptionalInt.empty();}List<Integer> ring=cycles.get(cycle[from]);long around=((long)position[to]-position[entry[from]]+ring.size())%ring.size();return OptionalInt.of(Math.toIntExact(distance[from]+around));}
    public static void main(String[] args){FunctionalGraph graph=new FunctionalGraph(new int[]{1,2,3,1,3,5});System.out.println(graph.cycles());System.out.println(graph.distanceToCycle(0)+" "+graph.cycleEntry(0));System.out.println(graph.kth(0,Long.MAX_VALUE));System.out.println(graph.forwardDistance(4,2));}
}
