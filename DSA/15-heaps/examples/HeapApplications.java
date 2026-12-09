import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

public final class HeapApplications {
    private HeapApplications() { }
    public static int kthLargest(int[] values,int k){return kth(values,k,true);}
    public static int kthSmallest(int[] values,int k){return kth(values,k,false);}
    private static int kth(int[] values,int k,boolean largest){
        if(k<=0||k>values.length)throw new IllegalArgumentException("rank1..n");IntHeap candidates=new IntHeap(!largest);
        for(int value:values){if(candidates.size()<k)candidates.add(value);else if(largest?value>candidates.peek().orElseThrow():value<candidates.peek().orElseThrow())candidates.replaceRoot(value);}return candidates.peek().orElseThrow();
    }
    private record Count(int value,int frequency) { }
    /** Exactly k distinct values: frequency descending, value ascending on ties. */
    public static List<Integer> topFrequent(int[] values,int k){
        Map<Integer,Integer> counts=new HashMap<>();for(int value:values)counts.merge(value,1,Math::addExact);
        if(k<0||k>counts.size())throw new IllegalArgumentException("k0..distinct");if(k==0)return List.of();
        Comparator<Count> worst=Comparator.comparingInt(Count::frequency).thenComparing(Comparator.comparingInt(Count::value).reversed());PriorityQueue<Count> heap=new PriorityQueue<>(worst);
        for(Map.Entry<Integer,Integer> entry:counts.entrySet()){Count item=new Count(entry.getKey(),entry.getValue());if(heap.size()<k)heap.add(item);else if(worst.compare(item,heap.element())>0){heap.remove();heap.add(item);}}
        List<Count> best=new ArrayList<>(heap);best.sort(Comparator.comparingInt(Count::frequency).reversed().thenComparingInt(Count::value));return best.stream().map(Count::value).toList();
    }
    private record Cursor(int value,int source,int offset) { }
    /** Stable source tie order; sorted nonnull arrays, no input mutation. */
    public static int[] mergeSortedArrays(List<int[]> input){
        List<int[]> sources=List.copyOf(input);long total=0;
        for(int[] source:sources){total=Math.addExact(total,source.length);for(int i=1;i<source.length;i++)if(source[i-1]>source[i])throw new IllegalArgumentException("unsorted source");}
        if(total>Integer.MAX_VALUE)throw new IllegalArgumentException("output too large");int[] output=new int[(int)total];
        PriorityQueue<Cursor> heap=new PriorityQueue<>(Comparator.comparingInt(Cursor::value).thenComparingInt(Cursor::source));
        for(int i=0;i<sources.size();i++)if(sources.get(i).length>0)heap.add(new Cursor(sources.get(i)[0],i,0));
        int at=0;while(!heap.isEmpty()){Cursor cursor=heap.remove();output[at++]=cursor.value();int next=cursor.offset()+1;int[] source=sources.get(cursor.source());if(next<source.length)heap.add(new Cursor(source[next],cursor.source(),next));}return output;
    }
    /** Optimal pairwise merge cost for nonnegative lengths; checked long arithmetic. */
    public static long optimalMergeCost(long[] lengths){
        PriorityQueue<Long> heap=new PriorityQueue<>();for(long length:lengths){if(length<0)throw new IllegalArgumentException("negative length");heap.add(length);}long cost=0;
        while(heap.size()>1){long combined=Math.addExact(heap.remove(),heap.remove());cost=Math.addExact(cost,combined);heap.add(combined);}return cost;
    }
    public record Meeting(long start,long end) { }
    /** Nonempty half-open intervals; touching meetings can reuse a room. */
    public static int meetingRooms(List<Meeting> input){
        List<Meeting> meetings=new ArrayList<>(input);for(Meeting meeting:meetings)if(meeting.start()>=meeting.end())throw new IllegalArgumentException("empty/reversed meeting");meetings.sort(Comparator.comparingLong(Meeting::start).thenComparingLong(Meeting::end));PriorityQueue<Long> ends=new PriorityQueue<>();int rooms=0;
        for(Meeting meeting:meetings){while(!ends.isEmpty()&&ends.element()<=meeting.start())ends.remove();ends.add(meeting.end());rooms=Math.max(rooms,ends.size());}return rooms;
    }
    public static void main(String[] args){System.out.println(kthLargest(new int[]{3,2,1,5,6,4},2));System.out.println(topFrequent(new int[]{1,1,2,2,3},2));System.out.println(java.util.Arrays.toString(mergeSortedArrays(List.of(new int[]{1,4},new int[]{1,3},new int[]{}))));System.out.println(optimalMergeCost(new long[]{4,3,2,6}));System.out.println(meetingRooms(List.of(new Meeting(0,10),new Meeting(5,8),new Meeting(10,12))));}
}
