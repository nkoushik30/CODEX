import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Random;
import java.util.Set;

public final class ListCopyChecks {
    private static int checks;
    private ListCopyChecks() { }
    private static void equal(Object actual, Object expected) { checks++; if (!actual.equals(expected)) throw new AssertionError(actual + " != " + expected); }
    private static List<ListCopies.RandomNode> verifyCopy(ListCopies.RandomNode copy, ListCopies.RandomNode[] original) {
        List<ListCopies.RandomNode> nodes = new ArrayList<>(); Set<ListCopies.RandomNode> seen = Collections.newSetFromMap(new IdentityHashMap<>());
        for (ListCopies.RandomNode node = copy; node != null; node = node.next) { if (!seen.add(node)) throw new AssertionError("cycle in clone next chain"); nodes.add(node); }
        equal(nodes.size(), original.length);
        for (int i = 0; i < original.length; i++) {
            for (ListCopies.RandomNode source : original) equal(nodes.get(i) != source, true);
            equal(nodes.get(i).value, original[i].value); int target = -1;
            for (int j = 0; j < original.length; j++) if (original[i].random == original[j]) target = j;
            equal(nodes.get(i).random == (target < 0 ? null : nodes.get(target)), true);
        }
        return nodes;
    }
    private static void expectedFlatten(ListCopies.MultiNode node, List<ListCopies.MultiNode> output) {
        if (node == null) return; output.add(node); expectedFlatten(node.child, output); expectedFlatten(node.next, output);
    }
    public static void main(String[] args) {
        Random random = new Random(8003);
        for (int trial = 0; trial < 400; trial++) {
            int length = random.nextInt(31); ListCopies.RandomNode[] original = new ListCopies.RandomNode[length], links = new ListCopies.RandomNode[length];
            for (int i = 0; i < length; i++) original[i] = new ListCopies.RandomNode(random.nextInt(4));
            for (int i = 0; i < length; i++) { original[i].next = i + 1 < length ? original[i + 1] : null; int target = random.nextInt(length + 1); links[i] = original[i].random = target == length ? null : original[target]; }
            ListCopies.RandomNode head = length == 0 ? null : original[0];
            List<ListCopies.RandomNode> first = verifyCopy(ListCopies.copyWithMap(head), original), second = verifyCopy(ListCopies.copyInterleaved(head), original);
            for (int i = 0; i < length; i++) {
                equal(original[i].next == (i + 1 < length ? original[i + 1] : null), true); equal(original[i].random == links[i], true);
                for (ListCopies.RandomNode earlier : first) equal(second.get(i) != earlier, true);
            }
            if (length > 0) { int old = original[0].value; original[0].value = 99; equal(first.get(0).value, old); equal(second.get(0).value, old); }
            ListCopies.MultiNode[] multi = new ListCopies.MultiNode[length]; for (int i = 0; i < length; i++) multi[i] = new ListCopies.MultiNode(i % 3);
            for (int i = 1; i < length; i++) {
                while (true) {
                    ListCopies.MultiNode parent = multi[random.nextInt(i)];
                    if (random.nextBoolean()) { if (parent.next != null) continue; parent.next = multi[i]; multi[i].previous = parent; break; }
                    if (parent.child != null) continue; parent.child = multi[i]; break;
                }
            }
            List<ListCopies.MultiNode> expected = new ArrayList<>(); ListCopies.MultiNode multiHead = length == 0 ? null : multi[0]; expectedFlatten(multiHead, expected); equal(expected.size(), length);
            ListCopies.MultiNode actual = ListCopies.flatten(multiHead), previous = null; int index = 0;
            while (actual != null) {
                if (index >= expected.size()) throw new AssertionError("too many flattened nodes"); equal(actual == expected.get(index++), true); equal(actual.previous == previous, true); equal(actual.child == null, true); previous = actual; actual = actual.next;
            }
            equal(index, length);
            for (int i = length - 1; i >= 0; i--) { equal(previous == expected.get(i), true); previous = previous.previous; }
            equal(previous == null, true);
        }
        ListCopies.RandomNode outside = new ListCopies.RandomNode(1), external = new ListCopies.RandomNode(2); outside.random = external;
        try { ListCopies.copyWithMap(outside); throw new AssertionError(); } catch (IllegalArgumentException expected) { checks++; }
        equal(outside.next == null && outside.random == external, true);
        System.out.println("Random-copy topology / restoration / multilevel DFS checks passed: " + checks);
    }
}
