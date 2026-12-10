# Square root decomposition

## A — Purpose and contract

SqrtSum supports point assignment and half-open range sums. Store a copied array and each block’s sum. Width is max(1,floor(sqrt(n))); empty arrays are valid. Values, differences and accumulated sums must fit long.

## B — Invariant and correctness

Each block sum always equals the sum of its member elements. Assignment adjusts exactly its block by new−old. A query consumes a partial prefix, complete blocks and a partial suffix; these intervals are disjoint and partition the requested range.

## C — State diagram

```text
a=[1,2 | 3,4 | 5,6 | 7,8 | 9]
width2; block sums=[3,7,11,15,9]
```

## D — Algorithm steps

Build block sums in one pass. For set, adjust the affected block and stored element. For query, scan until aligned, take full blocks while possible, then scan the remaining tail.

## E — Java implementation

[RangeStructures.java](../examples/RangeStructures.java) contains the complete implementation and demonstration main. Compile this source independently with Java 17 if you later choose to execute it. No new compilation or tests were run.

## F — Two normal and boundary dry runs

For [1..9], sum[1,8)=2+7+11+15=35. After set(4,10), the third block becomes 16 and sum[4,7)=10+6+7=23. Boundary: [n,n) is zero; a singleton block works; an incomplete last block never reads past n; empty input has no update index.

## G — Baseline and optimized approaches

A direct scan has no block metadata and costs O(n). A segment tree improves asymptotic query cost but is more complex. Sqrt decomposition is useful when per-block summaries are easy to maintain or rebuild.

## H — Complexity

O(n) build and storage, O(1) assignment, O(B+n/B) worst-case range query with block width B, minimized near sqrt(n). The block metadata alone is O(n/B), while copied elements are O(n).

## I — Recognition

Use for moderate constraints or custom block summaries whose operations are simpler than a recursive tree.

## J — Mistakes and failure modes

Handle a partial final block and empty n when choosing width. Do not count a full block unless it fits completely in the requested range. Replacement must subtract the old value.

## K — Practice

LC307 is a related point-assignment/range-sum exercise; compare Fenwick and segment-tree tradeoffs before choosing an interface. Metadata/access unverified; Not Started.

## L — Worked reasoning

For [1,8), index1 is the unaligned prefix. Indices2..7 make three complete blocks. Their sums plus 2 total35, without double counting boundaries.

## M — Exercises

5. Reproduce the operations above, draw the state after each update, and explain the boundary contracts. Then solve the variant in [separate exercises](../EXERCISES.md). [Answers](../SOLUTIONS.md#5-sqrt-decomposition).

## N — Interview checks

Why choose sqrt(n)? Minimize B+n/B. When would a different B help? Workload ratios and operation constants can favor another block width.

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

[Previous lesson](../04-sparse-table/README.md) · [Next lesson](../06-mo-compression/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
