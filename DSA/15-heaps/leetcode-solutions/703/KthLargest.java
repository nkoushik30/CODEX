import java.util.*;
public final class KthLargest {
private final int k;
private final PriorityQueue<Integer> best=new PriorityQueue<>();
public KthLargest(int k,int[] nums){if(k<=0)throw new IllegalArgumentException("positive k required");this.k=k;for(int value:nums)retain(value);}
private void retain(int value){if(best.size()<k)best.add(value);else if(value>best.element()){best.remove();best.add(value);}}
public int add(int val){retain(val);if(best.size()<k)throw new IllegalStateException("fewer than k observations");return best.element();}
}
