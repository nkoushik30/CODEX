import java.util.*;
class Solution {
    public ListNode reverseKGroup(ListNode head,int k) {return h_reverseKGroup(head,k);}
    public static ListNode h_reverseKGroup(ListNode head, int k) {
        if (k <= 0) throw new IllegalArgumentException("positive group size required");
        if (k == 1) return head;
        ListNode dummy = new ListNode(0); dummy.next = head; ListNode groupPrevious = dummy;
        while (true) {
            ListNode kth = groupPrevious;
            for (int i = 0; i < k && kth != null; i++) kth = kth.next;
            if (kth == null) break;
            ListNode after = kth.next, current = groupPrevious.next, previous = after;
            while (current != after) { ListNode next = current.next; current.next = previous; previous = current; current = next; }
            ListNode oldStart = groupPrevious.next; groupPrevious.next = kth; groupPrevious = oldStart;
        }
        return dummy.next;
    }
}
