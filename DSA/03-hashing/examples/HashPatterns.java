import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public final class HashPatterns {
    private HashPatterns() { }
    public static int[] twoSum(int[] values,int target) {
        Map<Integer,Integer> firstIndex=new HashMap<>();
        for(int i=0;i<values.length;i++) {
            long need=(long)target-values[i];
            if(need>=Integer.MIN_VALUE&&need<=Integer.MAX_VALUE&&firstIndex.containsKey((int)need))
                return new int[]{firstIndex.get((int)need),i};
            firstIndex.putIfAbsent(values[i],i);
        }
        return new int[0];
    }
    public static int longestConsecutive(int[] values) {
        Set<Integer> set=new HashSet<>(); for(int v:values)set.add(v);
        int best=0;
        for(int v:set) {
            if(v!=Integer.MIN_VALUE&&set.contains(v-1)) continue;
            int length=1, x=v;
            while(x!=Integer.MAX_VALUE&&set.contains(x+1)){x++;length++;}
            best=Math.max(best,length);
        }
        return best;
    }
    public static void main(String[] args) {
        if(twoSum(new int[]{3,3},6)[0]!=0)throw new AssertionError();
        if(longestConsecutive(new int[]{100,4,200,1,3,2})!=4)throw new AssertionError();
        if(longestConsecutive(new int[]{Integer.MIN_VALUE,Integer.MIN_VALUE+1})!=2)throw new AssertionError();
        System.out.println("HashPatterns checks passed");
    }
}
