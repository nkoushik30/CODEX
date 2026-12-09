import java.util.*;
public final class JudgeChecks {
    private JudgeChecks() { }
    public static void main(String[] args) { Solution s=new Solution(); ListNode a=new ListNode(1),b=new ListNode(1);a.next=b;if(s.hasCycle(a))throw new AssertionError();b.next=a;if(!s.hasCycle(a))throw new AssertionError(); System.out.println("Pointer adapter 141 interface checks passed"); }
}
