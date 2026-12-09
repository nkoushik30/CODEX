import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

public final class TreeDynamicChecks {
    private static int checks;
    private TreeDynamicChecks() { }
    private static void check(boolean condition){checks++;if(!condition)throw new AssertionError("check "+checks);}
    private static void rejects(Runnable action){boolean failed=false;try{action.run();}catch(IllegalArgumentException e){failed=true;}check(failed);}
    public static void main(String[] args) {
        check(TreeDynamic.independentSet(null)==0);check(TreeDynamic.minimumVertexCover(null)==0);check(TreeDynamic.distanceSums(null).isEmpty());Random random=new Random(1307);
        for(int trial=0;trial<400;trial++) {
            TreeTraversals.Node root=new TreeTraversals.Node(random.nextInt(21)-10);List<TreeTraversals.Node> available=new ArrayList<>();available.add(root);
            for(int i=1,n=1+random.nextInt(14);i<n;i++) {
                TreeTraversals.Node parent=available.get(random.nextInt(available.size())),child=new TreeTraversals.Node(random.nextInt(21)-10);
                if(parent.left==null&&parent.right==null){if(random.nextBoolean())parent.left=child;else parent.right=child;}
                else if(parent.left==null)parent.left=child;else parent.right=child;
                if(parent.left!=null&&parent.right!=null)available.remove(parent);available.add(child);
            }
            List<TreeTraversals.Node> nodes=new ArrayList<>();Map<TreeTraversals.Node,Integer> ids=new IdentityHashMap<>();ArrayDeque<TreeTraversals.Node> queue=new ArrayDeque<>();queue.add(root);
            while(!queue.isEmpty()){TreeTraversals.Node node=queue.removeFirst();ids.put(node,nodes.size());nodes.add(node);if(node.left!=null)queue.add(node.left);if(node.right!=null)queue.add(node.right);}
            int n=nodes.size();List<int[]> edges=new ArrayList<>();int[][] distance=new int[n][n];for(int i=0;i<n;i++){Arrays.fill(distance[i],1000);distance[i][i]=0;}for(int i=0;i<n;i++){for(TreeTraversals.Node child:new TreeTraversals.Node[]{nodes.get(i).left,nodes.get(i).right})if(child!=null){int j=ids.get(child);edges.add(new int[]{i,j});distance[i][j]=1;distance[j][i]=1;}}
            long best=0;int minimum=n;
            for(int mask=0;mask<(1<<n);mask++) {
                boolean independent=true,cover=true;long sum=0;for(int i=0;i<n;i++)if((mask&(1<<i))!=0)sum+=nodes.get(i).value;
                for(int[] edge:edges){boolean a=(mask&(1<<edge[0]))!=0,b=(mask&(1<<edge[1]))!=0;if(a&&b)independent=false;if(!a&&!b)cover=false;}
                if(independent)best=Math.max(best,sum);if(cover)minimum=Math.min(minimum,Integer.bitCount(mask));
            }
            check(TreeDynamic.independentSet(root)==best);check(TreeDynamic.minimumVertexCover(root)==minimum);
            for(int k=0;k<n;k++)for(int i=0;i<n;i++)for(int j=0;j<n;j++)distance[i][j]=Math.min(distance[i][j],distance[i][k]+distance[k][j]);
            Map<TreeTraversals.Node,Long> sums=TreeDynamic.distanceSums(root);check(sums.size()==n);for(int i=0;i<n;i++){long expected=0;for(int value:distance[i])expected+=value;check(sums.get(nodes.get(i))==expected);}
        }
        TreeTraversals.Node root=new TreeTraversals.Node(1),tail=root;List<TreeTraversals.Node> chain=new ArrayList<>();chain.add(root);for(int i=1;i<20000;i++){tail.left=new TreeTraversals.Node(1);tail=tail.left;chain.add(tail);}check(TreeDynamic.independentSet(root)==10000);check(TreeDynamic.minimumVertexCover(root)==10000);Map<TreeTraversals.Node,Long> sums=TreeDynamic.distanceSums(root);for(int i=0;i<chain.size();i++){long left=i,right=chain.size()-1L-i;check(sums.get(chain.get(i))==left*(left+1)/2+right*(right+1)/2);}
        for(int n=1;n<=100;n++){int[][] edges=new int[n-1][2];for(int i=1;i<n;i++)edges[i-1]=new int[]{0,i};long[] answer=TreeDynamic.distanceSumsGraph(n,edges);check(answer[0]==n-1);for(int i=1;i<n;i++)check(answer[i]==2L*n-3);}
        for(int trial=0;trial<400;trial++) {
            int n=1+random.nextInt(14);int[] labels=new int[n];for(int i=0;i<n;i++)labels[i]=i;for(int i=n-1;i>0;i--){int j=random.nextInt(i+1),swap=labels[i];labels[i]=labels[j];labels[j]=swap;}
            int[][] edges=new int[n-1][2],distance=new int[n][n];for(int i=0;i<n;i++){Arrays.fill(distance[i],1000);distance[i][i]=0;}
            for(int i=1;i<n;i++){int a=labels[i],b=labels[random.nextInt(i)];edges[i-1]=new int[]{a,b};distance[a][b]=1;distance[b][a]=1;}
            for(int k=0;k<n;k++)for(int i=0;i<n;i++)for(int j=0;j<n;j++)distance[i][j]=Math.min(distance[i][j],distance[i][k]+distance[k][j]);long[] answer=TreeDynamic.distanceSumsGraph(n,edges);
            for(int i=0;i<n;i++){long expected=0;for(int value:distance[i])expected+=value;check(answer[i]==expected);}
        }
        check(TreeDynamic.distanceSumsGraph(0,new int[][]{}).length==0);
        rejects(()->TreeDynamic.distanceSumsGraph(-1,new int[][]{}));rejects(()->TreeDynamic.distanceSumsGraph(3,new int[][]{{0,1},{0,1}}));rejects(()->TreeDynamic.distanceSumsGraph(4,new int[][]{{0,1},{1,2},{2,0}}));rejects(()->TreeDynamic.distanceSumsGraph(2,new int[][]{{0,2}}));rejects(()->TreeDynamic.distanceSumsGraph(2,new int[][]{{0,0}}));rejects(()->TreeDynamic.distanceSumsGraph(2,new int[][]{{0}}));
        System.out.println("Tree DP subset / edge-cover / all-pairs reroot oracle checks passed: "+checks);
    }
}
