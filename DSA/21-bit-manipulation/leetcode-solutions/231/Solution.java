import java.util.*;
/** Generated without execution checks at user request. */
public final class Solution {
public boolean isPowerOfTwo(int n){return powerOfTwo(n);}
    public static boolean powerOfTwo(int value){return value>0&&(value&(value-1))==0;}
}
