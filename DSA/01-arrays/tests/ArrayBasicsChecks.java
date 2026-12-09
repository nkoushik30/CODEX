import java.math.BigInteger;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Random;

public final class ArrayBasicsChecks {
    private static int checks;
    private ArrayBasicsChecks() { }
    private static void check(boolean ok){checks++;if(!ok)throw new AssertionError("array basics "+checks);}
    private static void rejects(Runnable action){boolean rejected=false;try{action.run();}catch(IllegalArgumentException expected){rejected=true;}check(rejected);}
    public static void main(String[] args){
        Random random=new Random(992611L);
        for(int trial=0;trial<500;trial++){
            int n=random.nextInt(13);int[] values=new int[n];HashSet<Integer> distinct=new HashSet<>();
            for(int i=0;i<n;i++){values[i]=random.nextInt(11)-5;distinct.add(values[i]);}
            var frequencies=ArrayBasics.frequencies(values);check(frequencies.size()==distinct.size());
            int[] bounded=ArrayBasics.boundedFrequencies(values,-5,5);
            for(int candidate=-5;candidate<=5;candidate++){int expected=0;for(int value:values)if(value==candidate)expected++;check(frequencies.getOrDefault(candidate,0)==expected);check(bounded[candidate+5]==expected);}
            check(ArrayBasics.containsDuplicate(values)==(distinct.size()<n));
            int[] partitioned=values.clone();int boundary=ArrayBasics.partition(partitioned,v->v<0);
            for(int i=0;i<n;i++)check((partitioned[i]<0)==(i<boundary));
            int[] snapshot=values.clone();var stable=ArrayBasics.partitionCopy(values,v->v<0);
            int[] stableExpected=java.util.stream.IntStream.concat(Arrays.stream(values).filter(v->v<0),Arrays.stream(values).filter(v->v>=0)).toArray();
            check(Arrays.equals(stable.values(),stableExpected));check(stable.boundary()==Arrays.stream(values).filter(v->v<0).count());check(Arrays.equals(values,snapshot));
            int[] sorted=values.clone(),sortedPartition=partitioned.clone();Arrays.sort(sorted);Arrays.sort(sortedPartition);check(Arrays.equals(sorted,sortedPartition));
            int[] zeros=values.clone(),expectedNonzero=Arrays.stream(values).filter(v->v!=0).toArray();int kept=ArrayBasics.moveZeros(zeros);
            check(kept==expectedNonzero.length);check(Arrays.equals(Arrays.copyOf(zeros,kept),expectedNonzero));for(int i=kept;i<n;i++)check(zeros[i]==0);
            int removed=random.nextInt(11)-5;int[] compacted=values.clone();int length=ArrayBasics.compactNotEqual(compacted,removed);
            check(Arrays.equals(Arrays.copyOf(compacted,length),Arrays.stream(values).filter(v->v!=removed).toArray()));
            int[] alternating=ArrayBasics.alternateSignsStable(values),sortedAlternating=alternating.clone();Arrays.sort(sortedAlternating);check(Arrays.equals(sortedAlternating,sorted));
            int[] positives=Arrays.stream(values).filter(v->v>=0).toArray(),negatives=Arrays.stream(values).filter(v->v<0).toArray();
            check(Arrays.equals(Arrays.stream(alternating).filter(v->v>=0).toArray(),positives));check(Arrays.equals(Arrays.stream(alternating).filter(v->v<0).toArray(),negatives));
            for(int i=0;i<2*Math.min(positives.length,negatives.length);i++)check((alternating[i]>=0)==(i%2==0));
            long subarrays=0;for(int l=0;l<n;l++)for(int r=l+1;r<=n;r++)subarrays++;check(ArrayBasics.nonemptySubarrayCount(n)==subarrays);
            check(ArrayBasics.positionalSubsetCount(n).equals(BigInteger.valueOf(1L<<n)));
            int mask=random.nextInt(1<<n);int[] selected=ArrayBasics.valuesAtMask(values,mask);check(selected.length==Integer.bitCount(mask));
            for(int i=0,j=0;i<n;i++)if((mask&(1<<i))!=0)check(selected[j++]==values[i]);
            int missing=random.nextInt(n+1);int[] complete=new int[n];for(int value=0,write=0;value<=n;value++)if(value!=missing)complete[write++]=value;
            for(int i=n-1;i>0;i--){int j=random.nextInt(i+1),temp=complete[i];complete[i]=complete[j];complete[j]=temp;}
            check(ArrayBasics.missingZeroToNTrusted(complete)==missing);check(ArrayBasics.missingZeroToNChecked(complete)==missing);
        }
        check(ArrayBasics.nonemptySubarrayCount(Integer.MAX_VALUE)==2305843008139952128L);
        check(Arrays.equals(ArrayBasics.valuesAtMask(new int[]{2,2},1),ArrayBasics.valuesAtMask(new int[]{2,2},2)));
        rejects(()->ArrayBasics.missingZeroToNChecked(new int[]{1,1}));rejects(()->ArrayBasics.boundedFrequencies(new int[]{},Integer.MIN_VALUE,Integer.MAX_VALUE));
        rejects(()->ArrayBasics.boundedFrequencies(new int[]{5},0,4));rejects(()->ArrayBasics.valuesAtMask(new int[]{1},2));
        System.out.println("Array basics assertions: "+checks+"; generated cases: 500");
    }
}
