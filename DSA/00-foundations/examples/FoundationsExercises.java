import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/** Runnable answers for operation-accounting, parser and contract-change exercises. */
public final class FoundationsExercises {
    private FoundationsExercises() { }
    public static long fixedIncrementCopies(int count,int increment){
        if(count<0||increment<=0)throw new IllegalArgumentException();
        if(count==0)return 0;long growths=(count-1L)/increment;
        return increment*growths*(growths+1)/2;
    }
    public static long simulateFixedIncrement(int count,int increment){
        if(count<0||increment<=0)throw new IllegalArgumentException();
        long capacity=0,copies=0;
        for(int size=0;size<count;size++)if(size==capacity){copies+=capacity;capacity+=increment;}
        return copies;
    }
    public static long doublingCopies(int count){
        if(count<0)throw new IllegalArgumentException();FoundationsLab.DynamicIntArray array=new FoundationsLab.DynamicIntArray();
        for(int i=0;i<count;i++)array.append(i);return array.copiedElements();
    }
    public static long sumInput(String text) throws IOException {
        FastIO.Reader reader=new FastIO.Reader(new ByteArrayInputStream(text.getBytes(StandardCharsets.US_ASCII)));
        int count=reader.nextInt();if(count<0)throw new IllegalArgumentException();
        long sum=0;for(int i=0;i<count;i++)sum=Math.addExact(sum,reader.nextLong());return sum;
    }
    public record IntPair(int first,int second) { }
    /** Distinct unordered value pairs; an equal-valued pair needs two occurrences. */
    public static List<IntPair> allValuePairs(int[] values,int target){
        Set<Integer> seen=new HashSet<>();Set<IntPair> pairs=new HashSet<>();
        for(int value:values){
            long other=(long)target-value;
            if(other>=Integer.MIN_VALUE&&other<=Integer.MAX_VALUE&&seen.contains((int)other))
                pairs.add(new IntPair(Math.min(value,(int)other),Math.max(value,(int)other)));
            seen.add(value);
        }
        List<IntPair> result=new ArrayList<>(pairs);
        result.sort(Comparator.comparingInt(IntPair::first).thenComparingInt(IntPair::second));return List.copyOf(result);
    }
    public static void main(String[] args) throws IOException {
        System.out.println("fixed9="+fixedIncrementCopies(9,1)+", doubling9="+doublingCopies(9));
        System.out.println(sumInput("3 +0 -0 7"));
        System.out.println(allValuePairs(new int[]{3,3,2,4,4,2},6));
    }
}
