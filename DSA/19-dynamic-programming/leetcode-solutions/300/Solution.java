import java.util.*;
import java.math.BigInteger;
public final class Solution {
public int lengthOfLIS(int[] nums){return lisPatience(nums).length();}
    public record Subsequence(List<Integer> indices,List<Integer> values){public Subsequence {indices=List.copyOf(indices);values=List.copyOf(values);if(indices.size()!=values.size())throw new IllegalArgumentException("matching witness sizes");}public int length(){return indices.size();}}
    public static Subsequence lisPatience(int[] values){return patience(values,false);}
    private static Subsequence patience(int[] values,boolean descending){int n=values.length,used=0;int[] tails=new int[n],tailIndex=new int[n],parent=new int[n];Arrays.fill(parent,-1);for(int i=0;i<n;i++){int lo=0,hi=used;while(lo<hi){int mid=lo+(hi-lo)/2;boolean replace=descending?tails[mid]<=values[i]:tails[mid]>=values[i];if(replace)hi=mid;else lo=mid+1;}if(lo<used&&tails[lo]==values[i])continue;parent[i]=lo==0?-1:tailIndex[lo-1];tails[lo]=values[i];tailIndex[lo]=i;if(lo==used)used++;}return witness(values,parent,used==0?-1:tailIndex[used-1]);}
    private static Subsequence witness(int[] values,int[] parent,int end){List<Integer> indices=new ArrayList<>();for(int at=end;at>=0;at=parent[at])indices.add(at);Collections.reverse(indices);List<Integer> result=new ArrayList<>();for(int at:indices)result.add(values[at]);return new Subsequence(indices,result);}
}
