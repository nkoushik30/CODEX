import java.util.*;
public final class JudgeChecks {
    private JudgeChecks() { }
    public static void main(String[] args) {Solution s=new Solution();ListNode a=new ListNode(1),b=new ListNode(1),shared=new ListNode(7);a.next=shared;b.next=shared;if(s.getIntersectionNode(a,b)!=shared||s.getIntersectionNode(new ListNode(7),shared)!=null)throw new AssertionError();System.out.println("List adapter 160 interface checks passed");}
}
