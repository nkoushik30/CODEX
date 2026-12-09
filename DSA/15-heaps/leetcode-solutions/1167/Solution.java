import java.util.*;
public final class Solution {
public int connectSticks(int[] sticks){return Math.toIntExact(optimalMergeCost(Arrays.stream(sticks).asLongStream().toArray()));}
    public static long optimalMergeCost(long[] lengths){
        PriorityQueue<Long> heap=new PriorityQueue<>();for(long length:lengths){if(length<0)throw new IllegalArgumentException("negative length");heap.add(length);}long cost=0;
        while(heap.size()>1){long combined=Math.addExact(heap.remove(),heap.remove());cost=Math.addExact(cost,combined);heap.add(combined);}return cost;
    }
}
