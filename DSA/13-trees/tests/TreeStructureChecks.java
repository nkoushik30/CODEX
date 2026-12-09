import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public final class TreeStructureChecks {
    private static int checks;
    private TreeStructureChecks() { }
    private static void check(boolean condition){checks++;if(!condition)throw new AssertionError("check "+checks);}
    private static void rejects(Runnable action){boolean failed=false;try{action.run();}catch(IllegalArgumentException e){failed=true;}check(failed);}
    private static void checkSlots(Integer[] slots) {
        TreeTraversals.Node a=TreeStructures.fromSlotsIterative(slots),b=TreeStructures.fromSlotsRecursive(slots);
        check(TreeTraversals.preorderIterative(a).equals(TreeTraversals.preorderIterative(b)));
        check(TreeTraversals.inorderIterative(a).equals(TreeTraversals.inorderIterative(b)));
        record Entry(TreeTraversals.Node node,long index,int depth) { }
        ArrayDeque<Entry> work=new ArrayDeque<>();if(a!=null)work.add(new Entry(a,0,0));
        int count=0,leaves=0,maxDegree=0,minLeaf=Integer.MAX_VALUE,maxLeaf=-1;long maxIndex=-1;boolean full=true,degenerate=true;
        while(!work.isEmpty()) {
            Entry e=work.removeFirst();check(slots[(int)e.index()]!=null&&slots[(int)e.index()]==e.node().value);count++;maxIndex=Math.max(maxIndex,e.index());
            int degree=(e.node().left==null?0:1)+(e.node().right==null?0:1);maxDegree=Math.max(maxDegree,degree);
            if(degree==0){leaves++;minLeaf=Math.min(minLeaf,e.depth());maxLeaf=Math.max(maxLeaf,e.depth());}
            if(degree==1)full=false;if(degree==2)degenerate=false;
            if(e.node().left!=null)work.add(new Entry(e.node().left,2*e.index()+1,e.depth()+1));
            if(e.node().right!=null)work.add(new Entry(e.node().right,2*e.index()+2,e.depth()+1));
        }
        int present=0;for(Integer slot:slots)if(slot!=null)present++;check(count==present);
        TreeStructures.Shape shape=TreeStructures.classify(a);check(shape.full()==full);check(shape.complete()==(maxIndex==count-1L));check(shape.perfect()==(count==0||full&&minLeaf==maxLeaf));check(shape.degenerate()==degenerate);check(shape.leaves()==leaves);check(shape.maximumChildDegree()==maxDegree);
    }
    public static void main(String[] args) {
        checkSlots(new Integer[]{});checkSlots(new Integer[]{null});Random random=new Random(1302);
        for(int trial=0;trial<3000;trial++) {
            Integer[] slots=new Integer[random.nextInt(128)];if(slots.length>0&&random.nextBoolean())slots[0]=random.nextInt();
            for(int i=1;i<slots.length;i++)if(slots[(i-1)/2]!=null&&random.nextInt(3)!=0)slots[i]=random.nextInt();checkSlots(slots);
        }
        rejects(()->TreeStructures.fromSlotsIterative(new Integer[]{null,1}));rejects(()->TreeStructures.fromSlotsRecursive(new Integer[]{1,null,2,3}));
        for(int degree=0;degree<=100;degree++) {
            List<TreeStructures.NaryNode> children=new ArrayList<>();for(int i=0;i<degree;i++)children.add(new TreeStructures.NaryNode(7,List.of()));
            TreeStructures.NaryStats stats=TreeStructures.analyzeNary(new TreeStructures.NaryNode(7,children));check(stats.nodes()==degree+1);check(stats.edges()==degree);check(stats.leaves()==(degree==0?1:degree));check(stats.maximumChildDegree()==degree);check(stats.levelSizes().equals(degree==0?List.of(1):List.of(1,degree)));
        }
        TreeStructures.NaryNode child=new TreeStructures.NaryNode(1,List.of());rejects(()->TreeStructures.analyzeNary(new TreeStructures.NaryNode(0,List.of(child,child))));
        check(TreeStructures.analyzeNary(null).nodes()==0);
        System.out.println("Tree representation / shape / N-ary identity independent checks passed: "+checks);
    }
}
