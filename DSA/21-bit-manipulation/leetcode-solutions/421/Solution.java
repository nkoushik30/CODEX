import java.util.*;
/** Generated without execution checks at user request. */
public final class Solution {
public int findMaximumXOR(int[] nums){for(int value:nums)if(value<0)throw new IllegalArgumentException("nonnegative practice input");return Math.toIntExact(maximumXorByPrefixes(nums).orElse(0));}
    public static OptionalLong maximumXorByPrefixes(int[] values){if(values.length<2)return OptionalLong.empty();int mask=0,answer=0;for(int bit=31;bit>=0;bit--){mask|=1<<bit;Set<Integer> prefixes=new HashSet<>();for(int value:values)prefixes.add(value&mask);int candidate=answer|(1<<bit);for(int prefix:prefixes)if(prefixes.contains(prefix^candidate)){answer=candidate;break;}}return OptionalLong.of(Integer.toUnsignedLong(answer));}
}
