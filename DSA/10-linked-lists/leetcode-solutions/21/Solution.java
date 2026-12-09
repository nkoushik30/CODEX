import java.util.*;
class Solution {
    public ListNode mergeTwoLists(ListNode list1,ListNode list2) {return h_mergeSorted(list1,list2);}
    public static ListNode h_mergeSorted(ListNode first, ListNode second) {
        ListNode dummy = new ListNode(0), tail = dummy;
        while (first != null && second != null) {
            if (first.val <= second.val) { tail.next = first; first = first.next; }
            else { tail.next = second; second = second.next; }
            tail = tail.next;
        }
        tail.next = first == null ? second : first; return dummy.next;
    }
}
