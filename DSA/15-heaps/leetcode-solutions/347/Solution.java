import java.util.*;
public final class Solution {
public int[] topKFrequent(int[] nums,int k){return topFrequent(nums,k).stream().mapToInt(Integer::intValue).toArray();}
private record Count(int value,int frequency) { }
    public static List<Integer> topFrequent(int[] values,int k){
        Map<Integer,Integer> counts=new HashMap<>();for(int value:values)counts.merge(value,1,Math::addExact);
        if(k<0||k>counts.size())throw new IllegalArgumentException("k0..distinct");if(k==0)return List.of();
        Comparator<Count> worst=Comparator.comparingInt(Count::frequency).thenComparing(Comparator.comparingInt(Count::value).reversed());PriorityQueue<Count> heap=new PriorityQueue<>(worst);
        for(Map.Entry<Integer,Integer> entry:counts.entrySet()){Count item=new Count(entry.getKey(),entry.getValue());if(heap.size()<k)heap.add(item);else if(worst.compare(item,heap.element())>0){heap.remove();heap.add(item);}}
        List<Count> best=new ArrayList<>(heap);best.sort(Comparator.comparingInt(Count::frequency).reversed().thenComparingInt(Count::value));return best.stream().map(Count::value).toList();
    }
}
