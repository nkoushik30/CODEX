import java.util.*;

/** Iterative decomposition of a validated undirected tree, vertices 0..n-1.
 * RangeStructures.java is a compile dependency for heavy-light sums.
 * Long path sums/intermediates must fit; generated code unexecuted.
 */
public final class TreeDecompositions {
    private TreeDecompositions() { }
    private static List<List<Integer>> graph(int n,int[][] edges) {
        if(n<1||n>200_000||edges.length!=n-1)throw new IllegalArgumentException("nonempty tree, n<=200000");
        List<List<Integer>> g=new ArrayList<>();for(int i=0;i<n;i++)g.add(new ArrayList<>());
        for(int[] e:edges){if(e.length!=2||e[0]<0||e[0]>=n||e[1]<0||e[1]>=n||e[0]==e[1])throw new IllegalArgumentException("edge");g.get(e[0]).add(e[1]);g.get(e[1]).add(e[0]);}
        boolean[] seen=new boolean[n];int[] queue=new int[n];int size=1;queue[0]=0;seen[0]=true;
        for(int at=0;at<size;at++)for(int w:g.get(queue[at]))if(!seen[w]){seen[w]=true;queue[size++]=w;}
        if(size!=n)throw new IllegalArgumentException("disconnected; n-1 edges then cannot be a tree");return g;
    }
    private static void vertex(int n,int v){if(v<0||v>=n)throw new IndexOutOfBoundsException("vertex");}
    public static final class HeavyLight {
        private final int n;private final int[] parent,depth,size,heavy,head,pos;
        private final long[] values;private final RangeStructures.Fenwick bit;
        public HeavyLight(long[] initial,int[][] edges) {
            n=initial.length;List<List<Integer>> g=graph(n,edges);values=initial.clone();parent=new int[n];depth=new int[n];size=new int[n];heavy=new int[n];head=new int[n];pos=new int[n];Arrays.fill(heavy,-1);Arrays.fill(parent,-2);parent[0]=-1;
            int[] order=new int[n];int count=1;order[0]=0;
            for(int at=0;at<count;at++){int v=order[at];for(int w:g.get(v))if(w!=parent[v]){parent[w]=v;depth[w]=depth[v]+1;order[count++]=w;}}
            for(int at=n-1;at>=0;at--){int v=order[at];size[v]=1;int largest=0;for(int w:g.get(v))if(parent[w]==v){size[v]+=size[w];if(size[w]>largest){largest=size[w];heavy[v]=w;}}}
            int[] stack=new int[n];int top=0,next=0;stack[top++]=0;
            while(top>0){int start=stack[--top];for(int v=start;v!=-1;v=heavy[v]){head[v]=start;pos[v]=next++;for(int w:g.get(v))if(parent[w]==v&&w!=heavy[v])stack[top++]=w;}}
            long[] flat=new long[n];for(int v=0;v<n;v++)flat[pos[v]]=values[v];bit=new RangeStructures.Fenwick(flat);
        }
        public void set(int v,long value){vertex(n,v);bit.add(pos[v],value-values[v]);values[v]=value;}
        public long subtreeSum(int v){vertex(n,v);return bit.sum(pos[v],pos[v]+size[v]);}
        public long pathSum(int u,int v){vertex(n,u);vertex(n,v);long sum=0;while(head[u]!=head[v]){if(depth[head[u]]<depth[head[v]]){int t=u;u=v;v=t;}sum+=bit.sum(pos[head[u]],pos[u]+1);u=parent[head[u]];}if(depth[u]>depth[v]){int t=u;u=v;v=t;}return sum+bit.sum(pos[u],pos[v]+1);}
        public int position(int v){vertex(n,v);return pos[v];}
    }
    private record Ancestor(int centroid,int distance) { }
    private record Task(int start,int parentCentroid) { }
    /** Incremental activation / nearest active vertex by unweighted edge distance.
     * Activation is idempotent. No deactivation; memberships precompute centroid distances.
     */
    public static final class CentroidNearest {
        private final int n;private final int[] centroidParent,best;
        private final List<List<Ancestor>> memberships=new ArrayList<>();
        public CentroidNearest(int n,int[][] edges) {
            this.n=n;List<List<Integer>> g=graph(n,edges);centroidParent=new int[n];best=new int[n];Arrays.fill(best,Integer.MAX_VALUE);Arrays.fill(centroidParent,-1);for(int i=0;i<n;i++)memberships.add(new ArrayList<>());
            boolean[] blocked=new boolean[n];int[] order=new int[n],parent=new int[n],sub=new int[n],dist=new int[n];ArrayDeque<Task> tasks=new ArrayDeque<>();tasks.add(new Task(0,-1));
            while(!tasks.isEmpty()){
                Task task=tasks.removeLast();int count=1;order[0]=task.start;parent[task.start]=-1;
                for(int at=0;at<count;at++){int v=order[at];for(int w:g.get(v))if(!blocked[w]&&w!=parent[v]){parent[w]=v;order[count++]=w;}}
                for(int at=count-1;at>=0;at--){int v=order[at];sub[v]=1;for(int w:g.get(v))if(!blocked[w]&&parent[w]==v)sub[v]+=sub[w];}
                int center=-1;
                for(int at=0;at<count;at++){int v=order[at],largest=count-sub[v];for(int w:g.get(v))if(!blocked[w]&&parent[w]==v)largest=Math.max(largest,sub[w]);if(largest<=count/2){center=v;break;}}
                if(center<0)throw new IllegalStateException("centroid invariant");
                centroidParent[center]=task.parentCentroid;
                int length=1;order[0]=center;parent[center]=-1;dist[center]=0;
                for(int at=0;at<length;at++){int v=order[at];memberships.get(v).add(new Ancestor(center,dist[v]));for(int w:g.get(v))if(!blocked[w]&&w!=parent[v]){parent[w]=v;dist[w]=dist[v]+1;order[length++]=w;}}
                blocked[center]=true;for(int w:g.get(center))if(!blocked[w])tasks.add(new Task(w,center));
            }
        }
        public int centroidParent(int v){vertex(n,v);return centroidParent[v];}
        public void activate(int v){vertex(n,v);for(Ancestor a:memberships.get(v))best[a.centroid]=Math.min(best[a.centroid],a.distance);}
        public OptionalInt nearestDistance(int v){vertex(n,v);int answer=Integer.MAX_VALUE;for(Ancestor a:memberships.get(v))if(best[a.centroid]!=Integer.MAX_VALUE)answer=Math.min(answer,a.distance+best[a.centroid]);return answer==Integer.MAX_VALUE?OptionalInt.empty():OptionalInt.of(answer);}
    }
    public static void main(String[] args){int[][] edges={{0,1},{0,2},{1,3},{1,4}};HeavyLight hld=new HeavyLight(new long[]{1,2,3,4,5},edges);System.out.println(hld.pathSum(3,2)+" "+hld.subtreeSum(1));hld.set(1,10);System.out.println(hld.pathSum(3,2));CentroidNearest index=new CentroidNearest(5,edges);System.out.println(index.nearestDistance(2));index.activate(3);System.out.println(index.nearestDistance(2));}
}
