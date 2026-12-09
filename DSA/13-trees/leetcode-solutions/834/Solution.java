import java.util.*;
public final class Solution {
public int[] sumOfDistancesInTree(int n,int[][] edges){long[] sums=distanceSumsGraph(n,edges);int[] result=new int[sums.length];for(int i=0;i<sums.length;i++)result[i]=Math.toIntExact(sums[i]);return result;}
    public static long[] distanceSumsGraph(int n,int[][] edges) {
        if(n<0||edges.length!=(n==0?0:n-1))throw new IllegalArgumentException("invalid size/edge count");
        List<List<Integer>> graph=new ArrayList<>(n);for(int i=0;i<n;i++)graph.add(new ArrayList<>());
        for(int[] edge:edges){if(edge.length!=2||edge[0]<0||edge[0]>=n||edge[1]<0||edge[1]>=n||edge[0]==edge[1])throw new IllegalArgumentException("invalid edge");graph.get(edge[0]).add(edge[1]);graph.get(edge[1]).add(edge[0]);}
        if(n==0)return new long[0];int[] parent=new int[n],depth=new int[n],order=new int[n];java.util.Arrays.fill(parent,-1);parent[0]=0;order[0]=0;int count=1;
        for(int at=0;at<count;at++) {int v=order[at];for(int next:graph.get(v)){if(next==parent[v])continue;if(parent[next]!=-1)throw new IllegalArgumentException("cycle or duplicate edge");parent[next]=v;depth[next]=Math.incrementExact(depth[v]);order[count++]=next;}}
        if(count!=n)throw new IllegalArgumentException("disconnected tree");int[] size=new int[n];java.util.Arrays.fill(size,1);long[] answer=new long[n];
        for(int value:depth)answer[0]=Math.addExact(answer[0],value);
        for(int at=n-1;at>0;at--){int v=order[at];size[parent[v]]=Math.addExact(size[parent[v]],size[v]);}
        for(int at=1;at<n;at++){int v=order[at];answer[v]=Math.addExact(answer[parent[v]],(long)n-2L*size[v]);}
        return answer;
    }
}
