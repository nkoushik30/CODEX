import java.util.*;

class Solution {
    public int firstMissingPositive(int[] nums) { return findMissingPositive(nums); }

    public static int findMissingPositive(int[] values){
        for(int i=0;i<values.length;i++)while(values[i]>0&&values[i]<=values.length&&values[values[i]-1]!=values[i])swap(values,i,values[i]-1);
        for(int i=0;i<values.length;i++)if(values[i]!=i+1)return i+1;
        return values.length+1;
    }

    private static void swap(int[] values,int a,int b){int temp=values[a];values[a]=values[b];values[b]=temp;}
}
