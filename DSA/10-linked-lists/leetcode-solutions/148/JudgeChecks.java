import java.util.*;
public final class JudgeChecks {
    private JudgeChecks() { }
    public static void main(String[] args) {Solution s=new Solution();ListNode a=new ListNode(2),b=new ListNode(1),c=new ListNode(2);a.next=b;b.next=c;if(s.sortList(a)!=b||b.next!=a||a.next!=c||c.next!=null)throw new AssertionError();System.out.println("List adapter 148 interface checks passed");}
}
