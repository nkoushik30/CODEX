import java.util.*;

class Solution {
    public void nextPermutation(int[] nums) { advancePermutation(nums); }

    public static boolean advancePermutation(int[] values){
        int pivot=values.length-2;while(pivot>=0&&values[pivot]>=values[pivot+1])pivot--;
        if(pivot>=0){int successor=values.length-1;while(values[successor]<=values[pivot])successor--;swap(values,pivot,successor);}
        for(int l=pivot+1,r=values.length-1;l<r;l++,r--)swap(values,l,r);
        return pivot>=0;
    }

    private static void swap(int[] values,int a,int b){int temp=values[a];values[a]=values[b];values[b]=temp;}
}
