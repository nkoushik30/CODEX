# Segment trees, sum/min/max and lazy addition

## A — Purpose and contract

A fixed array supports range addition, point assignment and sum/min/max queries. Each node covers [l,r). Empty queries return sum 0, min MAX and max MIN as identity sentinels; these extrema do not describe an actual empty element. Long intermediates, including delta×length and assignment differences, must fit.

## B — Invariant and correctness

A node stores the correct aggregate for its entire interval. Its lazy value is a pending uniform addition already reflected in that node but not necessarily its children. Applying d changes sum by d×length and both extrema by d. Before partial descent, push the pending addition to both children. After a partial update, pull the parent from its children. Induction on the interval tree proves correctness.

## C — State diagram

```text
[0,4): sum10,min1,max4
  [0,2):sum3    [2,4):sum7
  leaves:2,1,3,4
```

## D — Algorithm steps

Build from leaves. On no overlap return the identity or do nothing. On full cover consume the node aggregate or apply its tag. On partial cover push, recurse into both halves and merge; pull after updates. Point assignment queries the previous leaf and applies the difference.

## E — Java implementation

[RangeStructures.java](../examples/RangeStructures.java) contains the complete implementation and demonstration main. Compile this source independently with Java 17 if you later choose to execute it. No new compilation or tests were run.

## F — Two normal and boundary dry runs

For [2,1,3,4], add 2 to [1,3) gives [2,3,5,4]; query [0,4) returns (14,2,5). A second ordinary case adds −1 to [0,4), leaving a root lazy tag and aggregate (10,1,4); query [1,3) pushes tags and returns (6,2,4). Boundary: an empty update changes nothing; an empty query gives identities; singleton assignment sets its only leaf directly through the same path.

## G — Baseline and optimized approaches

Direct scans cost O(n) per range. A point-update segment tree has no pending tags and can use the same merge logic. Lazy propagation avoids descending to every leaf for uniform range updates. Range assignment is a different tag algebra and is not silently interchangeable with addition.

## H — Complexity

O(n) build/storage and O(log n) contiguous update/query; recursive depth O(log n). A full-cover operation is O(1) at its node. Query may push tags and thus mutate representation, though logical values stay unchanged.

## I — Recognition

Use a segment tree when summaries merge associatively. Add lazy tags when an operation transforms a whole summary in O(1) and tag composition is defined.

## J — Mistakes and failure modes

Do not pull immediately after a full-cover tag without pushing: children can still be stale. Do not add d rather than d×length to sums. Empty min/max sentinels need explicit semantics. Addition order is commutative here; assignment and affine tags require ordered composition.

## K — Practice

LC307 relates to point updates; LC729 My Calendar I requires a different interval design; do not label it a ready-made lazy-sum interface. Original range-add tasks below isolate this API. Metadata/access unverified; all Not Started.

## L — Worked reasoning

When adding 2 over [1,3), the tree splits at 2 and updates one leaf in each half. For full [0,4) addition, the root summarizes all changed leaves immediately and defers four leaf changes. A later partial query first restores child consistency via push.

## M — Exercises

2. Reproduce the operations above, draw the state after each update, and explain the boundary contracts. Then solve the variant in [separate exercises](../EXERCISES.md). [Answers](../SOLUTIONS.md#2-segment-lazy).

## N — Interview checks

What makes lazy propagation valid? The tag action respects merging and tags compose. Does the same sum update formula implement minimum assignment? No: assignment replaces the summary and pending-tag semantics.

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

[Previous lesson](../01-fenwick-bit/README.md) · [Next lesson](../03-persistent-sums/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
