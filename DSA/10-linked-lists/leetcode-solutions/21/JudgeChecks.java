import java.util.*;
public final class JudgeChecks {
    private JudgeChecks() { }
    public static void main(String[] args) {Solution s=new Solution();ListNode a=new ListNode(1),b=new ListNode(1);if(s.mergeTwoLists(a,b)!=a||a.next!=b||b.next!=null)throw new AssertionError();System.out.println("List adapter 21 interface checks passed");}
}
