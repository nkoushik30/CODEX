# Disjoint sets: representatives and amortized cost

## A — Purpose and contract

A fixed universe 0..n−1 supports find, union, connectivity, component size and component count. Union returns false when already connected. Use rank or size linking and iterative full path compression; deletions and rollback are outside this implementation.

## B — Invariant and correctness

Parent pointers form rooted trees, one per component. A root represents its entire component. Union links only distinct roots and preserves membership equivalence. Size linking attaches a smaller component to a larger one; rank linking raises rank only when equal ranks merge. Compression redirects a search path to its existing root and therefore never changes membership. Rank is a historical bound, not the current height after compression.

## C — Diagram

```text
0<-1   2<-3   4
union(0,2): one component {0,1,2,3}, plus {4}
```

## D — Algorithm steps

Initialize each element as its own parent with size1. Find the root iteratively, then revisit the path to replace each parent by the root. Union roots using the selected policy, add sizes and decrement component count.

## E — Java implementation

[Complete Java source](../../18-graphs/examples/DisjointSets.java). Generated source has not been compiled or executed after the user’s testing waiver. Demonstration mains are examples, not recorded test results.

## F — Two normal and boundary traces

Normal: on five elements, union(0,1), union(2,3), union(0,2) leave two components; connected(1,3)=true and size(0)=4. A second normal operation find(3) compresses 3→2→0 to 3→0 under the shown linking order. Boundary: union(1,1) changes nothing; n=0 has zero components; invalid element indices reject.

## G — Baseline and optimized approaches

Graph search answers connectivity in O(n+m) for a static graph. DSU handles incremental edge additions without retaining every edge. Without compression, size linking has O(log n) worst-case find and supports simpler rollback. Full compression needs logging many parent changes to support rollback.

## H — Complexity

O(n) initialization/storage; m operations take O((n+m)α(n)) amortized with both heuristics. A single operation is not promised constant worst-case time. Iterative find uses O(1) auxiliary space.

## I — Recognition

Incremental undirected connectivity, Kruskal’s algorithm, merging equivalence classes and offline reverse deletions suggest DSU.

## J — Mistakes and failures

Do not link arbitrary vertices instead of roots, decrement component count for a redundant union, or use DSU for directed reachability. Rank is not exact postcompression depth.

## K — Practice

LC547 Number of Provinces, LC684 Redundant Connection and LC721 Accounts Merge are related practice (roughly 35/40/50 minutes). Metadata/access unverified; all Not Started.

## L — Worked reasoning

A repeated edge within a component has equal roots; returning false detects a redundant undirected connection without modifying sizes. Distinct roots certify that merging decreases the component count by exactly one.

## M — Exercises

7. Reproduce both ordinary cases and boundary cases above; derive the proof without reading it. Then solve the corresponding [exercise](../EXERCISES.md). [Separate answer](../SOLUTIONS.md#7-disjoint-sets).

## N — Interview checks

Why does compression preserve equivalence? It points to an ancestor in the same component. Why can a rank remain high after compression? It records prior balancing history.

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

[Previous lesson](../06-mo-compression/README.md) · [Next lesson](../08-ordered-multiset-treap/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
