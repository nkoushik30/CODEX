import java.util.*;
public final class JudgeChecks {
    private JudgeChecks() { }
    public static void main(String[] args) { Solution s=new Solution(); ListNode a=new ListNode(1),b=new ListNode(1);a.next=b;b.next=b;if(s.detectCycle(a)!=b || s.detectCycle(null)!=null)throw new AssertionError(); System.out.println("Pointer adapter 142 interface checks passed"); }
}
