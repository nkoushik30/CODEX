import java.util.*;
import java.math.BigInteger;
class Solution {
public int widthOfBinaryTree(TreeNode root) {return maximumWidth(root).intValueExact();}
private record Indexed(TreeNode node,BigInteger index) { }
    public static BigInteger maximumWidth(TreeNode root) {
        if(root==null)return BigInteger.ZERO;
        ArrayDeque<Indexed> queue=new ArrayDeque<>();queue.add(new Indexed(root,BigInteger.ZERO));BigInteger best=BigInteger.ONE;
        while(!queue.isEmpty()) {
            int size=queue.size();BigInteger base=queue.peekFirst().index(),last=BigInteger.ZERO;
            for(int i=0;i<size;i++) {
                Indexed item=queue.removeFirst();BigInteger normalized=item.index().subtract(base);last=normalized;
                if(item.node().left!=null)queue.addLast(new Indexed(item.node().left,normalized.shiftLeft(1).add(BigInteger.ONE)));
                if(item.node().right!=null)queue.addLast(new Indexed(item.node().right,normalized.shiftLeft(1).add(BigInteger.TWO)));
            }
            best=best.max(last.add(BigInteger.ONE));
        }
        return best;
    }
}
