import java.util.*;
public final class JudgeChecks {
    private JudgeChecks() { }
    public static void main(String[] args) {Solution s=new Solution();ListNode a=new ListNode(1),b=new ListNode(2);a.next=b;if(s.isPalindrome(a)||a.next!=b||b.next!=null)throw new AssertionError();b.val=1;if(!s.isPalindrome(a)||a.next!=b)throw new AssertionError();System.out.println("List adapter 234 interface checks passed");}
}
