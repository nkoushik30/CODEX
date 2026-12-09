import java.util.*;
public final class JudgeChecks {
    private JudgeChecks() { }
    public static void main(String[] args) { Solution s=new Solution(); ListNode a=new ListNode(1),b=new ListNode(2);a.next=b;if(s.middleNode(a)!=b || s.middleNode(null)!=null)throw new AssertionError(); System.out.println("Pointer adapter 876 interface checks passed"); }
}
