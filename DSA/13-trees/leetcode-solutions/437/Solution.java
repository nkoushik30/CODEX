import java.util.*;
class Solution {
public int pathSum(TreeNode root,int targetSum){return Math.toIntExact(countDownwardSum(root,targetSum));}
private record PathFrame(TreeNode node,long sum,boolean exit) { }
    public static long countDownwardSum(TreeNode root,long target) {
        if(root==null)return 0;Map<Long,Long> counts=new HashMap<>();counts.put(0L,1L);long answer=0;ArrayDeque<PathFrame> work=new ArrayDeque<>();work.push(new PathFrame(root,0,false));
        while(!work.isEmpty()) {
            PathFrame frame=work.pop();
            if(frame.exit()){long remaining=counts.get(frame.sum())-1;if(remaining==0)counts.remove(frame.sum());else counts.put(frame.sum(),remaining);continue;}
            TreeNode node=frame.node();long sum=Math.addExact(frame.sum(),node.val);
            // An unrepresentable difference cannot equal a representable stored prefix.
            long matches=0;try{matches=counts.getOrDefault(Math.subtractExact(sum,target),0L);}catch(ArithmeticException overflow){/* no matching prefix */}
            answer=Math.addExact(answer,matches);counts.put(sum,Math.incrementExact(counts.getOrDefault(sum,0L)));work.push(new PathFrame(node,sum,true));
            if(node.right!=null)work.push(new PathFrame(node.right,sum,false));if(node.left!=null)work.push(new PathFrame(node.left,sum,false));
        }
        return answer;
    }
}
