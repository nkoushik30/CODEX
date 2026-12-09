import java.util.*;
public final class JudgeChecks {
    private JudgeChecks() { }
    public static void main(String[] args) {Solution s=new Solution();ListNode a=new ListNode(1),b=new ListNode(2),c=new ListNode(3);a.next=b;b.next=c;if(s.reverseKGroup(a,2)!=b||b.next!=a||a.next!=c||c.next!=null)throw new AssertionError();System.out.println("List adapter 25 interface checks passed");}
}
