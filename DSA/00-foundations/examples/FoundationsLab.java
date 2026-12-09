import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

/** Operation accounting and Java 17 ordering examples. */
public final class FoundationsLab {
    private FoundationsLab() { }
    public static final class DynamicIntArray {
        private int[] elements=new int[1];
        private int size;
        private long copiedElements;
        public void append(int value){
            if(size==elements.length){
                int newCapacity=Math.multiplyExact(elements.length,2);
                elements=Arrays.copyOf(elements,newCapacity);copiedElements+=size;
            }
            elements[size++]=value;
        }
        public int get(int index){if(index<0||index>=size)throw new IndexOutOfBoundsException();return elements[index];}
        public int size(){return size;}
        public int capacity(){return elements.length;}
        public long copiedElements(){return copiedElements;}
    }
    public record Pair<L,R>(L left,R right) { }
    /** Natural ordering is consistent with record equality: both fields participate. */
    public record Job(int priority,String name) implements Comparable<Job> {
        public Job { Objects.requireNonNull(name); }
        @Override public int compareTo(Job other){
            int byPriority=Integer.compare(priority,other.priority);
            return byPriority!=0?byPriority:name.compareTo(other.name);
        }
    }
    public static List<Job> sortJobs(List<Job> input){
        List<Job> result=new ArrayList<>(input);result.sort(Comparator.naturalOrder());return List.copyOf(result);
    }
    /** Counts search iterations rather than measuring elapsed runtime. */
    public static int binarySearchComparisons(int[] sorted,int target){
        int lo=0,hi=sorted.length-1,comparisons=0;
        while(lo<=hi){int mid=lo+(hi-lo)/2;comparisons++;if(sorted[mid]==target)return comparisons;if(sorted[mid]<target)lo=mid+1;else hi=mid-1;}
        return comparisons;
    }
    public static void main(String[] args){
        DynamicIntArray values=new DynamicIntArray();for(int i=0;i<9;i++)values.append(i);
        System.out.println("size="+values.size()+", capacity="+values.capacity()+", copied="+values.copiedElements());
        System.out.println(sortJobs(List.of(new Job(Integer.MAX_VALUE,"z"),new Job(Integer.MIN_VALUE,"a"))));
        Pair<String,Integer> pair=new Pair<>("count",9);System.out.println(pair);
    }
}
