import java.util.*;
class Solution {
    public Node flatten(Node head) {return h_flatten(head);}
    public static Node h_flatten(Node head) {
        if (head == null) return null;
        Deque<Node> pending = new ArrayDeque<>(); pending.push(head); Node previous = null;
        while (!pending.isEmpty()) {
            Node node = pending.pop();
            if (node.next != null) pending.push(node.next);
            if (node.child != null) pending.push(node.child);
            node.child = null; node.prev = previous; if (previous != null) previous.next = node; previous = node;
        }
        previous.next = null; head.prev = null; return head;
    }
}
