import java.util.*;
import java.math.BigInteger;
class Solution {
public List<List<Integer>> verticalTraversal(TreeNode root) {return analyze(root).vertical();}
    private record Position(TreeNode node,int row,int column) { }
    private record Located(int row,int value) { }
    public record Views(List<List<Integer>> vertical,List<Integer> top,List<Integer> bottom,List<Integer> left,List<Integer> right) {
        public Views {vertical=vertical.stream().map(List::copyOf).toList();top=List.copyOf(top);bottom=List.copyOf(bottom);left=List.copyOf(left);right=List.copyOf(right);}
    }
    public static Views analyze(TreeNode root) {
        
        Map<Integer,List<Located>> columns=new TreeMap<>();Map<Integer,Integer> top=new TreeMap<>(),bottom=new TreeMap<>();
        List<Integer> left=new ArrayList<>(),right=new ArrayList<>();ArrayDeque<Position> queue=new ArrayDeque<>();if(root!=null)queue.add(new Position(root,0,0));
        while(!queue.isEmpty()) {
            int size=queue.size();
            for(int i=0;i<size;i++) {
                Position p=queue.removeFirst();TreeNode node=p.node();
                if(i==0)left.add(node.val);if(i==size-1)right.add(node.val);
                top.putIfAbsent(p.column(),node.val);bottom.put(p.column(),node.val);
                columns.computeIfAbsent(p.column(),k->new ArrayList<>()).add(new Located(p.row(),node.val));
                if(node.left!=null)queue.addLast(new Position(node.left,Math.incrementExact(p.row()),Math.decrementExact(p.column())));
                if(node.right!=null)queue.addLast(new Position(node.right,Math.incrementExact(p.row()),Math.incrementExact(p.column())));
            }
        }
        List<List<Integer>> vertical=new ArrayList<>();
        for(List<Located> values:columns.values()){values.sort(Comparator.comparingInt(Located::row).thenComparingInt(Located::value));vertical.add(values.stream().map(Located::value).toList());}
        return new Views(vertical,new ArrayList<>(top.values()),new ArrayList<>(bottom.values()),left,right);
    }
}
