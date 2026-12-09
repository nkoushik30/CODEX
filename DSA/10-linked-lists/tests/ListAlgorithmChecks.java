import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.IdentityHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;
import java.util.Set;

public final class ListAlgorithmChecks {
    private static int checks;
    private ListAlgorithmChecks() { }
    private static void equal(Object actual, Object expected) { checks++; if (!actual.equals(expected)) throw new AssertionError(actual + " != " + expected); }
    private static List<ListAlgorithms.Node> snapshot(ListAlgorithms.Node head) { return new ArrayList<>(ListAlgorithms.nodes(head)); }
    private static ListAlgorithms.Node attach(ListAlgorithms.Node prefix, ListAlgorithms.Node shared) {
        if (prefix == null) return shared; ListAlgorithms.Node last = prefix; while (last.next != null) last = last.next; last.next = shared; return prefix;
    }
    public static void main(String[] args) {
        Random random = new Random(8001);
        for (int trial = 0; trial < 350; trial++) {
            int[] values = new int[random.nextInt(31)]; for (int i = 0; i < values.length; i++) values[i] = random.nextInt(11) - 5;
            ListAlgorithms.Node head = ListAlgorithms.fromArray(values); List<ListAlgorithms.Node> expected = snapshot(head); Collections.reverse(expected);
            equal(ListAlgorithms.nodes(ListAlgorithms.reverse(head)), expected);
            head = ListAlgorithms.fromArray(values); expected = snapshot(head); Collections.reverse(expected); equal(ListAlgorithms.nodes(ListAlgorithms.recursiveReverse(head)), expected);
            head = ListAlgorithms.fromArray(values); expected = snapshot(head); equal(ListAlgorithms.middleAcyclic(head) == (values.length == 0 ? null : expected.get(values.length / 2)), true);
            boolean palindrome = true; for (int i = 0; i < values.length; i++) palindrome &= values[i] == values[values.length - 1 - i];
            equal(ListAlgorithms.palindromeRestoring(head), palindrome); equal(ListAlgorithms.nodes(head), expected);
            head = ListAlgorithms.fromArray(values); expected = snapshot(head); int group = 1 + random.nextInt(values.length + 2);
            for (int start = 0; start + group <= expected.size(); start += group) Collections.reverse(expected.subList(start, start + group));
            equal(ListAlgorithms.nodes(ListAlgorithms.reverseKGroup(head, group)), expected);
            head = ListAlgorithms.fromArray(values); expected = snapshot(head); long amount = random.nextLong() & Long.MAX_VALUE;
            if (!expected.isEmpty()) Collections.rotate(expected, (int) (amount % expected.size())); equal(ListAlgorithms.nodes(ListAlgorithms.rotateRight(head, amount)), expected);
            head = ListAlgorithms.fromArray(values); List<ListAlgorithms.Node> original = snapshot(head); expected = new ArrayList<>();
            for (int left = 0, right = original.size() - 1; left <= right; left++, right--) { expected.add(original.get(left)); if (left != right) expected.add(original.get(right)); }
            ListAlgorithms.reorder(head); equal(ListAlgorithms.nodes(head), expected);
            head = ListAlgorithms.fromArray(values); expected = snapshot(head); expected.sort(Comparator.comparingInt(node -> node.value)); equal(ListAlgorithms.nodes(ListAlgorithms.mergeSort(head)), expected);
            head = ListAlgorithms.fromArray(values); expected = snapshot(head);
            if (values.length > 0) {
                int nth = 1 + random.nextInt(values.length); ListAlgorithms.Node removed = expected.remove(values.length - nth);
                equal(ListAlgorithms.nodes(ListAlgorithms.removeNthFromEnd(head, nth)), expected); equal(removed.next == null, true);
            }
            head = ListAlgorithms.fromArray(values); expected = snapshot(head);
            try { ListAlgorithms.removeNthFromEnd(head, values.length + 1); throw new AssertionError(); } catch (IllegalArgumentException expectedFailure) { checks++; }
            equal(ListAlgorithms.nodes(head), expected);
            int[] a = new int[random.nextInt(12)], b = new int[random.nextInt(12)];
            for (int i = 0; i < a.length; i++) a[i] = random.nextInt(9) - 4; for (int i = 0; i < b.length; i++) b[i] = random.nextInt(9) - 4; Arrays.sort(a); Arrays.sort(b);
            ListAlgorithms.Node first = ListAlgorithms.fromArray(a), second = ListAlgorithms.fromArray(b);
            expected = snapshot(first); expected.addAll(snapshot(second)); expected.sort(Comparator.comparingInt(node -> node.value)); equal(ListAlgorithms.nodes(ListAlgorithms.mergeSorted(first, second)), expected);
            List<ListAlgorithms.Node> heads = new LinkedList<>(); expected = new ArrayList<>();
            for (int list = random.nextInt(7); list > 0; list--) {
                int[] part = new int[random.nextInt(9)]; for (int i = 0; i < part.length; i++) part[i] = random.nextInt(9) - 4; Arrays.sort(part);
                ListAlgorithms.Node partHead = ListAlgorithms.fromArray(part); heads.add(partHead); expected.addAll(snapshot(partHead));
            }
            expected.sort(Comparator.comparingInt(node -> node.value)); equal(ListAlgorithms.nodes(ListAlgorithms.mergeKSorted(heads)), expected);
            ListAlgorithms.Node shared = ListAlgorithms.fromArray(new int[random.nextInt(6)]);
            first = attach(ListAlgorithms.fromArray(new int[random.nextInt(6)]), shared); second = attach(ListAlgorithms.fromArray(new int[random.nextInt(6)]), shared);
            Set<ListAlgorithms.Node> seen = Collections.newSetFromMap(new IdentityHashMap<>()); seen.addAll(ListAlgorithms.nodes(first));
            ListAlgorithms.Node intersection = null; for (ListAlgorithms.Node node : ListAlgorithms.nodes(second)) if (seen.contains(node)) { intersection = node; break; }
            equal(ListAlgorithms.intersectionAcyclic(first, second) == intersection, true);
            int[] mirrored = values.clone(); for (int i = 0; i < mirrored.length / 2; i++) mirrored[mirrored.length - 1 - i] = mirrored[i];
            head = ListAlgorithms.fromArray(mirrored); expected = snapshot(head); equal(ListAlgorithms.palindromeRestoring(head), true); equal(ListAlgorithms.nodes(head), expected);
        }
        for (int length = 1; length <= 40; length++) {
            ListAlgorithms.Node head = ListAlgorithms.fromArray(new int[length]); List<ListAlgorithms.Node> nodes = snapshot(head);
            for (int entry = 0; entry < length; entry++) {
                nodes.get(length - 1).next = nodes.get(entry); equal(ListAlgorithms.cycleEntry(head) == nodes.get(entry), true);
                try { ListAlgorithms.middleAcyclic(head); throw new AssertionError(); } catch (IllegalArgumentException expected) { checks++; }
                nodes.get(length - 1).next = null;
            }
            equal(ListAlgorithms.cycleEntry(head) == null, true);
        }
        int[] deep = new int[20000]; for (int i = 0; i < deep.length; i++) deep[i] = i;
        ListAlgorithms.Node reversed = ListAlgorithms.reverse(ListAlgorithms.fromArray(deep)); equal(reversed.value, 19999); equal(ListAlgorithms.nodes(reversed).size(), 20000);
        equal(ListAlgorithms.cycleEntry(null) == null, true);
        try { ListAlgorithms.reverseKGroup(null, 0); throw new AssertionError(); } catch (IllegalArgumentException expected) { checks++; }
        try { ListAlgorithms.rotateRight(null, -1); throw new AssertionError(); } catch (IllegalArgumentException expected) { checks++; }
        System.out.println("Linked transform / identity / restoration independent checks passed: " + checks);
    }
}
