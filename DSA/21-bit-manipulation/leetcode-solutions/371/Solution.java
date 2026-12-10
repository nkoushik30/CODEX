import java.util.*;
/** Generated without execution checks at user request. */
public final class Solution {
public int getSum(int a,int b){return addWrap(a,b);}
    public static int addWrap(int a,int b){while(b!=0){int carry=(a&b)<<1;a^=b;b=carry;}return a;}
}
