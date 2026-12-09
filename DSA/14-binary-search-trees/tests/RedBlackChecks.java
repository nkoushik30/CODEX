import java.util.ArrayList;
import java.util.List;
import java.util.OptionalInt;
import java.util.Random;
import java.util.TreeSet;

public final class RedBlackChecks {
    private static int checks;
    private RedBlackChecks() { }
    private static void check(boolean condition){checks++;if(!condition)throw new AssertionError("check "+checks);}
    private static void permutation(int[] values,int at){
        if(at==values.length){for(int mode=0;mode<3;mode++){RedBlackSet set=new RedBlackSet();TreeSet<Integer> model=new TreeSet<>();for(int key:values){check(set.add(key)==model.add(key));check(set.valid());}for(int i=0;i<values.length;i++){int key=mode==0?values[i]:mode==1?values[values.length-1-i]:i;check(set.remove(key)==model.remove(key));check(set.valid());check(set.keys().equals(new ArrayList<>(model)));}check(set.size()==0);}return;}
        for(int i=at;i<values.length;i++){int swap=values[at];values[at]=values[i];values[i]=swap;permutation(values,at+1);swap=values[at];values[at]=values[i];values[i]=swap;}
    }
    public static void main(String[] args){
        Random random=new Random(1406);RedBlackSet set=new RedBlackSet();TreeSet<Integer> model=new TreeSet<>();
        for(int op=0;op<15000;op++){int key=random.nextInt(1001)-500;if(random.nextBoolean())check(set.add(key)==model.add(key));else check(set.remove(key)==model.remove(key));check(set.valid());check(set.size()==model.size());check(set.contains(key)==model.contains(key));List<Integer> keys=new ArrayList<>(model);check(set.keys().equals(keys));check(set.rank(key)==model.headSet(key).size());int rank=random.nextInt(keys.size()+2);check(set.select(rank).equals(rank<keys.size()?OptionalInt.of(keys.get(rank)):OptionalInt.empty()));}
        for(int n=0;n<=7;n++){int[] values=new int[n];for(int i=0;i<n;i++)values[i]=i;permutation(values,0);}
        RedBlackSet extremes=new RedBlackSet();extremes.add(Integer.MIN_VALUE);extremes.add(Integer.MAX_VALUE);check(extremes.valid());check(extremes.keys().equals(List.of(Integer.MIN_VALUE,Integer.MAX_VALUE)));extremes.remove(Integer.MIN_VALUE);extremes.remove(Integer.MAX_VALUE);check(extremes.valid()&&extremes.size()==0);
        for(int i=0;i<20000;i++)extremes.add(i);check(extremes.valid()&&extremes.size()==20000);for(int i=19999;i>=0;i--)check(extremes.remove(i));check(extremes.valid()&&extremes.size()==0);
        System.out.println("Red-black TreeSet / black-height / exhaustive small permutation checks passed: "+checks);
    }
}
