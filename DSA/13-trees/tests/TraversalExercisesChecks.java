import java.util.List;
import java.util.NoSuchElementException;

public final class TraversalExercisesChecks {
    private static int checks;
    private TraversalExercisesChecks() { }
    private static void equal(Object actual,Object expected){checks++;if(!actual.equals(expected))throw new AssertionError(actual+" != "+expected);}
    private static void throwsType(Class<? extends Throwable> type,Runnable action){
        checks++;try{action.run();}catch(Throwable error){if(type.isInstance(error))return;throw new AssertionError(error);}throw new AssertionError("missing "+type);
    }
    public static void main(String[] args){
        TreeTraversals.Node sample=TreeTraversals.sample();
        equal(TraversalExercises.preorderDepths(sample),List.of(new TraversalExercises.Visit(1,0),new TraversalExercises.Visit(2,1),new TraversalExercises.Visit(4,2),new TraversalExercises.Visit(5,2),new TraversalExercises.Visit(3,1),new TraversalExercises.Visit(6,2)));
        equal(TraversalExercises.preorderDepths(null),List.of());
        TreeTraversals.Node sparse=new TreeTraversals.Node(7);sparse.right=new TreeTraversals.Node(8);
        equal(TraversalExercises.serialize(sparse),"7,#,8,#,#");equal(TraversalExercises.serialize(null),"#");
        TreeTraversals.Node bst=new TreeTraversals.Node(2);bst.left=new TreeTraversals.Node(1);bst.right=new TreeTraversals.Node(3);
        TraversalExercises.BstIterator it=new TraversalExercises.BstIterator(bst);
        equal(it.next(),1);equal(it.next(),2);equal(it.next(),3);equal(it.hasNext(),false);
        throwsType(NoSuchElementException.class,it::next);
        equal(new TraversalExercises.BstIterator(null).hasNext(),false);
        equal(TraversalExercises.strictBst(bst),true);bst.left=new TreeTraversals.Node(2);equal(TraversalExercises.strictBst(bst),false);
        equal(TraversalExercises.strictBst(null),true);
        var sizes=TraversalExercises.subtreeSizes(sample);equal(sizes.get(sample),6);equal(sizes.get(sample.left),3);equal(sizes.get(sample.right),2);
        equal(TraversalExercises.subtreeSizes(null).size(),0);
        var sum=new TraversalExercises.Expression('+',new TraversalExercises.Expression(2),new TraversalExercises.Expression(3));
        equal(TraversalExercises.evaluate(new TraversalExercises.Expression('*',sum,new TraversalExercises.Expression(4))),20L);
        throwsType(ArithmeticException.class,()->TraversalExercises.evaluate(new TraversalExercises.Expression('/',sum,new TraversalExercises.Expression(0))));
        throwsType(ArithmeticException.class,()->TraversalExercises.evaluate(new TraversalExercises.Expression('+',new TraversalExercises.Expression(Long.MAX_VALUE),new TraversalExercises.Expression(1))));
        equal(TraversalExercises.levelSums(sample),List.of(1L,5L,15L));equal(TraversalExercises.levelSums(null),List.of());
        TreeTraversals.Node large=new TreeTraversals.Node(0);large.left=new TreeTraversals.Node(Integer.MAX_VALUE);large.right=new TreeTraversals.Node(Integer.MAX_VALUE);
        equal(TraversalExercises.levelSums(large),List.of(0L,4294967294L));
        equal(TraversalExercises.zigzag(sample),List.of(List.of(1),List.of(3,2),List.of(4,5,6)));equal(TraversalExercises.zigzag(null),List.of());
        System.out.println("Traversal exercise assertions: "+checks);
    }
}
