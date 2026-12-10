import java.util.*;
/** Generated without execution checks at user request. */
public final class Solution {
public int reverseBits(int n){return reverseWord(n);}
    public static int reverseWord(int value){int answer=0;for(int i=0;i<32;i++){answer=(answer<<1)|(value&1);value>>>=1;}return answer;}
}
