# Centroid decomposition and nearest activated vertices

## A — Purpose and contract

CentroidNearest supports idempotent vertex activation and nearest-active edge distance on a fixed nonempty unweighted tree. Queries return empty before any activation. There is no deactivation. Construction validates the tree, then records every vertex’s distances to its centroid ancestors.

## B — Invariant and correctness

A centroid leaves components of size at most half when removed, so decomposition depth is O(log n). For each centroid c, best[c] is the smallest distance from c among active vertices whose decomposition ancestry includes c. A query checks dist(v,c)+best[c] for all v’s centroid ancestors. Every candidate is a walk via c, so cannot underestimate the true nearest distance. For any nearest active u, take the first centroid that separates u and v (or equals one): c lies on their original-tree path, both record c, and its candidate attains dist(u,v). Thus the minimum is exact.

## C — Diagram

```text
tree0-1,0-2,1-3,1-4: centroid1
remove1 -> components {0,2}, {3}, {4}
activate3; query2 via centroid1: dist(2,1)2 + dist(3,1)1 =3
```

## D — Algorithm steps

For each unblocked component, gather its vertices, calculate subtree sizes and find a vertex with largest remaining part≤half. Traverse that component from the centroid to store distances. Block the centroid and queue its neighbor components. Activate by minimizing best on memberships; query by minimizing distance+best over those same memberships.

## E — Java implementation

[Complete Java source](../examples/TreeDecompositions.java). Generated source has not been compiled or executed after the user’s testing waiver. Demonstration mains are examples, not recorded test results.

## F — Two normal and boundary traces

Normal on the shown tree: before activation query2 is empty. Activate3; query2 returns3 and query4 returns2. Activate0; query2 becomes1. Boundary: activating the same vertex twice changes nothing; querying an active vertex returns0. A singleton tree has empty before activation and0 afterward. Invalid/disconnected input rejects.

## G — Baseline and optimized approaches

Breadth-first search per query is O(n). Multi-source BFS is excellent when the active set is static. Centroid decomposition handles interleaved incremental activation and queries. Deactivation needs multisets or another dynamic minimum structure per centroid; a single best value cannot undo contributions.

## H — Complexity

O(n log n) preprocessing time and stored memberships, because every decomposition level visits disjoint components and each vertex has O(log n) ancestors. Update/query O(log n), O(n) construction scratch. Distance precomputation avoids an additional LCA factor. Construction is iterative.

## I — Recognition

Changing marked vertices with distance-to-nearest queries, or divide-and-count tree path problems, suggest centroid decomposition. It is not the same decomposition as HLD.

## J — Mistakes and failures

Do not use the centroid-tree depth as original-tree distance. A candidate via a centroid can overestimate distance; correctness depends on checking the separating centroid. Do not promise deletion with irreversible minima.

## K — Practice

Original activation/distance tasks below. Static LC863 All Nodes Distance K in Binary Tree is related distance practice but does not require this dynamic index. Metadata/access unverified; Not Started.

## L — Worked reasoning

For active3 and query2, centroid1 lies on 3→1→0→2, yielding1+2=3 exactly. If both vertices remain in the same centroid component, recurse conceptually until their separating centroid; that membership supplies the exact candidate.

## M — Exercises

15. Reproduce both ordinary cases and boundary cases above; derive the proof without reading it. Then solve the corresponding [exercise](../EXERCISES.md). [Separate answer](../SOLUTIONS.md#15-centroid).

## N — Interview checks

Why does nearest-distance querying never underestimate? Every candidate is the length of a real walk. Why is there an exact candidate? The first separating centroid lies on the unique original-tree path.

## O — Revision and references

Review on days 1, 3, 7, 14 and 30. Original manual reasoning; external metadata/access remain unverified. [Execution policy](../../VALIDATION_REPORT.md).

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [307. Range Sum Query - Mutable](https://leetcode.com/problems/range-sum-query-mutable/) | Medium | Design, Binary Indexed Tree, Segment Tree, Array, Divide and Conquer, Sqrt Decomposition | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#307) | Not Started |
| [327. Count of Range Sum](https://leetcode.com/problems/count-of-range-sum/) | Hard | Binary Indexed Tree, Segment Tree, Array, Binary Search, Divide and Conquer, Ordered Set, Treap, Merge Sort | Must Do | 65 min | [Three prompts](../../PRACTICE_HINTS.md#327) | Not Started |
| [406. Queue Reconstruction by Height](https://leetcode.com/problems/queue-reconstruction-by-height/) | Medium | Binary Indexed Tree, Segment Tree, Array, Sorting | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#406) | Not Started |

[Previous lesson](../14-heavy-light/README.md) · [Next lesson](../../24-advanced-algorithms/01-sweep-line/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
