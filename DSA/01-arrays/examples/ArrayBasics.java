import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.IntPredicate;

/** Array contracts, counts, membership and stable/unstable rearrangements. */
public final class ArrayBasics {
    private ArrayBasics() { }
    public static Map<Integer,Integer> frequencies(int[] values){
        Map<Integer,Integer> counts=new HashMap<>();for(int value:values)counts.merge(value,1,Integer::sum);return Map.copyOf(counts);
    }
    /** Use only when allocating max-min+1 counters fits the memory budget. */
    public static int[] boundedFrequencies(int[] values,int min,int max){
        long width=(long)max-min+1;
        if(width<=0||width>Integer.MAX_VALUE)throw new IllegalArgumentException("unsupported range width");
        int[] counts=new int[(int)width];
        for(int value:values){if(value<min||value>max)throw new IllegalArgumentException("value outside range");counts[(int)((long)value-min)]++;}
        return counts;
    }
    public static boolean containsDuplicate(int[] values){
        Set<Integer> seen=new HashSet<>();for(int value:values)if(!seen.add(value))return true;return false;
    }
    /** Caller guarantees distinctness; range is checked, duplicates are not. Input is preserved. */
    public static int missingZeroToNTrusted(int[] values){
        int answer=values.length;
        for(int i=0;i<values.length;i++){
            if(values[i]<0||values[i]>values.length)throw new IllegalArgumentException("requires 0..n");answer^=i^values[i];
        }
        return answer;
    }
    public static int missingZeroToNChecked(int[] values){
        boolean[] seen=new boolean[Math.addExact(values.length,1)];
        for(int value:values){if(value<0||value>values.length||seen[value])throw new IllegalArgumentException("requires distinct 0..n values");seen[value]=true;}
        return missingZeroToNTrusted(values);
    }
    public static long nonemptySubarrayCount(int length){
        if(length<0)throw new IllegalArgumentException();return (long)length*(length+1L)/2;
    }
    public static BigInteger positionalSubsetCount(int length){
        if(length<0)throw new IllegalArgumentException();return BigInteger.ONE.shiftLeft(length);
    }
    /** Select positions in increasing index order; equal values can come from different masks. */
    public static int[] valuesAtMask(int[] values,long mask){
        if(values.length>62||mask<0||mask>=(1L<<values.length))throw new IllegalArgumentException("supports nonnegative masks through 62 positions");
        int[] result=new int[Long.bitCount(mask)];int write=0;
        for(int i=0;i<values.length;i++)if((mask&(1L<<i))!=0)result[write++]=values[i];return result;
    }
    /** Predicate must be pure/deterministic and defined for every input value. */
    public static int partition(int[] values,IntPredicate goesLeft){
        java.util.Objects.requireNonNull(goesLeft);int left=0,right=values.length-1;
        while(left<=right){if(goesLeft.test(values[left]))left++;else{int temp=values[left];values[left]=values[right];values[right--]=temp;}}
        return left;
    }
    public record PartitionResult(int[] values,int boundary) { }
    /** Stable copied partition; pure predicate is evaluated twice per input value. */
    public static PartitionResult partitionCopy(int[] values,IntPredicate goesLeft){
        java.util.Objects.requireNonNull(goesLeft);int[] result=new int[values.length];int write=0;
        for(int value:values)if(goesLeft.test(value))result[write++]=value;int boundary=write;
        for(int value:values)if(!goesLeft.test(value))result[write++]=value;return new PartitionResult(result,boundary);
    }
    /** Stable nonzero prefix; remaining physical slots are set to zero. */
    public static int moveZeros(int[] values){
        int write=0;for(int value:values)if(value!=0)values[write++]=value;int nonzero=write;
        while(write<values.length)values[write++]=0;return nonzero;
    }
    /** Retained prefix is meaningful; suffix is deliberately unspecified. */
    public static int compactNotEqual(int[] values,int removed){
        int write=0;for(int value:values)if(value!=removed)values[write++]=value;return write;
    }
    /** Starts nonnegative when both groups exist, alternates while possible, then appends excess stably. */
    public static int[] alternateSignsStable(int[] values){
        List<Integer> nonnegative=new ArrayList<>(),negative=new ArrayList<>();
        for(int value:values)if(value>=0)nonnegative.add(value);else negative.add(value);
        int[] out=new int[values.length];int p=0,q=0,write=0;
        while(p<nonnegative.size()&&q<negative.size()){out[write++]=nonnegative.get(p++);out[write++]=negative.get(q++);}
        while(p<nonnegative.size())out[write++]=nonnegative.get(p++);while(q<negative.size())out[write++]=negative.get(q++);return out;
    }
    public static void main(String[] args){
        int[] values={3,-1,2,-5,-2,4};System.out.println(frequencies(values));System.out.println(Arrays.toString(alternateSignsStable(values)));
        int[] zeroes={0,1,0,3,12};moveZeros(zeroes);System.out.println(Arrays.toString(zeroes));
        System.out.println(missingZeroToNChecked(new int[]{3,0,1}));System.out.println(nonemptySubarrayCount(4));
    }
}
