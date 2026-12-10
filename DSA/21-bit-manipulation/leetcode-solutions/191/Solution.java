import java.util.*;
/** Generated without execution checks at user request. */
public final class Solution {
public int hammingWeight(int n){return countOnes(n);}
    public static int countOnes(int value){int count=0;while(value!=0){value&=value-1;count++;}return count;}
}
