import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.OptionalInt;
import java.util.PriorityQueue;
import java.util.Random;

public final class HeapCoreChecks {
    private static int checks;
    private HeapCoreChecks() { }
    private static void check(boolean condition){checks++;if(!condition)throw new AssertionError("check "+checks);}
    private static void rejects(Runnable action){boolean failed=false;try{action.run();}catch(IllegalArgumentException|NoSuchElementException e){failed=true;}check(failed);}
    private static void build(int[] values){int[] before=values.clone(),sorted=values.clone();Arrays.sort(sorted);check(Arrays.equals(IntHeap.sortedCopy(values),sorted));check(Arrays.equals(values,before));for(boolean maximum:new boolean[]{false,true}){IntHeap heap=new IntHeap(values,maximum);check(heap.valid());for(int i=0;i<values.length;i++)check(heap.poll().orElseThrow()==sorted[maximum?sorted.length-1-i:i]);check(heap.poll().isEmpty());check(heap.valid());}}
    public static void main(String[] args){
        Random random=new Random(1501);
        for(boolean maximum:new boolean[]{false,true}){IntHeap heap=new IntHeap(maximum);PriorityQueue<Integer> model=new PriorityQueue<>(maximum?Comparator.<Integer>reverseOrder():Comparator.<Integer>naturalOrder());
            for(int op=0;op<20000;op++) {
                int kind=random.nextInt(4),value=random.nextInt(21)-10;
                if(kind==0||model.isEmpty()){heap.add(value);model.add(value);}
                else if(kind==1){check(heap.poll().orElseThrow()==model.remove());}
                else if(kind==2){int[] slots=heap.snapshot();int index=random.nextInt(slots.length);check(heap.removeAt(index)==slots[index]);check(model.remove(slots[index]));}
                else{check(heap.replaceRoot(value)==model.remove());model.add(value);}
                check(heap.valid());check(heap.size()==model.size());check(heap.peek().equals(model.isEmpty()?OptionalInt.empty():OptionalInt.of(model.peek())));int[] got=heap.snapshot();Arrays.sort(got);List<Integer> expected=new ArrayList<>(model);expected.sort(Comparator.naturalOrder());check(Arrays.equals(got,expected.stream().mapToInt(Integer::intValue).toArray()));
            }
        }
        for(int length=0;length<=7;length++){int count=(int)Math.pow(3,length);for(int mask=0;mask<count;mask++){int[] values=new int[length];int code=mask;for(int i=0;i<length;i++){values[i]=code%3-1;code/=3;}build(values);}}
        build(new int[]{Integer.MAX_VALUE,Integer.MIN_VALUE,0,Integer.MAX_VALUE});int[] deep=new int[20000];for(int i=0;i<deep.length;i++)deep[i]=i;build(deep);
        IntHeap empty=new IntHeap(false);rejects(()->empty.removeAt(0));rejects(()->empty.removeAt(-1));rejects(()->empty.replaceRoot(1));check(empty.peek().isEmpty()&&empty.poll().isEmpty());
        System.out.println("Heap PriorityQueue / physical removal / exhaustive heapify / sorted-copy checks passed: "+checks);
    }
}
