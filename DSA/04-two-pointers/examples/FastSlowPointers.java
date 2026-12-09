/** Identity-based pointer traversal; payload values may repeat. */
public final class FastSlowPointers {
    private FastSlowPointers() { }
    public static final class Node {
        public final int value; public Node next;
        public Node(int value) { this.value = value; }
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
    /** Upper middle on even length; empty returns null; a cycle rejects instead of looping. */
    public static Node middleAcyclic(Node head) {
        Node slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next; fast = fast.next.next;
            if (slow == fast) throw new IllegalArgumentException("cyclic list has no finite middle");
        }
        return slow;
    }
    public static void main(String[] args) {
        Node a = new Node(1), b = new Node(2), c = new Node(3), d = new Node(4);
        a.next = b; b.next = c; c.next = d;
        System.out.println(middleAcyclic(a).value);
        d.next = b; System.out.println(cycleEntry(a).value);
        Node self = new Node(7); self.next = self; System.out.println(cycleEntry(self).value);
    }
}
