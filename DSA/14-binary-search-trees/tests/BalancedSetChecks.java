import java.util.ArrayList;
import java.util.List;
import java.util.OptionalInt;
import java.util.Random;
import java.util.TreeSet;

public final class BalancedSetChecks {
    private static int checks;
    private BalancedSetChecks() { }
    private static void check(boolean condition){checks++;if(!condition)throw new AssertionError("check "+checks);}
    private static void rejects(Runnable action){boolean failed=false;try{action.run();}catch(IllegalArgumentException e){failed=true;}check(failed);}
    private static void model(BalancedSets.OrderedSet set,long seed){Random random=new Random(seed);TreeSet<Integer> model=new TreeSet<>();for(int op=0;op<10000;op++){int key=random.nextInt(601)-300;if(random.nextBoolean())check(set.add(key)==model.add(key));else check(set.remove(key)==model.remove(key));check(set.contains(key)==model.contains(key));check(set.size()==model.size());check(set.valid());List<Integer> keys=new ArrayList<>(model);check(set.keys().equals(keys));check(set.rank(key)==model.headSet(key).size());int rank=random.nextInt(model.size()+2);check(set.select(rank).equals(rank<keys.size()?OptionalInt.of(keys.get(rank)):OptionalInt.empty()));}rejects(()->set.select(-1));}
    public static void main(String[] args){
        model(new BalancedSets.Avl(),1402);model(new BalancedSets.Treap(42),1403);model(new BalancedSets.Treap(1),1404);
        for(int[] order:new int[][]{{30,20,10},{10,20,30},{30,10,20},{10,30,20}}){BalancedSets.Avl avl=new BalancedSets.Avl();for(int key:order)avl.add(key);check(avl.valid());check(avl.rootKey().orElseThrow()==20);check(avl.height()==2);}
        Random random=new Random(1405);
        for(int trial=0;trial<1000;trial++) {
            BalancedSets.Treap tree=new BalancedSets.Treap(trial);TreeSet<Integer> model=new TreeSet<>();for(int i=0,n=random.nextInt(100);i<n;i++){int key=random.nextInt(201)-100;tree.add(key);model.add(key);}int pivot=random.nextInt(301)-150;BalancedSets.Treap.Parts parts=tree.partition(pivot);
            check(tree.size()==0);check(parts.lower().keys().equals(new ArrayList<>(model.headSet(pivot))));check(parts.upper().keys().equals(new ArrayList<>(model.tailSet(pivot))));check(parts.lower().valid()&&parts.upper().valid());BalancedSets.Treap joined=BalancedSets.Treap.joinDisjoint(parts.lower(),parts.upper());check(parts.lower().size()==0&&parts.upper().size()==0);check(joined.keys().equals(new ArrayList<>(model)));check(joined.valid());
        }
        BalancedSets.Treap a=new BalancedSets.Treap(1),b=new BalancedSets.Treap(2);a.add(3);b.add(2);rejects(()->BalancedSets.Treap.joinDisjoint(a,b));check(a.keys().equals(List.of(3))&&b.keys().equals(List.of(2)));rejects(()->BalancedSets.Treap.joinDisjoint(a,a));
        for(BalancedSets.OrderedSet set:new BalancedSets.OrderedSet[]{new BalancedSets.Avl(),new BalancedSets.Treap(42)}){set.add(Integer.MIN_VALUE);set.add(Integer.MAX_VALUE);check(set.valid());check(set.rank(Integer.MAX_VALUE)==1);check(set.select(0).orElseThrow()==Integer.MIN_VALUE);set.remove(Integer.MIN_VALUE);set.remove(Integer.MAX_VALUE);check(set.size()==0&&set.valid());for(int i=0;i<20000;i++)set.add(i);check(set.valid()&&set.size()==20000);for(int i=0;i<20000;i+=2)set.remove(i);check(set.valid()&&set.size()==10000);for(int i=1;i<20000;i+=2)set.remove(i);check(set.valid()&&set.size()==0);}
        System.out.println("AVL / treap TreeSet / rank-select / split-join invariant checks passed: "+checks);
    }
}
