import java.util.*;
class Solution {
    public int removeDuplicates(int[] nums) { return h_removeDuplicatesSorted(nums); }
    public static int h_removeDuplicatesSorted(int[] sorted) {
        if(sorted.length==0)return 0;
        int write=1;
        for(int read=1;read<sorted.length;read++)
            if(sorted[read]!=sorted[write-1])sorted[write++]=sorted[read];
        return write;
    }
}
