import java.util.*;

class Solution {
    public int removeElement(int[] nums,int val) { return compactNotEqual(nums,val); }

    public static int compactNotEqual(int[] values,int removed){
        int write=0;for(int value:values)if(value!=removed)values[write++]=value;return write;
    }
}
