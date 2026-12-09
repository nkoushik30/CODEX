import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Random;

public final class HeapApplicationChecks {
    private static int checks;
    private HeapApplicationChecks() { }
    private static void check(boolean condition){checks++;if(!condition)throw new AssertionError("check "+checks);}
    private static void rejects(Runnable action){boolean failed=false;try{action.run();}catch(IllegalArgumentException|ArithmeticException e){failed=true;}check(failed);}
    private static long mergeOracle(List<Long> input,Map<List<Long>,Long> memo){List<Long> values=input.stream().sorted().toList();if(values.size()<2)return 0;Long cached=memo.get(values);if(cached!=null)return cached;long best=Long.MAX_VALUE;for(int i=0;i<values.size();i++)for(int j=i+1;j<values.size();j++){List<Long> next=new ArrayList<>();long merged=values.get(i)+values.get(j);for(int k=0;k<values.size();k++)if(k!=i&&k!=j)next.add(values.get(k));next.add(merged);best=Math.min(best,merged+mergeOracle(next,memo));}memo.put(values,best);return best;}
    public static void main(String[] args){
        Random random=new Random(1502);
        for(int trial=0;trial<2000;trial++) {
            int[] values=new int[1+random.nextInt(35)];for(int i=0;i<values.length;i++)values[i]=random.nextInt(15)-7;int[] saved=values.clone(),sorted=values.clone();Arrays.sort(sorted);
            for(int k=1;k<=values.length;k++){check(HeapApplications.kthLargest(values,k)==sorted[sorted.length-k]);check(HeapApplications.kthSmallest(values,k)==sorted[k-1]);}
            Map<Integer,Integer> counts=new HashMap<>();for(int value:values)counts.merge(value,1,Integer::sum);List<Integer> keys=new ArrayList<>(counts.keySet());keys.sort(Comparator.<Integer>comparingInt(counts::get).reversed().thenComparingInt(Integer::intValue));for(int k=0;k<=keys.size();k++)check(HeapApplications.topFrequent(values,k).equals(keys.subList(0,k)));check(Arrays.equals(values,saved));
            List<int[]> sources=new LinkedList<>();List<Integer> all=new ArrayList<>();for(int source=0,n=random.nextInt(10);source<n;source++){int[] array=new int[random.nextInt(12)];for(int i=0;i<array.length;i++)array[i]=random.nextInt(21)-10;Arrays.sort(array);sources.add(array);for(int value:array)all.add(value);}List<int[]> before=sources.stream().map(int[]::clone).toList();all.sort(Comparator.naturalOrder());check(Arrays.equals(HeapApplications.mergeSortedArrays(sources),all.stream().mapToInt(Integer::intValue).toArray()));int at=0;for(int[] source:sources)check(Arrays.equals(source,before.get(at++)));
            List<HeapApplications.Meeting> meetings=new ArrayList<>();for(int i=0,n=random.nextInt(15);i<n;i++){long start=random.nextInt(20)-10;meetings.add(new HeapApplications.Meeting(start,start+1+random.nextInt(8)));}List<HeapApplications.Meeting> old=List.copyOf(meetings);int maximum=0;for(HeapApplications.Meeting event:meetings){int active=0;for(HeapApplications.Meeting interval:meetings)if(interval.start()<=event.start()&&event.start()<interval.end())active++;maximum=Math.max(maximum,active);}check(HeapApplications.meetingRooms(meetings)==maximum);check(meetings.equals(old));
        }
        for(int trial=0;trial<300;trial++){long[] values=new long[random.nextInt(7)];List<Long> model=new ArrayList<>();for(int i=0;i<values.length;i++){values[i]=random.nextInt(10);model.add(values[i]);}check(HeapApplications.optimalMergeCost(values)==mergeOracle(model,new HashMap<>()));}
        check(HeapApplications.kthLargest(new int[]{Integer.MIN_VALUE,Integer.MAX_VALUE},1)==Integer.MAX_VALUE);check(HeapApplications.kthSmallest(new int[]{Integer.MIN_VALUE,Integer.MAX_VALUE},1)==Integer.MIN_VALUE);check(HeapApplications.meetingRooms(List.of(new HeapApplications.Meeting(Long.MIN_VALUE,0),new HeapApplications.Meeting(0,Long.MAX_VALUE)))==1);
        rejects(()->HeapApplications.kthLargest(new int[]{},1));rejects(()->HeapApplications.kthSmallest(new int[]{1},0));rejects(()->HeapApplications.topFrequent(new int[]{1},2));rejects(()->HeapApplications.topFrequent(new int[]{1},-1));rejects(()->HeapApplications.mergeSortedArrays(List.of(new int[]{2,1})));rejects(()->HeapApplications.optimalMergeCost(new long[]{-1}));rejects(()->HeapApplications.optimalMergeCost(new long[]{Long.MAX_VALUE,1}));rejects(()->HeapApplications.meetingRooms(List.of(new HeapApplications.Meeting(1,1))));
        check(HeapApplications.topFrequent(new int[]{Integer.MAX_VALUE,Integer.MIN_VALUE},1).equals(List.of(Integer.MIN_VALUE)));check(Arrays.equals(HeapApplications.mergeSortedArrays(List.of(new int[]{Integer.MIN_VALUE},new int[]{Integer.MAX_VALUE})),new int[]{Integer.MIN_VALUE,Integer.MAX_VALUE}));
        check(BigInteger.valueOf(HeapApplications.optimalMergeCost(new long[]{4,3,2,6})).equals(BigInteger.valueOf(29)));
        System.out.println("Heap rank / frequency sort / concatenation / exhaustive merge / overlap oracle checks passed: "+checks);
    }
}
