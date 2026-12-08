# Worked answers: Java algorithm-pattern problem set

Each answer names the implementation in [`AlgorithmPatterns.java`](../lab/AlgorithmPatterns.java) or [`AlgorithmsLab.java`](../lab/AlgorithmsLab.java). Run the checks with `./verify.sh` from this topic directory. Complexity excludes returned output unless stated.

1. `prefixSums([2,-1,4,3])` is `[0,2,1,5,8]`; `[1,4)` is `8-2=6`. O(n) build, O(1) query, O(n) storage.
2. `rangeAdd(4, updates)` returns `[3,2,-1,-1]`. Put deltas at each start/end, then scan a running total. O(n+u) time, O(n) space.
3. `firstUniqueIndex("swiss")` returns `1` (`w`). Two passes; O(n) expected time and O(Σ) space.
4. `singleNumber([4,1,4,2,2])` returns `1`. Every other value must occur an even number of times; O(n) time, O(1) extra space.
5. `maxSubarraySum` returns `6` for `[4,-1,2,1]`. Kadane's state is best subarray ending at the current value; O(n), O(1).
6. `lowerBound([1,2,2,5],2)` is `1`. Search `[low,high)` and keep `high=mid` when value is at least target; O(log n), O(1).
7. `hasPairWithSumSorted` returns true (`-4+6=2`). Move the lower or upper pointer based on the sum; O(n), O(1).
8. `minShippingCapacity` returns `3`. Binary-search capacity and greedily count days; feasibility is monotonic. O(n log(sum weights)), O(1).
9. `mergeSort` returns `[-1,0,2,5,5]` and clones input. Merge equal values left-first for stability; O(n log n), O(n) scratch space.
10. `topK` returns `[9,9,4]`. A min-heap of size three discards values smaller than its root; O(n log k), O(k) auxiliary space.
11. `nextGreaterIndices([2,1,3])` returns `[2,2,-1]`. Pop smaller unresolved indices when 3 arrives; O(n), O(n).
12. `validParentheses` returns true and false respectively. Push opening tokens, require the matching close; O(n), O(n).
13. `maxFixedWindowSum` returns `-6`, the first two-element window; O(n), O(1).
14. `breadthFirst` returns `[0,1,2,3]` with neighbors in listed order; O(V+E), O(V).
15. `mergeIntervals` returns `[[1,6],[9,10]]`; it clones before sorting. O(n log n) time and O(n) output/storage.
16. `canFinish(3, [[1,0],[2,1]])` is true: each pair means “first item requires second.” Kahn's algorithm is O(V+E), O(V+E).
17. `topologicalOrder(3, [[0,1],[1,2]])` returns `[0,1,2]`; a cycle throws `IllegalArgumentException`. O(V+E), O(V+E).
18. `dijkstra(graph,0)` returns `[0,3,1,4]`; stale heap entries are skipped. O((V+E)log V), O(V+E), for nonnegative weights.
19. `DisjointSet.union` returns true for `(0,1)` and `(1,2)`, then false for `(0,2)`. Path compression and union-by-size give near-constant amortized operations.
20. Dijkstra validates every edge before traversal and throws for negative weights, even if that edge is unreachable. Use Bellman-Ford for negative edges without a reachable negative cycle.
21. `lcsLength` returns `3`; its rolling row uses O(right.length()) memory and O(mn) time.
22. `lisLength` returns `4`. Lower-bound replacement in the tails array preserves the smallest tail for each length; O(n log n) time, O(n) space.
23. `houseRobber` returns `12` from indices 0,2,4. `max(skip,take)` with zero baseline permits choosing nothing; O(n), O(1).
24. `coinChange([1,2,5],11)` returns `3` (`5+5+1`); `coinChange([2],3)` returns `-1`. O(amount × coin count), O(amount).
25. `knapsack01` returns `35` (weight 1 and 3). Descending capacity prevents reusing the current item; O(items × capacity), O(capacity).
26. `subsets([1,2])` has four leaves. Each input branches include/exclude; O(n·2ⁿ) including copied outputs.
27. `countNQueensSolutions(4)` returns `2`. Columns and shifted diagonal bitmasks mark conflicts; worst-case exponential search with pruning.
28. `countNQueensSolutions(2)` is `0`; `countNQueensSolutions(0)` is `1` by the empty-placement base case.
29. The leaves are `[]` and `[7]`; the base case copies the current path. O(2ⁿ) leaves and O(n) recursion depth, excluding outputs.
30. Bitmask N-Queens rejects occupied columns/diagonals before recursion; permutation enumeration tests conflicts only after constructing a full candidate.
31. `hasCycle` returns true when tortoise and hare meet; O(n) time and O(1) space.
32. `reverseList` saves `next`, redirects `current.next`, advances previous/current; O(n), O(1).
33. `middleNode` returns value 3. The fast pointer advances twice, selecting the second middle on even lengths; O(n), O(1).
34. `inorder` returns `[1,2,3,4,7]`; `levelOrder` returns `[[4],[2,7],[1,3]]`. Both are O(n) time and O(h) stack or O(width) queue.
35. `search("tree")` is true, `search("tr")` false and `startsWith("tr")` true. Each operation is O(length) with O(Σ total inserted characters) trie storage.
36. `FenwickTree.prefixSum(3)` is `4`; `rangeSum(2,4)` is `4`. Updates and queries are O(log n), storage O(n).
37. `SegmentTree.sum(1,4)` is `11`; after setting index 1 to 4, `sum(0,3)` is `12`. Point set and range sum are O(log n); storage O(n).
38. Two intervals overlap and merge into `[1,6]`; sort by start, then extend the active end. O(n log n), O(n).
39. `countBits(5)` returns `[0,1,1,2,1,2]`; O(n) time and output space.
40. XOR works when all paired values occur exactly twice and one occurs once. For triples, count each bit modulo 3; XOR cancels pairs, not triples.
