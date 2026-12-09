import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;

public final class FastSlowChecks {
    private static int checks;
    private FastSlowChecks() { }
    private static void same(Object actual, Object expected) { checks++; if (actual != expected) throw new AssertionError("different node identities"); }
    private static FastSlowPointers.Node firstRepeated(FastSlowPointers.Node head) {
        Set<FastSlowPointers.Node> seen = Collections.newSetFromMap(new IdentityHashMap<>());
        while (head != null && seen.add(head)) head = head.next;
        return head;
    }
    public static void main(String[] args) {
        same(FastSlowPointers.cycleEntry(null), null); same(FastSlowPointers.middleAcyclic(null), null);
        for (int length = 1; length <= 80; length++) {
            FastSlowPointers.Node[] nodes = new FastSlowPointers.Node[length];
            for (int i = 0; i < length; i++) nodes[i] = new FastSlowPointers.Node(i % 3); // Repeated payloads cannot imply a cycle.
            for (int i = 0; i + 1 < length; i++) nodes[i].next = nodes[i + 1];
            same(FastSlowPointers.middleAcyclic(nodes[0]), nodes[length / 2]); same(FastSlowPointers.cycleEntry(nodes[0]), null);
            for (int entry = 0; entry < length; entry++) {
                nodes[length - 1].next = nodes[entry];
                same(FastSlowPointers.cycleEntry(nodes[0]), firstRepeated(nodes[0]));
                try { FastSlowPointers.middleAcyclic(nodes[0]); throw new AssertionError(); }
                catch (IllegalArgumentException expected) { checks++; }
            }
        }
        System.out.println("Fast/slow identity-oracle checks passed: " + checks);
    }
}
