import java.util.*;
class Solution {
    public ListNode sortList(ListNode head) {return h_mergeSort(head);}
    private static ListNode h_lowerMiddle(ListNode head) {
        ListNode slow = head, fast = head.next;
        while (fast != null && fast.next != null) { slow = slow.next; fast = fast.next.next; }
        return slow;
    }
    public static ListNode h_mergeSorted(ListNode first, ListNode second) {
        ListNode dummy = new ListNode(0), tail = dummy;
        while (first != null && second != null) {
            if (first.val <= second.val) { tail.next = first; first = first.next; }
            else { tail.next = second; second = second.next; }
            tail = tail.next;
        }
        tail.next = first == null ? second : first; return dummy.next;
    }
    public static ListNode h_mergeSort(ListNode head) {
        if (head == null || head.next == null) return head;
        ListNode middle = h_lowerMiddle(head), second = middle.next; middle.next = null;
        return h_mergeSorted(h_mergeSort(head), h_mergeSort(second));
    }
}
