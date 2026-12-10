# Coordinate compression and Mo’s offline distinct queries

## A — Purpose and contract

Compress integer values to distinct increasing ranks; equal values receive equal ranks. moDistinct answers a fixed list of half-open distinct-count queries on an immutable array, returning answers in original query order. No online updates or arbitrary online query arrival is supported.

## B — Invariant and correctness

Compression preserves equality and order but not distances or arithmetic differences. Maintain a window [l,r), frequency per compressed rank and the number of positive frequencies. Adding a value increases distinct iff its old frequency was zero; removing decreases it iff its new frequency is zero. Moving endpoints by one maintains exactly the window contents. Sorting only changes processing order; saved query IDs restore answer order.

## C — State diagram

```text
values [1,2,1,3] -> ranks [0,1,0,2]
window [0,3): freq [2,1,0], distinct2
window [1,4): freq [1,1,1], distinct3
```

## D — Algorithm steps

Sort unique values and binary-search ranks. Partition query left endpoints into blocks and sort right endpoints in alternating directions per block. Starting from an empty window, expand left/right before shrinking to the target boundaries; update frequencies at every crossed element. Save the result by the original ID.

## E — Java implementation

[RangeStructures.java](../examples/RangeStructures.java) contains the complete implementation and demonstration main. Compile this source independently with Java 17 if you later choose to execute it. No new compilation or tests were run.

## F — Two normal and boundary dry runs

On [1,2,1,3], [0,3) returns2 and [1,4) returns3. Another normal query [2,4) returns2. Boundary: [2,2) returns0; all-equal ranges return1 when nonempty; empty arrays permit only [0,0). Compression maps [100,−5,100] to [1,0,1], so rank difference1 does not preserve numerical distance105.

## G — Baseline and optimized approaches

Per-query HashSet scans cost O(sum of query lengths). Mo reuses overlapping windows when add/remove operations are cheap. Offline Fenwick last-occurrence processing is another distinct-count method with better asymptotic bounds; Mo is more general for invertible local window statistics.

## H — Complexity

Compression O(n log n), sorting O(q log q), window movement O(n²/B+qB+n) for width B and constant-time add/remove. B≈sqrt(n) gives O((n+q)sqrt(n)) movement. Storage O(n+q). The chosen width is simple rather than optimal for every n:q ratio.

## I — Recognition

Many static range queries with a statistic that supports one-element add/remove, but lacks a simple merge summary, suggest Mo. For distinct counts alone, also consider the last-occurrence sweep.

## J — Mistakes and failure modes

Never treat compressed ranks as original coordinate distances. Restore original query order. Track frequency transitions rather than changing distinct on every addition. Mo does not sort array values or answer arbitrary updates; modifications require a different three-dimensional variant.

## K — Practice

Original distinct-query tasks below; LC315 is compression-related but needs a different traversal/statistic. Do not present moDistinct as a solution to it. Not Started; metadata/access unverified.

## L — Worked reasoning

Moving from [0,3) to [1,4): add value3, distinct2→3; remove the first value1, frequency2→1, so distinct stays3. If value1 had frequency1 before removal, distinct would decrease. This transition rule is the complete window invariant.

## M — Exercises

6. Reproduce the operations above, draw the state after each update, and explain the boundary contracts. Then solve the variant in [separate exercises](../EXERCISES.md). [Answers](../SOLUTIONS.md#6-mo-compression).

## N — Interview checks

Why alternate right-endpoint direction? It reduces resets between adjacent left blocks, improving constants. Is compression mandatory? No: a hash map works for sparse values, with different lookup costs.

## O — Revision and references

Review on days 1, 3, 7, 14 and 30. Original derivation and manual traces; no new official problem verification or execution claims. [Validation policy](../../VALIDATION_REPORT.md).

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [307. Range Sum Query - Mutable](https://leetcode.com/problems/range-sum-query-mutable/) | Medium | Design, Binary Indexed Tree, Segment Tree, Array, Divide and Conquer, Sqrt Decomposition | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#307) | Not Started |
| [327. Count of Range Sum](https://leetcode.com/problems/count-of-range-sum/) | Hard | Binary Indexed Tree, Segment Tree, Array, Binary Search, Divide and Conquer, Ordered Set, Treap, Merge Sort | Must Do | 65 min | [Three prompts](../../PRACTICE_HINTS.md#327) | Not Started |
| [406. Queue Reconstruction by Height](https://leetcode.com/problems/queue-reconstruction-by-height/) | Medium | Binary Indexed Tree, Segment Tree, Array, Sorting | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#406) | Not Started |

[Previous lesson](../05-sqrt-decomposition/README.md) · [Next lesson](../07-disjoint-sets/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
