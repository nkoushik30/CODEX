import java.util.*;
class Solution {
    public boolean hasCycle(ListNode head) { return h_cycleEntry(head)!=null; }
    public static ListNode h_cycleEntry(ListNode head) {
        ListNode slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next; fast = fast.next.next;
            if (slow == fast) {
                ListNode fromHead = head;
                while (fromHead != slow) { fromHead = fromHead.next; slow = slow.next; }
                return slow;
            }
        }
        return null;
    }
}
