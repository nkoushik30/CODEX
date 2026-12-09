import java.util.*;
class Solution {
    public ListNode mergeKLists(ListNode[] lists) {return h_mergeKSorted(Arrays.asList(lists));}
    private record HeapEntry(ListNode node,int origin) { }
    public static ListNode h_mergeKSorted(List<ListNode> heads) {
        PriorityQueue<HeapEntry> heap = new PriorityQueue<>(Comparator.comparingInt((HeapEntry entry) -> entry.node().val).thenComparingInt(HeapEntry::origin));
        int origin = 0; for (ListNode node : heads) { if (node != null) heap.add(new HeapEntry(node, origin)); origin++; }
        ListNode dummy = new ListNode(0), tail = dummy;
        while (!heap.isEmpty()) {
            HeapEntry entry = heap.remove(); ListNode node = entry.node(), next = node.next;
            tail.next = node; tail = node; tail.next = null;
            if (next != null) heap.add(new HeapEntry(next, entry.origin()));
        }
        return dummy.next;
    }
}
