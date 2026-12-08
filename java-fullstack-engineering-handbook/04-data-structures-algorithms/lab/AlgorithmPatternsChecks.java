package lab;

import java.util.ArrayList;
import java.util.List;

public final class AlgorithmPatternsChecks {
    private AlgorithmPatternsChecks() {}
    public static void main(String[] args) {
        assert java.util.Arrays.equals(AlgorithmPatterns.prefixSums(new int[]{2, -1, 4}), new long[]{0, 2, 1, 5});
        assert AlgorithmPatterns.hasPairWithSumSorted(new int[]{Integer.MIN_VALUE, 1, Integer.MAX_VALUE}, -1L);
        assert AlgorithmPatterns.maxFixedWindowSum(new int[]{-4, -2, -7}, 2) == -6;
        List<int[]> updates = List.of(new int[]{0, 2, 3}, new int[]{1, 4, -1});
        assert java.util.Arrays.equals(AlgorithmPatterns.rangeAdd(4, updates), new long[]{3, 2, -1, -1});
        assert AlgorithmPatterns.minShippingCapacity(new int[]{1, 2, 3, 1, 1}, 4) == 3;
        assert java.util.Arrays.equals(AlgorithmPatterns.nextGreaterIndices(new int[]{2, 1, 3}), new int[]{2, 2, -1});
        assert AlgorithmPatterns.topK(new int[]{4, 1, 9, 9, -2}, 3).equals(List.of(9, 9, 4));
        assert java.util.Arrays.deepEquals(AlgorithmPatterns.mergeIntervals(new int[][]{{1, 3}, {2, 6}, {9, 10}}), new int[][]{{1, 6}, {9, 10}});
        assert AlgorithmPatterns.canFinish(3, new int[][]{{1, 0}, {2, 1}});
        assert !AlgorithmPatterns.canFinish(2, new int[][]{{1, 0}, {0, 1}});
        assert AlgorithmPatterns.topologicalOrder(3, new int[][]{{0, 1}, {1, 2}}).equals(List.of(0, 1, 2));
        assert AlgorithmPatterns.depthFirst(List.of(List.of(1, 2), List.of(), List.of()), 0).equals(List.of(0, 1, 2));
        List<List<AlgorithmPatterns.Edge>> graph = new ArrayList<>();
        graph.add(List.of(new AlgorithmPatterns.Edge(1, 4), new AlgorithmPatterns.Edge(2, 1)));
        graph.add(List.of(new AlgorithmPatterns.Edge(3, 1)));
        graph.add(List.of(new AlgorithmPatterns.Edge(1, 2), new AlgorithmPatterns.Edge(3, 7)));
        graph.add(List.of());
        assert java.util.Arrays.equals(AlgorithmPatterns.dijkstra(graph, 0), new long[]{0, 3, 1, 4});
        boolean negativeRejected = false;
        try { AlgorithmPatterns.dijkstra(List.of(List.of(), List.of(new AlgorithmPatterns.Edge(1, -1))), 0); }
        catch (IllegalArgumentException expected) { negativeRejected = true; }
        assert negativeRejected;
        assert AlgorithmPatterns.lcsLength("abcde", "ace") == 3;
        assert AlgorithmPatterns.lisLength(new int[]{10, 9, 2, 5, 3, 7, 101, 18}) == 4;
        assert AlgorithmPatterns.houseRobber(new int[]{2, 7, 9, 3, 1}) == 12;
        assert java.util.Arrays.equals(AlgorithmPatterns.countBits(5), new int[]{0, 1, 1, 2, 1, 2});
        assert AlgorithmPatterns.singleNumber(new int[]{4, 1, 4, 2, 2}) == 1;
        assert AlgorithmPatterns.firstUniqueIndex("swiss") == 1;
        assert AlgorithmPatterns.maxSubarraySum(new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4}) == 6;
        assert AlgorithmPatterns.validParentheses("{[()]}") && !AlgorithmPatterns.validParentheses("([)]");
        assert AlgorithmPatterns.coinChange(new int[]{1, 2, 5}, 11) == 3;
        assert AlgorithmPatterns.coinChange(new int[]{2}, 3) == -1;
        assert AlgorithmPatterns.knapsack01(new int[]{1, 3, 4}, new int[]{15, 20, 30}, 4) == 35;
        assert AlgorithmPatterns.countNQueensSolutions(4) == 2;
        assert AlgorithmPatterns.countNQueensSolutions(0) == 1;
        assert AlgorithmPatterns.subsets(new int[]{1, 2}).size() == 4;
        AlgorithmPatterns.ListNode a = new AlgorithmPatterns.ListNode(1);
        AlgorithmPatterns.ListNode b = new AlgorithmPatterns.ListNode(2);
        a.next = b;
        assert !AlgorithmPatterns.hasCycle(a);
        b.next = a;
        assert AlgorithmPatterns.hasCycle(a);
        b.next = null;
        assert AlgorithmPatterns.middleNode(a).value == 2;
        assert AlgorithmPatterns.reverseList(a) == b && b.next == a && a.next == null;
        AlgorithmPatterns.Trie trie = new AlgorithmPatterns.Trie();
        trie.insert("tree"); trie.insert("trie");
        assert trie.search("tree") && !trie.search("tr") && trie.startsWith("tr");
        AlgorithmPatterns.TreeNode root = new AlgorithmPatterns.TreeNode(4);
        root.left = new AlgorithmPatterns.TreeNode(2); root.right = new AlgorithmPatterns.TreeNode(7);
        root.left.left = new AlgorithmPatterns.TreeNode(1); root.left.right = new AlgorithmPatterns.TreeNode(3);
        assert AlgorithmPatterns.inorder(root).equals(List.of(1, 2, 3, 4, 7));
        assert AlgorithmPatterns.containsBst(root, 7) && !AlgorithmPatterns.containsBst(root, 5);
        assert AlgorithmPatterns.levelOrder(root).equals(List.of(List.of(4), List.of(2, 7), List.of(1, 3)));
        AlgorithmPatterns.FenwickTree fenwick = new AlgorithmPatterns.FenwickTree(4);
        fenwick.add(0, 5); fenwick.add(2, -1); fenwick.add(3, 4);
        assert fenwick.prefixSum(3) == 4 && fenwick.rangeSum(2, 4) == 3;
        AlgorithmPatterns.DisjointSet sets = new AlgorithmPatterns.DisjointSet(4);
        assert sets.union(0, 1) && sets.union(1, 2) && !sets.union(0, 2) && sets.find(0) == sets.find(2);
        AlgorithmPatterns.SegmentTree segment = new AlgorithmPatterns.SegmentTree(new int[]{3, -2, 5, 8});
        assert segment.sum(1, 4) == 11;
        segment.set(1, 4);
        assert segment.sum(0, 3) == 12 && segment.sum(2, 2) == 0;
        System.out.println("algorithm pattern checks passed: 39");
    }
}
