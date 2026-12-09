import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalInt;
import java.util.TreeMap;

public final class OrderedApplications {
    private OrderedApplications() { }
    public record Interval(long start,long end) { }
    /** Nonoverlapping half-open intervals; touching endpoints allowed, long endpoints never subtracted. */
    public static final class Calendar {
        private final TreeMap<Long,Long> intervals=new TreeMap<>();
        public boolean book(long start,long end){
            if(start>=end)throw new IllegalArgumentException("nonempty half-open interval required");Map.Entry<Long,Long> previous=intervals.floorEntry(start),next=intervals.ceilingEntry(start);
            if(previous!=null&&previous.getValue()>start||next!=null&&next.getKey()<end)return false;intervals.put(start,end);return true;
        }
        public boolean cancel(long start){return intervals.remove(start)!=null;}
        public Optional<Interval> nextAtOrAfter(long time){Map.Entry<Long,Long> next=intervals.ceilingEntry(time);return next==null?Optional.empty():Optional.of(new Interval(next.getKey(),next.getValue()));}
        public List<Interval> snapshot(){return intervals.entrySet().stream().map(entry->new Interval(entry.getKey(),entry.getValue())).toList();}
    }
    /** For each full window, greatest present value <= query; duplicate counts retained. */
    public static List<OptionalInt> windowFloors(int[] values,int window,int query){
        if(window<=0||window>values.length)throw new IllegalArgumentException("window1..n");TreeMap<Integer,Integer> counts=new TreeMap<>();List<OptionalInt> output=new ArrayList<>(values.length-window+1);
        for(int i=0;i<values.length;i++){
            counts.merge(values[i],1,Math::addExact);
            if(i>=window){int outgoing=values[i-window],remaining=counts.get(outgoing)-1;if(remaining==0)counts.remove(outgoing);else counts.put(outgoing,remaining);}
            if(i>=window-1){Integer floor=counts.floorKey(query);output.add(floor==null?OptionalInt.empty():OptionalInt.of(floor));}
        }
        return List.copyOf(output);
    }
    public static void main(String[] args){Calendar calendar=new Calendar();System.out.println(calendar.book(10,20)+" "+calendar.book(20,30)+" "+calendar.book(15,25));System.out.println(calendar.snapshot());System.out.println(windowFloors(new int[]{2,2,5,1},2,3));}
}
