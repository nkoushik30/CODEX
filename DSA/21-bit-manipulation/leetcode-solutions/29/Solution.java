import java.util.*;
/** Generated without execution checks at user request. */
public final class Solution {
public int divide(int a,int b){return divideClamped(a,b);}
    public static int divideChecked(int dividend,int divisor){if(divisor==0)throw new ArithmeticException("division by zero");long a=Math.abs((long)dividend),b=Math.abs((long)divisor),quotient=0;for(int bit=31;bit>=0;bit--)if(a>=(b<<bit)){a-=b<<bit;quotient|=1L<<bit;}if((dividend<0)^(divisor<0))quotient=-quotient;if(quotient<Integer.MIN_VALUE||quotient>Integer.MAX_VALUE)throw new ArithmeticException("quotient overflow");return (int)quotient;}
    public static int divideClamped(int dividend,int divisor){return dividend==Integer.MIN_VALUE&&divisor==-1?Integer.MAX_VALUE:divideChecked(dividend,divisor);}
}
