import java.util.*;
public final class Solution {
public int rob(TreeNode root){return Math.toIntExact(independentSet(root));}
private record Topology(List<TreeNode> nodes,int[] parent,int[] left,int[] right,int[] depth) { }
private static int countNodes(TreeNode root){if(root==null)return 0;ArrayDeque<TreeNode> work=new ArrayDeque<>();work.push(root);int count=0;while(!work.isEmpty()){TreeNode node=work.pop();count=Math.incrementExact(count);if(node.left!=null)work.push(node.left);if(node.right!=null)work.push(node.right);}return count;}
    private static Topology capture(TreeNode root) {
        int n=countNodes(root);List<TreeNode> nodes=new ArrayList<>(n);int[] parent=new int[n],left=new int[n],right=new int[n],depth=new int[n];java.util.Arrays.fill(left,-1);java.util.Arrays.fill(right,-1);if(root!=null)nodes.add(root);
        for(int i=0;i<nodes.size();i++) {
            TreeNode node=nodes.get(i);
            if(node.left!=null){left[i]=nodes.size();parent[nodes.size()]=i;depth[nodes.size()]=depth[i]+1;nodes.add(node.left);}
            if(node.right!=null){right[i]=nodes.size();parent[nodes.size()]=i;depth[nodes.size()]=depth[i]+1;nodes.add(node.right);}
        }
        return new Topology(List.copyOf(nodes),parent,left,right,depth);
    }
    public static long independentSet(TreeNode root) {
        Topology t=capture(root);int n=t.nodes().size();if(n==0)return 0;long[] take=new long[n],skip=new long[n];
        for(int i=n-1;i>=0;i--) {
            take[i]=t.nodes().get(i).val;
            for(int child:new int[]{t.left()[i],t.right()[i]})if(child>=0){take[i]=Math.addExact(take[i],skip[child]);skip[i]=Math.addExact(skip[i],Math.max(take[child],skip[child]));}
        }
        return Math.max(take[0],skip[0]);
    }
}
