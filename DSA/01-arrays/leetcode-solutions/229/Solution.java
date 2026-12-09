import java.util.*;

class Solution {
    public List<Integer> majorityElement(int[] nums) { return frequentOverNByK(nums,3); }

    public static List<Integer> frequentOverNByK(int[] values,int k){
        if(k<2)throw new IllegalArgumentException();Map<Integer,Integer> candidates=new HashMap<>();
        for(int value:values){
            if(candidates.containsKey(value))candidates.put(value,candidates.get(value)+1);
            else if(candidates.size()<k-1)candidates.put(value,1);
            else {
                var iterator=candidates.entrySet().iterator();
                while(iterator.hasNext()){var entry=iterator.next();if(entry.getValue()==1)iterator.remove();else entry.setValue(entry.getValue()-1);}
            }
        }
        candidates.replaceAll((value,count)->0);
        for(int value:values)if(candidates.containsKey(value))candidates.put(value,candidates.get(value)+1);
        List<Integer> result=new ArrayList<>();for(var entry:candidates.entrySet())if(entry.getValue()>values.length/k)result.add(entry.getKey());
        result.sort(Integer::compare);return List.copyOf(result);
    }
}
