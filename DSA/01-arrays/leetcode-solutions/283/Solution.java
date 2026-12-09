import java.util.*;

class Solution {
    public void moveZeroes(int[] nums) { moveZeros(nums); }

    public static int moveZeros(int[] values){
        int write=0;for(int value:values)if(value!=0)values[write++]=value;int nonzero=write;
        while(write<values.length)values[write++]=0;return nonzero;
    }
}
