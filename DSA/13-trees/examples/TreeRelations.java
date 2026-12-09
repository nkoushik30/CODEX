import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.OptionalLong;

public final class TreeRelations {
    private TreeRelations() { }
    private record Pair(TreeTraversals.Node first,TreeTraversals.Node second) { }
    private static boolean compare(TreeTraversals.Node a,TreeTraversals.Node b,boolean mirrored) {
        ArrayDeque<Pair> work=new ArrayDeque<>();work.push(new Pair(a,b));
        while(!work.isEmpty()) {
            Pair pair=work.pop();a=pair.first();b=pair.second();
            if(a==null||b==null){if(a!=b)return false;continue;}if(a.value!=b.value)return false;
            work.push(new Pair(a.left,mirrored?b.right:b.left));work.push(new Pair(a.right,mirrored?b.left:b.right));
        }
        return true;
    }
    public static boolean identical(TreeTraversals.Node a,TreeTraversals.Node b){TreeMetrics.analyze(a);TreeMetrics.analyze(b);return compare(a,b,false);}
    public static boolean symmetric(TreeTraversals.Node root){TreeMetrics.analyze(root);return root==null||compare(root.left,root.right,true);}
    /** Empty candidate is a subtree of every proper tree. Brute candidate matching O(n*m). */
    public static boolean containsSubtree(TreeTraversals.Node root,TreeTraversals.Node candidate) {
        TreeMetrics.analyze(root);TreeMetrics.analyze(candidate);if(candidate==null)return true;if(root==null)return false;
        ArrayDeque<TreeTraversals.Node> work=new ArrayDeque<>();work.push(root);
        while(!work.isEmpty()){TreeTraversals.Node node=work.pop();if(compare(node,candidate,false))return true;if(node.right!=null)work.push(node.right);if(node.left!=null)work.push(node.left);}return false;
    }
    private record PathFrame(TreeTraversals.Node node,long sum,boolean exit) { }
    public static List<List<Integer>> rootToLeafPaths(TreeTraversals.Node root){return paths(root,OptionalLong.empty());}
    public static List<List<Integer>> rootToLeafSum(TreeTraversals.Node root,long target){return paths(root,OptionalLong.of(target));}
    private static List<List<Integer>> paths(TreeTraversals.Node root,OptionalLong target) {
        TreeMetrics.analyze(root);if(root==null)return List.of();List<List<Integer>> output=new ArrayList<>();List<Integer> path=new ArrayList<>();ArrayDeque<PathFrame> work=new ArrayDeque<>();work.push(new PathFrame(root,0,false));
        while(!work.isEmpty()) {
            PathFrame frame=work.pop();if(frame.exit()){path.remove(path.size()-1);continue;}
            TreeTraversals.Node node=frame.node();long sum=Math.addExact(frame.sum(),node.value);path.add(node.value);work.push(new PathFrame(node,sum,true));
            if(node.left==null&&node.right==null){if(target.isEmpty()||sum==target.getAsLong())output.add(List.copyOf(path));}
            else{if(node.right!=null)work.push(new PathFrame(node.right,sum,false));if(node.left!=null)work.push(new PathFrame(node.left,sum,false));}
        }
        return List.copyOf(output);
    }
    /** Count nonempty ancestor-to-descendant paths, any start/end; no monotone-value assumption. */
    public static long countDownwardSum(TreeTraversals.Node root,long target) {
        TreeMetrics.analyze(root);if(root==null)return 0;Map<Long,Long> counts=new HashMap<>();counts.put(0L,1L);long answer=0;ArrayDeque<PathFrame> work=new ArrayDeque<>();work.push(new PathFrame(root,0,false));
        while(!work.isEmpty()) {
            PathFrame frame=work.pop();
            if(frame.exit()){long remaining=counts.get(frame.sum())-1;if(remaining==0)counts.remove(frame.sum());else counts.put(frame.sum(),remaining);continue;}
            TreeTraversals.Node node=frame.node();long sum=Math.addExact(frame.sum(),node.value);
            // An unrepresentable difference cannot equal a representable stored prefix.
            long matches=0;try{matches=counts.getOrDefault(Math.subtractExact(sum,target),0L);}catch(ArithmeticException overflow){/* no matching prefix */}
            answer=Math.addExact(answer,matches);counts.put(sum,Math.incrementExact(counts.getOrDefault(sum,0L)));work.push(new PathFrame(node,sum,true));
            if(node.right!=null)work.push(new PathFrame(node.right,sum,false));if(node.left!=null)work.push(new PathFrame(node.left,sum,false));
        }
        return answer;
    }
    /** Destructive; validates before editing. */
    public static TreeTraversals.Node invert(TreeTraversals.Node root) {
        TreeMetrics.analyze(root);ArrayDeque<TreeTraversals.Node> work=new ArrayDeque<>();if(root!=null)work.push(root);
        while(!work.isEmpty()){TreeTraversals.Node node=work.pop(),saved=node.left;node.left=node.right;node.right=saved;if(node.left!=null)work.push(node.left);if(node.right!=null)work.push(node.right);}return root;
    }
    /** Destructive preorder chain, all left links null, last right null; original nodes reused. */
    public static void flatten(TreeTraversals.Node root) {
        TreeMetrics.analyze(root);if(root==null)return;ArrayDeque<TreeTraversals.Node> work=new ArrayDeque<>();work.push(root);TreeTraversals.Node previous=null;
        while(!work.isEmpty()){TreeTraversals.Node node=work.pop();if(node.right!=null)work.push(node.right);if(node.left!=null)work.push(node.left);if(previous!=null){previous.left=null;previous.right=node;}previous=node;}
        previous.left=null;previous.right=null;
    }
    public static void main(String[] args) {
        TreeTraversals.Node root=TreeTraversals.sample();System.out.println(rootToLeafPaths(root));System.out.println(rootToLeafSum(root,8));System.out.println(countDownwardSum(root,7));System.out.println(symmetric(root));
    }
}
