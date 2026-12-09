import java.util.*;
class Solution {
    public void reorderList(ListNode head) {h_reorder(head);}
    public static ListNode h_reverse(ListNode head) {
        ListNode previous = null;
        while (head != null) { ListNode next = head.next; head.next = previous; previous = head; head = next; }
        return previous;
    }
    private static ListNode h_lowerMiddle(ListNode head) {
        ListNode slow = head, fast = head.next;
        while (fast != null && fast.next != null) { slow = slow.next; fast = fast.next.next; }
        return slow;
    }
    public static void h_reorder(ListNode head) {
        if (head == null || head.next == null) return;
        ListNode middle = h_lowerMiddle(head), second = h_reverse(middle.next); middle.next = null; ListNode first = head;
        while (second != null) { ListNode firstNext = first.next, secondNext = second.next; first.next = second; second.next = firstNext; first = firstNext; second = secondNext; }
    }
}
