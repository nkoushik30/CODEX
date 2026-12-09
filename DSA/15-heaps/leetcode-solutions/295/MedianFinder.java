import java.util.*;
public final class MedianFinder {
private final Engine stream=new Engine();
public MedianFinder() { }
public void addNum(int num){stream.add(num);}
public double findMedian(){return stream.median().orElseThrow();}
private static final class Engine {
    private final PriorityQueue<Integer> lower=new PriorityQueue<>(Comparator.reverseOrder());
    private final PriorityQueue<Integer> upper=new PriorityQueue<>();
    private int size;
    public int size(){return size;}
    public void add(int value){int nextSize=Math.incrementExact(size);if(lower.isEmpty()||value<=lower.element())lower.add(value);else upper.add(value);if(lower.size()>upper.size()+1)upper.add(lower.remove());else if(lower.size()<upper.size())lower.add(upper.remove());size=nextSize;}
    public OptionalDouble median(){if(size==0)return OptionalDouble.empty();return OptionalDouble.of(lower.size()==upper.size()?((long)lower.element()+upper.element())/2.0:lower.element());}
    public boolean valid(){return size==lower.size()+upper.size()&&lower.size()>=upper.size()&&lower.size()<=upper.size()+1&&(upper.isEmpty()||lower.element()<=upper.element());}
}

}
