import java.util.*;
public final class JudgeChecks {
    private JudgeChecks() { }
    public static void main(String[] args) {Solution s=new Solution();ListNode a=new ListNode(1),b=new ListNode(2),c=new ListNode(3);a.next=b;b.next=c;s.reorderList(a);if(a.next!=c||c.next!=b||b.next!=null)throw new AssertionError();System.out.println("List adapter 143 interface checks passed");}
}
