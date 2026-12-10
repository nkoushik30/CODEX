# Divide/conquer contracts, recursive binary search, merge and quicksort

## A — Purpose and contract

Divide/conquer requires smaller subproblems, a correct solve rule and a combine step. Balanced sum, binary search, merge sort and quicksort all divide, but their branching/work/space differ. Canonical sources already taught in Searching/Sorting are reused with their actual contracts. No duplicate alternative with conflicting pivot semantics is introduced.

## B — Invariant and correctness

Balanced sum splits half-open input into disjoint ranges covering the whole; induction on length proves child sums combine correctly. Recursive binary retains the bound partition and solves only one half. Merge sorts both halves then combines their ordered fronts. Quicksort first partitions by value, then sorts appropriate regions; combine may be implicit because partition already orders the regions relative to each other. Hoare split, Lomuto pivot and equal bands require different recursive ranges. Correctness induction requires every retained subproblem shrink.

## C — Model

```text
sum:    split indices -> solve both -> add
binary: compare mid -> retain one range -> return boundary
merge:  split indices -> sort both -> merge
quick:  partition values -> sort outer regions -> already ordered together
```

## D — Steps

Specify valid half-open/inclusive ranges per source, base length<2 or empty boundary, child progress and combine contract. Keep logical recursion-tree time separate from actual smaller-side quicksort call stack. Matrix/search/frequency/sorting preconditions from canonical lessons remain binding.

## E — Complete Java

[RecursionLab.divideSum](../examples/RecursionLab.java); [SearchExtensions.recursiveBinaryFirst](../../07-searching/examples/SearchExtensions.java); [SortingAlgorithms.mergeSort/stableMerge](../../08-sorting/examples/SortingAlgorithms.java); [PartitionSorts](../../08-sorting/examples/PartitionSorts.java). Their independent suites and paired detailed lessons are included in root Java17 validation. Shared legacy SearchAlgorithms.mergeSort remains for existing tests and is not mistaken for new coverage.

## F — Normal and boundary dry runs

Sum normal[3,−2,4]: solve[0,1)=3 and[1,3)=2, combine5. Tricky empty0/singleton its value, with O(log n) balanced depth rather than one frame per element.

Recursive binary normal[1,2,2,2,5],2 follows[0,5)→[0,2)→[0,1)→[1,1),return1 after equality. Tricky empty boundary0 but exact result−1; a missing insertion boundary is not a match.

Merge normal[3]|[1,2] combines1,2,3; tricky key ties take left and sorted halves skip merge. Quick normal Lomuto[4,2,5,1,3] partitions[2,1,3,4,5] at pivot2, then sorts outer pieces; tricky all equal three-way uses one entire equal band, while Lomuto time can degenerate. Full matched variant traces are in [Sorting](../../08-sorting/03-quick-partitions/README.md).

## G — Approaches

Linear iteration is simpler and O(1) control storage for one sum; balanced recursion is useful to illustrate parallel/structural decomposition. Binary search has one child, merge both with linear combine, quick data-dependent parts. Recursion alone does not establish a performance advantage; the split/combine work does.

## H — Complexity

Balanced sum O(n) time/O(log n) frames, binary O(log n) time/frames, merge worst O(n log n) time/O(n) buffer+log stack. Quicksort balanced/expected n log n but worst n²; canonical smaller-side recursion bounds stack O(log n) even bad partitions. Explicit immutable output/typed buffer/comparator costs follow shared contracts.

## I — Recognition

Disjoint subranges and a known combine suggest divide/conquer. Search often discards one half, while enumeration branches over almost-full remaining inputs; similar source structure can hide different recurrences. Shared preconditions determine safe elimination.

## J — Common mistakes

Do not recurse on unchanged bounds, mix inclusive/half-open lengths, omit a combine term, call every two-child algorithm exponential, or treat Hoare split as final pivot. Count helper recursion and buffers, not only the public entry method.

## K — Practice

[704. Binary Search](https://leetcode.com/problems/binary-search/) (reported Easy), [912. Sort an Array](https://leetcode.com/problems/sort-an-array/) (Medium), [493. Reverse Pairs](https://leetcode.com/problems/reverse-pairs/) (Hard). Metadata/access unverified. Must Do704/912, Recommended493;20–50 minutes; Not Started. Canonical worked implementations/metadata live in their corresponding chapters.

## L — Worked task

Why reverse-pair merge counts work: original index split partitions every pair into left/right/cross categories, recursive halves count internal pairs and sorted halves count cross pairs before merging. This is divide/conquer with nontrivial combine information, already fully implemented/tested in [OrderPairCounts](../../08-sorting/examples/OrderPairCounts.java). Mere final sorting would lose original index semantics.

## M — Exercises

1. Derive split/base/combine and recurrence from each canonical source; compare outputs with independent scans/sorts.
2. Explain why Quick's partition-before-recursion differs from Merge's combine-after-recursion, including tie/stack policies. [Answers](../SOLUTIONS.md).

## N — Interview checks

Why sum balanced depth logarithmic? Each range roughly halves. Why merge buffer? Protect unread elements. Why quick combine cheap? Partition orders regions by value. Why shared source? One canonical contract remains testable instead of drifting copies.

## O — Revision and references

Prove smaller subproblem, correct subanswers and correct composition. Princeton Merge/Quick and CP binary references retrieved2026-12-09; [receipts](../../research/source-checks.json). Explanations original.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Solutions](../SOLUTIONS.md) · [Handbook](../../README.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [344. Reverse String](https://leetcode.com/problems/reverse-string/) | Easy | Two Pointers, String | Recommended | 25 min | [Three prompts](../../PRACTICE_HINTS.md#344) | Not Started |

[Previous lesson](../04-pick-not-pick/README.md) · [Next lesson](../06-iteration-stack/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
