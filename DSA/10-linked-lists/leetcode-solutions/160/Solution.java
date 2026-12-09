import java.util.*;
class Solution {
    public ListNode getIntersectionNode(ListNode headA,ListNode headB) {return h_intersectionAcyclic(headA,headB);}
    public static ListNode h_intersectionAcyclic(ListNode first, ListNode second) {
        ListNode a = first, b = second;
        while (a != b) { a = a == null ? second : a.next; b = b == null ? first : b.next; }
        return a;
    }
}
