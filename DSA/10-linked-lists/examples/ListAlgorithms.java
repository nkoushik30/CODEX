import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Set;

/** Nodes are compared by identity; most transforms require trusted finite acyclic input. */
public final class ListAlgorithms {
    private ListAlgorithms() { }
    public static final class Node {
        public int value; public Node next;
        public Node(int value) { this.value = value; }
    }
    public static Node fromArray(int[] values) {
        Node dummy = new Node(0), tail = dummy;
        for (int value : values) { tail.next = new Node(value); tail = tail.next; }
        return dummy.next;
    }
    /** Diagnostic traversal rejects cycles rather than looping; its identity set costs O(n). */
    public static List<Node> nodes(Node head) {
        List<Node> result = new ArrayList<>(); Set<Node> seen = Collections.newSetFromMap(new IdentityHashMap<>());
        for (Node node = head; node != null; node = node.next) { if (!seen.add(node)) throw new IllegalArgumentException("cycle in finite traversal"); result.add(node); }
        return List.copyOf(result);
    }
    public static List<Integer> values(Node head) {
        List<Integer> result = new ArrayList<>(); for (Node node : nodes(head)) result.add(node.value); return List.copyOf(result);
    }
    public static Node reverse(Node head) {
        Node previous = null;
        while (head != null) { Node next = head.next; head.next = previous; previous = head; head = next; }
        return previous;
    }
    /** Linear recursive depth; use iterative reverse for long lists. */
    public static Node recursiveReverse(Node head) {
        if (head == null || head.next == null) return head;
        Node result = recursiveReverse(head.next); head.next.next = head; head.next = null; return result;
    }
    public static Node middleAcyclic(Node head) {
        Node slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next; fast = fast.next.next;
            if (slow == fast) throw new IllegalArgumentException("cyclic list has no finite middle");
        }
        return slow;
    }
    public static Node cycleEntry(Node head) {
        Node slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next; fast = fast.next.next;
            if (slow == fast) {
                Node fromHead = head;
                while (fromHead != slow) { fromHead = fromHead.next; slow = slow.next; }
                return slow;
            }
        }
        return null;
    }
    public static Node intersectionAcyclic(Node first, Node second) {
        Node a = first, b = second;
        while (a != b) { a = a == null ? second : a.next; b = b == null ? first : b.next; }
        return a;
    }
    /** Destructive stable merge; inputs sorted, acyclic and disjoint. */
    public static Node mergeSorted(Node first, Node second) {
        Node dummy = new Node(0), tail = dummy;
        while (first != null && second != null) {
            if (first.value <= second.value) { tail.next = first; first = first.next; }
            else { tail.next = second; second = second.next; }
            tail = tail.next;
        }
        tail.next = first == null ? second : first; return dummy.next;
    }
    private record HeapEntry(Node node, int origin) { }
    /** Stable by input-list origin for equal values; all input chains pairwise disjoint. */
    public static Node mergeKSorted(List<Node> heads) {
        PriorityQueue<HeapEntry> heap = new PriorityQueue<>(Comparator.comparingInt((HeapEntry entry) -> entry.node().value).thenComparingInt(HeapEntry::origin));
        int origin = 0; for (Node node : heads) { if (node != null) heap.add(new HeapEntry(node, origin)); origin++; }
        Node dummy = new Node(0), tail = dummy;
        while (!heap.isEmpty()) {
            HeapEntry entry = heap.remove(); Node node = entry.node(), next = node.next;
            tail.next = node; tail = node; tail.next = null;
            if (next != null) heap.add(new HeapEntry(next, entry.origin()));
        }
        return dummy.next;
    }
    /** Invalid n rejects before changing any source links; removed node is detached. */
    public static Node removeNthFromEnd(Node head, int n) {
        if (n <= 0) throw new IllegalArgumentException("n must be positive");
        Node dummy = new Node(0); dummy.next = head; Node fast = dummy, slow = dummy;
        for (int i = 0; i < n; i++) { fast = fast.next; if (fast == null) throw new IllegalArgumentException("n exceeds length"); }
        while (fast.next != null) { fast = fast.next; slow = slow.next; }
        Node removed = slow.next; slow.next = removed.next; removed.next = null; return dummy.next;
    }
    public static Node reverseKGroup(Node head, int k) {
        if (k <= 0) throw new IllegalArgumentException("positive group size required");
        if (k == 1) return head;
        Node dummy = new Node(0); dummy.next = head; Node groupPrevious = dummy;
        while (true) {
            Node kth = groupPrevious;
            for (int i = 0; i < k && kth != null; i++) kth = kth.next;
            if (kth == null) break;
            Node after = kth.next, current = groupPrevious.next, previous = after;
            while (current != after) { Node next = current.next; current.next = previous; previous = current; current = next; }
            Node oldStart = groupPrevious.next; groupPrevious.next = kth; groupPrevious = oldStart;
        }
        return dummy.next;
    }
    private static Node lowerMiddle(Node head) {
        Node slow = head, fast = head.next;
        while (fast != null && fast.next != null) { slow = slow.next; fast = fast.next.next; }
        return slow;
    }
    /** Restores every original next link on normal completion, including a mismatch. */
    public static boolean palindromeRestoring(Node head) {
        if (head == null || head.next == null) return true;
        Node firstEnd = lowerMiddle(head), second = reverse(firstEnd.next); firstEnd.next = second;
        Node a = head, b = second; boolean result = true;
        while (b != null) { if (a.value != b.value) result = false; a = a.next; b = b.next; }
        firstEnd.next = reverse(second); return result;
    }
    public static Node rotateRight(Node head, long amount) {
        if (amount < 0) throw new IllegalArgumentException("nonnegative rotation required");
        if (head == null || head.next == null) return head;
        Node tail = head; long length = 1;
        while (tail.next != null) { tail = tail.next; length++; }
        amount %= length; if (amount == 0) return head;
        tail.next = head; Node newTail = head;
        for (long i = 0; i < length - amount - 1; i++) newTail = newTail.next;
        Node result = newTail.next; newTail.next = null; return result;
    }
    public static void reorder(Node head) {
        if (head == null || head.next == null) return;
        Node middle = lowerMiddle(head), second = reverse(middle.next); middle.next = null; Node first = head;
        while (second != null) { Node firstNext = first.next, secondNext = second.next; first.next = second; second.next = firstNext; first = firstNext; second = secondNext; }
    }
    public static Node mergeSort(Node head) {
        if (head == null || head.next == null) return head;
        Node middle = lowerMiddle(head), second = middle.next; middle.next = null;
        return mergeSorted(mergeSort(head), mergeSort(second));
    }
    public static void main(String[] args) {
        Node head = fromArray(new int[]{1, 2, 3, 4, 5}); System.out.println(values(reverseKGroup(head, 2)));
        head = fromArray(new int[]{1, 2, 2, 1}); System.out.println(palindromeRestoring(head) + "/" + values(head));
        System.out.println(values(mergeSort(fromArray(new int[]{4, 1, 3, 1}))));
        head = fromArray(new int[]{1, 2, 3, 4, 5}); reorder(head); System.out.println(values(head));
    }
}
