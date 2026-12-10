import java.util.*;
import java.math.BigInteger;
public final class Solution {
public int fib(int n){return fibonacciRolling(n).intValueExact();}

    public static BigInteger fibonacciRolling(int n){if(n<0)throw new IllegalArgumentException("nonnegative n");BigInteger a=BigInteger.ZERO,b=BigInteger.ONE;for(int i=0;i<n;i++){BigInteger next=a.add(b);a=b;b=next;}return a;}
}
