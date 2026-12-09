import java.util.*;
class Solution {
    public ListNode removeNthFromEnd(ListNode head,int n) {return h_removeNthFromEnd(head,n);}
    public static ListNode h_removeNthFromEnd(ListNode head, int n) {
        if (n <= 0) throw new IllegalArgumentException("n must be positive");
        ListNode dummy = new ListNode(0); dummy.next = head; ListNode fast = dummy, slow = dummy;
        for (int i = 0; i < n; i++) { fast = fast.next; if (fast == null) throw new IllegalArgumentException("n exceeds length"); }
        while (fast.next != null) { fast = fast.next; slow = slow.next; }
        ListNode removed = slow.next; slow.next = removed.next; removed.next = null; return dummy.next;
    }
}
