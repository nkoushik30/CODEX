import java.util.*;
class Solution {
public List<List<Integer>> pathSum(TreeNode root,int targetSum){return paths(root,OptionalLong.of(targetSum));}
private record PathFrame(TreeNode node,long sum,boolean exit) { }
    private static List<List<Integer>> paths(TreeNode root,OptionalLong target) {
        if(root==null)return List.of();List<List<Integer>> output=new ArrayList<>();List<Integer> path=new ArrayList<>();ArrayDeque<PathFrame> work=new ArrayDeque<>();work.push(new PathFrame(root,0,false));
        while(!work.isEmpty()) {
            PathFrame frame=work.pop();if(frame.exit()){path.remove(path.size()-1);continue;}
            TreeNode node=frame.node();long sum=Math.addExact(frame.sum(),node.val);path.add(node.val);work.push(new PathFrame(node,sum,true));
            if(node.left==null&&node.right==null){if(target.isEmpty()||sum==target.getAsLong())output.add(List.copyOf(path));}
            else{if(node.right!=null)work.push(new PathFrame(node.right,sum,false));if(node.left!=null)work.push(new PathFrame(node.left,sum,false));}
        }
        return List.copyOf(output);
    }
}
