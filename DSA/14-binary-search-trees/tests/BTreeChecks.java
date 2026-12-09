import java.util.ArrayList;
import java.util.Random;
import java.util.TreeSet;

public final class BTreeChecks {
    private static int checks;
    private BTreeChecks() { }
    private static void check(boolean condition){checks++;if(!condition)throw new AssertionError("check "+checks);}
    public static void main(String[] args){
        for(int degree:new int[]{2,3,4,8,64}){BTreeSet tree=new BTreeSet(degree);TreeSet<Integer> model=new TreeSet<>();Random random=new Random(1407+degree);for(int op=0;op<10000;op++){int key=random.nextInt(1001)-500;if(random.nextBoolean())check(tree.add(key)==model.add(key));else check(tree.remove(key)==model.remove(key));check(tree.valid());check(tree.size()==model.size());check(tree.contains(key)==model.contains(key));check(tree.keys().equals(new ArrayList<>(model)));}tree.add(Integer.MIN_VALUE);tree.add(Integer.MAX_VALUE);check(tree.valid());check(tree.contains(Integer.MIN_VALUE)&&tree.contains(Integer.MAX_VALUE));}
        for(int degree:new int[]{2,3,8}){BTreeSet tree=new BTreeSet(degree);for(int i=0;i<20000;i++)tree.add(i);check(tree.valid()&&tree.size()==20000);for(int parity=0;parity<2;parity++)for(int i=parity;i<20000;i+=2){check(tree.remove(i));if(i%100==parity)check(tree.valid());}check(tree.valid()&&tree.size()==0&&tree.height()==0);check(!tree.remove(0));}
        System.out.println("B-tree occupancy / uniform depth / TreeSet / borrow-merge checks passed: "+checks);
    }
}
