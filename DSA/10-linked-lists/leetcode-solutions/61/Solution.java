import java.util.*;
class Solution {
    public ListNode rotateRight(ListNode head,int k) {return h_rotateRight(head,k);}
    public static ListNode h_rotateRight(ListNode head, long amount) {
        if (amount < 0) throw new IllegalArgumentException("nonnegative rotation required");
        if (head == null || head.next == null) return head;
        ListNode tail = head; long length = 1;
        while (tail.next != null) { tail = tail.next; length++; }
        amount %= length; if (amount == 0) return head;
        tail.next = head; ListNode newTail = head;
        for (long i = 0; i < length - amount - 1; i++) newTail = newTail.next;
        ListNode result = newTail.next; newTail.next = null; return result;
    }
}
