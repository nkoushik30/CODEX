import java.util.*;

class Solution {
    public int missingNumber(int[] nums) { return missingZeroToNTrusted(nums); }

    public static int missingZeroToNTrusted(int[] values){
        int answer=values.length;
        for(int i=0;i<values.length;i++){
            if(values[i]<0||values[i]>values.length)throw new IllegalArgumentException("requires 0..n");answer^=i^values[i];
        }
        return answer;
    }
}
