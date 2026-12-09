import java.util.ArrayDeque;
import java.util.Deque;
import java.util.IdentityHashMap;
import java.util.Map;

/** Identity-preserving topology operations over explicit node models. */
public final class ListCopies {
    private ListCopies() { }
    public static final class RandomNode {
        public int value; public RandomNode next, random;
        public RandomNode(int value) { this.value = value; }
    }
    /** Finite next-chain; nonnull random references must belong to that chain. Original is unchanged. */
    public static RandomNode copyWithMap(RandomNode head) {
        Map<RandomNode,RandomNode> copies = new IdentityHashMap<>();
        for (RandomNode node = head; node != null; node = node.next) copies.put(node, new RandomNode(node.value));
        for (RandomNode node = head; node != null; node = node.next) {
            if (node.random != null && !copies.containsKey(node.random)) throw new IllegalArgumentException("external random reference");
            RandomNode copy = copies.get(node); copy.next = copies.get(node.next); copy.random = copies.get(node.random);
        }
        return copies.get(head);
    }
    /** Trusted finite/domain-valid input; temporarily interleaves nodes and restores normal-completion source. */
    public static RandomNode copyInterleaved(RandomNode head) {
        if (head == null) return null;
        for (RandomNode node = head; node != null;) { RandomNode next = node.next, copy = new RandomNode(node.value); node.next = copy; copy.next = next; node = next; }
        for (RandomNode node = head; node != null; node = node.next.next) node.next.random = node.random == null ? null : node.random.next;
        RandomNode result = head.next;
        for (RandomNode node = head; node != null;) {
            RandomNode copy = node.next, next = copy.next; node.next = next; copy.next = next == null ? null : next.next; node = next;
        }
        return result;
    }
    public static final class MultiNode {
        public int value; public MultiNode previous, next, child;
        public MultiNode(int value) { this.value = value; }
    }
    /** Trusted unique acyclic next/child graph; depth-first child-before-next flatten, destructive. */
    public static MultiNode flatten(MultiNode head) {
        if (head == null) return null;
        Deque<MultiNode> pending = new ArrayDeque<>(); pending.push(head); MultiNode previous = null;
        while (!pending.isEmpty()) {
            MultiNode node = pending.pop();
            if (node.next != null) pending.push(node.next);
            if (node.child != null) pending.push(node.child);
            node.child = null; node.previous = previous; if (previous != null) previous.next = node; previous = node;
        }
        previous.next = null; head.previous = null; return head;
    }
    public static void main(String[] args) {
        RandomNode a = new RandomNode(7), b = new RandomNode(7); a.next = b; a.random = b; b.random = a;
        RandomNode copy = copyInterleaved(a); System.out.println((copy != a) + "/" + (copy.random == copy.next) + "/" + (a.next == b));
        MultiNode first = new MultiNode(1), second = new MultiNode(2), child = new MultiNode(3); first.next = second; second.previous = first; first.child = child;
        for (MultiNode node = flatten(first); node != null; node = node.next) System.out.print(node.value + " "); System.out.println();
    }
}
