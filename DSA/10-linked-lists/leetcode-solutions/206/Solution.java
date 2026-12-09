import java.util.*;
class Solution {
    public ListNode reverseList(ListNode head) {return h_reverse(head);}
    public static ListNode h_reverse(ListNode head) {
        ListNode previous = null;
        while (head != null) { ListNode next = head.next; head.next = previous; previous = head; head = next; }
        return previous;
    }
}
