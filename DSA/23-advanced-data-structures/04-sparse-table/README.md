# Static sparse tables and idempotent range queries

## A — Purpose and contract

SparseMin answers static range minima over [l,r). Empty queries return OptionalLong.empty. Inputs are copied; no updates are offered. The overlapping O(1) formula relies specifically on idempotence, such as min, max or GCD.

## B — Invariant and correctness

Table[k][i] is the minimum of the block of length 2^k starting at i. Build it from two adjacent half-blocks. For a nonempty interval choose k=floor(log2(length)); blocks starting at l and ending at r cover the whole interval, possibly with overlap. Repeating elements cannot change min, so the minimum of these two blocks is exact.

## C — State diagram

```text
a=[5,2,7,1,3]
k0:5,2,7,1,3
k1:2,2,1,1
k2:1,1
```

## D — Algorithm steps

Precompute integer floor logs. Copy the level-zero array. Build every valid power-of-two block. On a query use min(table[k][l],table[k][r−2^k]). Return empty explicitly when l=r.

## E — Java implementation

[RangeStructures.java](../examples/RangeStructures.java) contains the complete implementation and demonstration main. Compile this source independently with Java 17 if you later choose to execute it. No new compilation or tests were run.

## F — Two normal and boundary dry runs

For [5,2,7,1,3], query [1,5) uses length4 and returns min(2,7,1,3)=1. Query [0,3) uses length2 blocks [0,2) and [1,3), returning min(2,2)=2 despite overlap. Boundary: a singleton returns its element, empty input only permits an empty query, and an empty range has no minimum.

## G — Baseline and optimized approaches

Scanning needs O(length) per query. A segment tree uses O(n) memory and supports updates at O(log n). Sparse tables trade O(n log n) memory/preprocessing for constant-time static idempotent queries. Nonoverlapping binary decomposition can answer sums in O(log n), but this implementation is for minima.

## H — Complexity

O(n log n) preprocessing/storage; O(1) query and auxiliary space. There is no recursion. The table uses only valid starting positions for each level.

## I — Recognition

Static RMQ with many queries, often after an Euler-tour LCA reduction, suggests a sparse table.

## J — Mistakes and failure modes

Do not apply the overlapping formula to sum: an overlapping element would count twice. Avoid floating logarithms at exact powers of two. Distinguish an empty answer from Long.MAX_VALUE, which can be a genuine array element.

## K — Practice

Original static RMQ tasks below; compare Chapter 13 LCA/Euler tours. Practice status Not Started; no official-source verification claimed.

## L — Worked reasoning

For length3, 2^1=2. The left block covers positions 0,1 and the right covers 1,2. Their union is the query interval. min(x,x)=x makes the duplicated middle harmless, whereas sum(x,x)=2x would not.

## M — Exercises

4. Reproduce the operations above, draw the state after each update, and explain the boundary contracts. Then solve the variant in [separate exercises](../EXERCISES.md). [Answers](../SOLUTIONS.md#4-sparse-table).

## N — Interview checks

Why is associativity alone insufficient for overlapping blocks? It permits regrouping, not duplicate removal. How would an update affect preprocessing? It may invalidate O(n log n) entries in a naive rebuild.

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

[Previous lesson](../03-persistent-sums/README.md) · [Next lesson](../05-sqrt-decomposition/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
