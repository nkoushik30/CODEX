import java.util.*;

class Solution {
    public int majorityElement(int[] nums) { return majority(nums).orElseThrow(() -> new IllegalArgumentException("no majority")); }

    public static OptionalInt majority(int[] values){
        int candidate=0,balance=0;
        for(int value:values){if(balance==0)candidate=value;balance+=value==candidate?1:-1;}
        int count=0;for(int value:values)if(value==candidate)count++;
        return count>values.length/2?OptionalInt.of(candidate):OptionalInt.empty();
    }
}
