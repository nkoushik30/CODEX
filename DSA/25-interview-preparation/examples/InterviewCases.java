import java.util.*;

/** Java17 interview case studies. No new execution checks were run. */
public final class InterviewCases {
    private InterviewCases() { }
    public record Pair(int first,int second) { }
    /** Earliest right endpoint with a prior complement; never reuses one position.
     * Targets outside the mathematical sum range of two int values
     * ([-2^32,2^32-2]) immediately have no pair; remaining subtraction fits long.
     */
    public static Optional<Pair> twoSum(int[] values,long target) {
        if(target< -4_294_967_296L||target>4_294_967_294L)return Optional.empty();
        Map<Long,Integer> first=new HashMap<>();
        for(int right=0;right<values.length;right++){
            Integer left=first.get(target-values[right]);
            if(left!=null)return Optional.of(new Pair(left,right));
            first.putIfAbsent((long)values[right],right);
        }
        return Optional.empty();
    }
    /** Access-order LRU, nonnegative capacity, integer key/value, no concurrency promise. */
    public static final class Lru {
        private final int capacity;private final LinkedHashMap<Integer,Integer> values=new LinkedHashMap<>(16,0.75f,true);
        public Lru(int capacity){if(capacity<0)throw new IllegalArgumentException("capacity");this.capacity=capacity;}
        public OptionalInt get(int key){Integer v=values.get(key);return v==null?OptionalInt.empty():OptionalInt.of(v);}
        public void put(int key,int value){if(capacity==0)return;values.put(key,value);if(values.size()>capacity){Iterator<Integer> it=values.keySet().iterator();it.next();it.remove();}}
        /** Snapshot iteration is least-recently-used to most-recently-used. */
        public Map<Integer,Integer> snapshot(){return Collections.unmodifiableMap(new LinkedHashMap<>(values));}
    }
    public static void main(String[] args){System.out.println(twoSum(new int[]{3,3},6));System.out.println(twoSum(new int[]{Integer.MAX_VALUE,Integer.MAX_VALUE},4_294_967_294L));Lru cache=new Lru(2);cache.put(1,10);cache.put(2,20);cache.get(1);cache.put(3,30);System.out.println(cache.snapshot());}
}
