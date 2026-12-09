import java.util.*;
public final class JudgeChecks {
    private JudgeChecks() { }
    public static void main(String[] args) {Solution s=new Solution();ListNode a=new ListNode(1),b=new ListNode(1),c=new ListNode(2);a.next=c;if(s.mergeKLists(new ListNode[]{a,b})!=a||a.next!=b||b.next!=c||c.next!=null)throw new AssertionError();System.out.println("List adapter 23 interface checks passed");}
}
