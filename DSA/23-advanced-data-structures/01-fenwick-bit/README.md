# Fenwick tree / binary indexed tree

## A — Purpose and contract

Point increments and prefix/range sums over a fixed array. Fenwick tree and binary indexed tree name the same structure. Ranges are zero-based half-open; internal indices are one-based. All arithmetic must fit signed long. This is a commutative additive group: subtraction permits prefix differences.

## B — Invariant and correctness

Internal cell bit[p] stores the sum of indices p−lowbit(p)+1 through p in one-based coordinates. A prefix query repeatedly removes the lowest set bit, visiting disjoint adjacent blocks covering exactly the requested prefix. An update adds the delta to every ancestor block containing its position. Linear construction first completes each cell from earlier blocks and then forwards it to its parent.

## C — State diagram

```text
bit[1]=a0; bit[2]=a0+a1; bit[3]=a2; bit[4]=a0+a1+a2+a3
```

## D — Algorithm steps

Build cells in increasing order and forward each completed cell to p+lowbit(p). For add(i,d), start at i+1 and advance by lowbit. For prefix(end), start at end and subtract lowbit until zero. Return prefix(r)−prefix(l) for a range.

## E — Java implementation

[RangeStructures.java](../examples/RangeStructures.java) contains the complete implementation and demonstration main. Compile this source independently with Java 17 if you later choose to execute it. No new compilation or tests were run.

## F — Two normal and boundary dry runs

Array [2,1,3,4] builds bit[1..4]=[2,3,3,10]. Query [1,4) returns 10−2=8. After add(1,5), bit[2]=8 and bit[4]=15; query [0,2)=8. Boundary: prefix(0)=0; sum(2,2)=0; an empty tree accepts only empty queries and rejects updates.

## G — Baseline and optimized approaches

A direct array has O(1) updates and O(n) range queries. Prefix sums have O(n) rebuild after an update. Fenwick balances both at logarithmic cost. A segment tree also supports monoids without invertible prefix subtraction.

## H — Complexity

O(n) construction/storage; O(log n) update/query, O(1) auxiliary query space and no recursion.

## I — Recognition

Interleaved point increments and additive range queries, inversion counting after compression, and dynamic frequencies suggest this tree.

## J — Mistakes and failure modes

Never begin the update loop at internal index zero: lowbit(0)=0 would not progress. A replacement requires delta=new−old. Prefix differences do not automatically support min/max. A lower-bound-by-frequency extension needs nonnegative frequencies and is not implemented here.

## K — Practice

LC307 Range Sum Query—Mutable is related (Medium; about 40 minutes). LC315 Count of Smaller Numbers After Self adds reverse traversal and compression (Hard; about 60 minutes). Metadata/access unverified; all Not Started.

## L — Worked reasoning

For end=3 (binary 11), remove lowbit 1 then 2. Cells 3 and 2 represent [2,3) and [0,2), so their sum is 3+3=6. The disjoint partition explains both correctness and logarithmic traversal.

## M — Exercises

1. Reproduce the operations above, draw the state after each update, and explain the boundary contracts. Then solve the variant in [separate exercises](../EXERCISES.md). [Answers](../SOLUTIONS.md#1-fenwick-bit).

## N — Interview checks

Why are one-based indices useful? The lowest set bit gives an aligned block size. Why can negative values be summed? Addition/inversion still work; only optional frequency-search extensions need monotonic prefixes.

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

[Previous lesson](../../22-mathematics/09-exact-geometry/README.md) · [Next lesson](../02-segment-lazy/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
