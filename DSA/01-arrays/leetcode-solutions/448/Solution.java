import java.util.*;

class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) { return missingInRange(nums); }

    public static List<Integer> missingInRange(int[] values){
        for(int i=0;i<values.length;i++)while(values[i]>0&&values[i]<=values.length&&values[values[i]-1]!=values[i])swap(values,i,values[i]-1);
        List<Integer> missing=new ArrayList<>();for(int i=0;i<values.length;i++)if(values[i]!=i+1)missing.add(i+1);
        return List.copyOf(missing);
    }

    private static void swap(int[] values,int a,int b){int temp=values[a];values[a]=values[b];values[b]=temp;}
}
