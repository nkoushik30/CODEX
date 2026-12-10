# Heap sort and constant-workspace worst-case bounds

## A — Purpose and contract

A max heap places each parent≥its children. Its root is the greatest remaining value, so exchanging it with the last heap element grows an ascending sorted suffix. This array implementation uses0-based children2r+1/2r+2, mutates input, needs O(1) workspace and is generally unstable. Empty/single arrays return safely.

## B — Invariant and correctness

Bottom-up build visits internal nodes from last parent backward; children already root valid subheaps, so sifting the parent restores its subtree. During extraction, heap prefix satisfies parent≥children and suffix contains the largest values in final order. Move root to the suffix boundary, then sift the replacement down choosing the larger child. Once parent≥that child it dominates both; otherwise swapping repairs the current level and continues only the affected branch. Induction proves final sorted order.

## C — Model

```text
array [4,2,3,1] as max heap
       4
      /      2   3
    /
   1
extract root into sorted suffix; repair only one downward path
```

## D — Steps

Build from n/2−1 down to0. For each end n−1..1 swap root/end and sift within size=end. Guard root<size/2 before calculating children, keeping arithmetic/index bounds safe. This source returns early on equal-or-larger parent; equality may still move identities during root/end exchanges, so not stable.

## E — Complete Java

[SortingAlgorithms.java](../examples/SortingAlgorithms.java): heapSort/sift. [SortingChecks.java](../tests/SortingChecks.java) compares heap output against Arrays.sort, including all extremes, empty/equal/reverse data. No auxiliary heap collection is used; array positions themselves store the heap.

## F — Normal and boundary dry runs

Normal[4,1,3,2]: build sifts parent1 to2, heap[4,2,3,1]. Extract4: swap→[1,2,3,4],sift→[3,2,1,4]. Extract3→[2,1,3,4] after repair; extract2→[1,2,3,4]. Tricky all[2,2,2] needs no downward swaps but root/end exchanges still occur; values remain sorted and equal identities need not. Empty build starts at−1 and extraction at−1, so neither loop dereferences.

## G — Approaches

Repeated unsorted maximum scans cost O(n²). Building by repeated heap insertion O(n log n), while bottom-up build is O(n). Merge gives stable sorting with O(n) buffer; randomized quicksort often has favorable locality but quadratic worst time. Heap sort provides an O(n log n) worst bound with O(1) auxiliary storage, sacrificing stability and often locality.

## H — Complexity

Bottom-up build O(n): most nodes have small height and total sift-height sum is linear. Extraction at most O(log n) each, O(n log n) worst time. Some equal-value inputs terminate sifts early, so do not claim this code always performs Θ(n log n) work on every input. Workspace O(1), no recursion; output reuses input.

## I — Recognition

Need a deterministic worst bound and strict constant workspace? Heap sort is a candidate. Need stable equal records or run adaptation? Choose a different algorithm/library path. A priority queue is related but supports ongoing operations rather than one full static sort.

## J — Common mistakes

Do not mix1-based formulas with0-based storage, include sorted suffix in later sifts, compute child indices before confirming a child exists, or promise stability from a heap order that says nothing about equal identities. Build complexity is not n independent log n heights.

## K — Practice

[912. Sort an Array](https://leetcode.com/problems/sort-an-array/) (reported Medium), [215. Kth Largest Element in an Array](https://leetcode.com/problems/kth-largest-element-in-an-array/) (Medium). Metadata/access unverified. Must Do912, Recommended215 alternate;35 minutes each; Not Started. A top-k heap can avoid fully sorting when output only needs k values.

## L — Worked task

Local912 summary[5,2,3,1] becomes a max heap then emits5,3,2,1 into right-to-left final positions, giving[1,2,3,5]. Root/extract invariant establishes both permutation preservation and sorted suffix order, rather than merely observing a correct example.

## M — Exercises

1. Implement heap build/extraction and compare with a library on all small shapes.
2. Prove O(n) build by counting nodes at each height; trace empty/equal/extreme values. [Answers](../SOLUTIONS.md).

## N — Interview checks

Why max heap for ascending? Extract largest into the rightmost open slot. Why build linear? Many leaves/short subtrees. Why unstable? Distant root/end swaps can cross equal keys. Why no recursion space? Sift is iterative.

## O — Revision and references

Separate heap-prefix and sorted-suffix invariants. Princeton Heap and OpenJDK fallback source retrieved2026-12-09; [receipts](../../research/source-checks.json). Our0-based implementation/proof is original.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Solutions](../SOLUTIONS.md) · [Handbook](../../README.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [912. Sort an Array](https://leetcode.com/problems/sort-an-array/) | Medium | Array, Divide and Conquer, Bucket Sort, Counting Sort, Radix Sort, Sorting, Heap (Priority Queue), Merge Sort | Recommended | 40 min | [Three prompts](../../PRACTICE_HINTS.md#912) | Not Started |
| [169. Majority Element](https://leetcode.com/problems/majority-element/) | Easy | Array, Hash Table, Divide and Conquer, Counting, Sorting, Boyer-Moore Voting | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#169) | Not Started |
| [56. Merge Intervals](https://leetcode.com/problems/merge-intervals/) | Medium | Array, Sorting, Quick Sort | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#56) | Not Started |

[Previous lesson](../03-quick-partitions/README.md) · [Next lesson](../05-distribution-sorts/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
