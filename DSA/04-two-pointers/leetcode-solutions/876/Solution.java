import java.util.*;
class Solution {
    public ListNode middleNode(ListNode head) { return h_middleAcyclic(head); }
    public static ListNode h_middleAcyclic(ListNode head) {
        ListNode slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next; fast = fast.next.next;
            if (slow == fast) throw new IllegalArgumentException("cyclic list has no finite middle");
        }
        return slow;
    }
}
