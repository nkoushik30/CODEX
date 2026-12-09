import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.TreeMap;

public final class TreeViewChecks {
    private static int checks;
    private TreeViewChecks() { }
    private record Spot(TreeTraversals.Node node,int depth,int column,int order,BigInteger index) { }
    private static void check(boolean condition){checks++;if(!condition)throw new AssertionError("check "+checks);}
    private static void collect(TreeTraversals.Node node,int depth,int column,BigInteger index,List<Spot> nodes,List<TreeTraversals.Node> path,List<List<TreeTraversals.Node>> leaves) {
        if(node==null)return;nodes.add(new Spot(node,depth,column,nodes.size(),index));path.add(node);
        if(node.left==null&&node.right==null)leaves.add(List.copyOf(path));
        collect(node.left,depth+1,column-1,index.shiftLeft(1).add(BigInteger.ONE),nodes,path,leaves);
        collect(node.right,depth+1,column+1,index.shiftLeft(1).add(BigInteger.TWO),nodes,path,leaves);path.remove(path.size()-1);
    }
    private static void compare(TreeTraversals.Node root) {
        List<Spot> nodes=new ArrayList<>();List<List<TreeTraversals.Node>> paths=new ArrayList<>();collect(root,0,0,BigInteger.ZERO,nodes,new ArrayList<>(),paths);
        Map<Integer,List<Spot>> columns=new TreeMap<>(),levels=new TreeMap<>();
        for(Spot spot:nodes){columns.computeIfAbsent(spot.column(),k->new ArrayList<>()).add(spot);levels.computeIfAbsent(spot.depth(),k->new ArrayList<>()).add(spot);}
        List<List<Integer>> vertical=new ArrayList<>();List<Integer> top=new ArrayList<>(),bottom=new ArrayList<>(),left=new ArrayList<>(),right=new ArrayList<>();BigInteger width=BigInteger.ZERO;
        for(List<Spot> column:columns.values()) {
            List<Spot> ordered=new ArrayList<>(column);ordered.sort(Comparator.comparingInt(Spot::depth).thenComparingInt(s->s.node().value));vertical.add(ordered.stream().map(s->s.node().value).toList());
            ordered.sort(Comparator.comparingInt(Spot::depth).thenComparingInt(Spot::order));top.add(ordered.get(0).node().value);bottom.add(ordered.get(ordered.size()-1).node().value);
        }
        for(List<Spot> level:levels.values()) {
            left.add(level.get(0).node().value);right.add(level.get(level.size()-1).node().value);
            BigInteger minimum=level.stream().map(Spot::index).min(BigInteger::compareTo).orElseThrow(),maximum=level.stream().map(Spot::index).max(BigInteger::compareTo).orElseThrow();width=width.max(maximum.subtract(minimum).add(BigInteger.ONE));
        }
        List<Integer> boundary=new ArrayList<>();
        if(root!=null) {
            boundary.add(root.value);
            if(root.left!=null){List<TreeTraversals.Node> first=paths.get(0);for(int i=1;i<first.size()-1;i++)boundary.add(first.get(i).value);}
            if(root.left!=null||root.right!=null)for(List<TreeTraversals.Node> path:paths)boundary.add(path.get(path.size()-1).value);
            if(root.right!=null){List<TreeTraversals.Node> last=paths.get(paths.size()-1);for(int i=last.size()-2;i>0;i--)boundary.add(last.get(i).value);}
        }
        TreeViews.Views got=TreeViews.analyze(root);check(got.vertical().equals(vertical));check(got.top().equals(top));check(got.bottom().equals(bottom));check(got.left().equals(left));check(got.right().equals(right));check(TreeViews.boundary(root).equals(boundary));check(TreeViews.maximumWidth(root).equals(width));
    }
    public static void main(String[] args) {
        compare(null);compare(TreeTraversals.sample());Random random=new Random(1304);
        for(int trial=0;trial<3000;trial++) {
            TreeTraversals.Node root=new TreeTraversals.Node(random.nextInt(7)-3);List<TreeTraversals.Node> available=new ArrayList<>();available.add(root);
            for(int i=1,n=1+random.nextInt(40);i<n;i++) {
                TreeTraversals.Node parent=available.get(random.nextInt(available.size())),child=new TreeTraversals.Node(random.nextInt(7)-3);
                if(parent.left==null&&parent.right==null){if(random.nextBoolean())parent.left=child;else parent.right=child;}
                else if(parent.left==null)parent.left=child;else parent.right=child;
                if(parent.left!=null&&parent.right!=null)available.remove(parent);available.add(child);
            }
            compare(root);
        }
        TreeTraversals.Node root=new TreeTraversals.Node(0),left=root,right=root;
        for(int depth=1;depth<=130;depth++){left.left=new TreeTraversals.Node(depth);left=left.left;right.right=new TreeTraversals.Node(depth);right=right.right;}
        check(TreeViews.maximumWidth(root).equals(BigInteger.ONE.shiftLeft(130)));
        check(TreeViews.analyze(TreeTraversals.sample()).vertical().equals(List.of(List.of(4),List.of(2),List.of(1,5),List.of(3),List.of(6))));
        System.out.println("Tree view / DFS coordinate / leaf-path boundary / exact width independent checks passed: "+checks);
    }
}
