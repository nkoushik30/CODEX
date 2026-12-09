import java.util.*;
class Solution {
    public Node copyRandomList(Node head) {return h_copyWithMap(head);}
    public static Node h_copyWithMap(Node head) {
        Map<Node,Node> copies = new IdentityHashMap<>();
        for (Node node = head; node != null; node = node.next) copies.put(node, new Node(node.val));
        for (Node node = head; node != null; node = node.next) {
            if (node.random != null && !copies.containsKey(node.random)) throw new IllegalArgumentException("external random reference");
            Node copy = copies.get(node); copy.next = copies.get(node.next); copy.random = copies.get(node.random);
        }
        return copies.get(head);
    }
}
