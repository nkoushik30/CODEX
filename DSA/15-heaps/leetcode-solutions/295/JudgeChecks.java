import java.util.*;
public final class JudgeChecks {
 private JudgeChecks() { }
 public static void main(String[] args) {MedianFinder m=new MedianFinder();m.addNum(Integer.MAX_VALUE);m.addNum(Integer.MAX_VALUE);if(m.findMedian()!=Integer.MAX_VALUE)throw new AssertionError();m.addNum(Integer.MIN_VALUE);if(m.findMedian()!=Integer.MAX_VALUE)throw new AssertionError();System.out.println("Heap adapter 295 interface checks passed");}
}
