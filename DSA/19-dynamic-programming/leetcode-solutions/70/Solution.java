import java.util.*;
import java.math.BigInteger;
public final class Solution {
public int climbStairs(int n){return stairs(n).intValueExact();}

    public static BigInteger stairs(int steps){if(steps<0)throw new IllegalArgumentException("nonnegative steps");BigInteger previous=BigInteger.ONE,current=BigInteger.ONE;for(int i=0;i<steps;i++){BigInteger next=previous.add(current);previous=current;current=next;}return previous;}
}
