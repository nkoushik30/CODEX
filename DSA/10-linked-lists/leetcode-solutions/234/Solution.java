import java.util.*;
class Solution {
    public boolean isPalindrome(ListNode head) {return h_palindromeRestoring(head);}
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
    public static boolean h_palindromeRestoring(ListNode head) {
        if (head == null || head.next == null) return true;
        ListNode firstEnd = h_lowerMiddle(head), second = h_reverse(firstEnd.next); firstEnd.next = second;
        ListNode a = head, b = second; boolean result = true;
        while (b != null) { if (a.val != b.val) result = false; a = a.next; b = b.next; }
        firstEnd.next = h_reverse(second); return result;
    }
}
