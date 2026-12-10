import java.util.*;
/** Generated without execution checks at user request. */
public final class Solution {
public List<Integer> grayCode(int n){List<Integer> result=new ArrayList<>();for(int value:graySequence(n))result.add(value);return result;}
    public static int binaryToGray(int value){return value^(value>>>1);}
    public static int[] graySequence(int bits){if(bits<0)throw new IllegalArgumentException("nonnegative width");if(bits>20)throw new IllegalStateException("Gray output limit20bits");int[] output=new int[1<<bits];for(int i=0;i<output.length;i++)output[i]=binaryToGray(i);return output;}
}
