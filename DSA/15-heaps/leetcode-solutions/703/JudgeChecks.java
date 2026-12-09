import java.util.*;
public final class JudgeChecks {
 private JudgeChecks() { }
 public static void main(String[] args) {KthLargest stream=new KthLargest(3,new int[]{4,5,8,2});if(stream.add(3)!=4||stream.add(5)!=5||stream.add(10)!=5||stream.add(9)!=8||stream.add(4)!=8)throw new AssertionError();System.out.println("Heap adapter 703 interface checks passed");}
}
