import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/** Strict monotone subsequences; full int domain, no negation trick or source mutation. */
public final class DpSequences {
    private DpSequences() { }
    public static final int MAX_QUADRATIC_N=5000;
    public record Subsequence(List<Integer> indices,List<Integer> values){public Subsequence {indices=List.copyOf(indices);values=List.copyOf(values);if(indices.size()!=values.size())throw new IllegalArgumentException("matching witness sizes");}public int length(){return indices.size();}}
    public record LisCount(int length,BigInteger ways) { }
    private static void quadraticLimit(int n){if(n>MAX_QUADRATIC_N)throw new IllegalStateException("quadratic DP length limit exceeded");}
    private static Subsequence witness(int[] values,int[] parent,int end){List<Integer> indices=new ArrayList<>();for(int at=end;at>=0;at=parent[at])indices.add(at);Collections.reverse(indices);List<Integer> result=new ArrayList<>();for(int at:indices)result.add(values[at]);return new Subsequence(indices,result);}
    public static Subsequence lisQuadratic(int[] values){return quadratic(values,false);}
    public static Subsequence ldsQuadratic(int[] values){return quadratic(values,true);}
    private static Subsequence quadratic(int[] values,boolean descending){quadraticLimit(values.length);int[] length=new int[values.length],parent=new int[values.length];Arrays.fill(length,1);Arrays.fill(parent,-1);int end=-1;for(int i=0;i<values.length;i++){for(int j=0;j<i;j++)if((descending?values[j]>values[i]:values[j]<values[i])&&length[j]+1>length[i]){length[i]=length[j]+1;parent[i]=j;}if(end<0||length[i]>length[end])end=i;}return witness(values,parent,end);}
    public static Subsequence lisPatience(int[] values){return patience(values,false);}
    public static Subsequence ldsPatience(int[] values){return patience(values,true);}
    private static Subsequence patience(int[] values,boolean descending){int n=values.length,used=0;int[] tails=new int[n],tailIndex=new int[n],parent=new int[n];Arrays.fill(parent,-1);for(int i=0;i<n;i++){int lo=0,hi=used;while(lo<hi){int mid=lo+(hi-lo)/2;boolean replace=descending?tails[mid]<=values[i]:tails[mid]>=values[i];if(replace)hi=mid;else lo=mid+1;}if(lo<used&&tails[lo]==values[i])continue;parent[i]=lo==0?-1:tailIndex[lo-1];tails[lo]=values[i];tailIndex[lo]=i;if(lo==used)used++;}return witness(values,parent,used==0?-1:tailIndex[used-1]);}
    /** Indexed LIS choices, exact count; empty input has one empty optimum of length0. */
    public static LisCount countLis(int[] values){quadraticLimit(values.length);if(values.length==0)return new LisCount(0,BigInteger.ONE);int[] length=new int[values.length];BigInteger[] count=new BigInteger[values.length];Arrays.fill(length,1);Arrays.fill(count,BigInteger.ONE);int best=0;for(int i=0;i<values.length;i++){for(int j=0;j<i;j++)if(values[j]<values[i]){int candidate=length[j]+1;if(candidate>length[i]){length[i]=candidate;count[i]=count[j];}else if(candidate==length[i])count[i]=count[i].add(count[j]);}best=Math.max(best,length[i]);}BigInteger ways=BigInteger.ZERO;for(int i=0;i<values.length;i++)if(length[i]==best)ways=ways.add(count[i]);return new LisCount(best,ways);}
    public static void main(String[] args){int[] values={10,9,2,5,3,7,101,18};System.out.println(lisQuadratic(values));System.out.println(lisPatience(values));System.out.println(ldsPatience(values));System.out.println(countLis(new int[]{1,3,5,4,7}));}
}
