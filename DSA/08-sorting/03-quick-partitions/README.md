# Quicksort, Lomuto/Hoare/three-way partitions and random pivots

## A — Purpose and contract

Partitions divide values but do not necessarily fully sort either side. Lomuto returns a final pivot index; our Hoare returns a split boundary; three-way returns an inclusive equal-value band. Their recursion ranges are different. All methods mutate int arrays, accept duplicates, and validate explicit nonempty partition bounds. Whole-array quicksort accepts empty input.

## B — Invariant and correctness

Lomuto maintains≤pivot before boundary and>pivot between boundary/scan; scanning and a final pivot swap put pivot in its final rank. Hoare scans inward until left value≥pivot and right value≤pivot, swaps misplaced values, and returns on crossing; left partition≤pivot/right≥pivot, but split value need not be pivot. Three-way maintains< before less,= between less/scan, unknown scan..greater,> after greater; swapping from the right does not advance scan because incoming is unclassified. Quicksort induction sorts remaining unsorted regions. Recurse into only the smaller side, iterate the larger, bounding stack depth even under bad partitions.

## C — Model

```text
Lomuto: [<= | pivot | >] -> recurse excluding pivot
Hoare:  [<= pivot | >= pivot] -> recurse [low,split],[split+1,high]
3-way:  [< | = | >] -> recurse only outside equal band
```

## D — Steps

Use last-value pivot for Lomuto, middle-value pivot for Hoare, captured pivot value for three-way. Randomized sort selects an index with seeded SplittableRandom and uses three-way bands. Choosing smaller recursion is independent of random pivot quality. This implementation is unstable; distant swaps can reorder equal identities. Hoare source semantics here differ from variants that finally place a pivot and return its rank.

## E — Complete Java

[PartitionSorts.java](../examples/PartitionSorts.java) contains every partition and three full quicksorts. [PartitionPairChecks.java](../tests/PartitionPairChecks.java) verifies regional inequalities, permutation/outside preservation and Hoare progress. [SortingChecks.java](../tests/SortingChecks.java) compares outputs and handles100,000 equals plus sorted worst-pivot Lomuto data without linear call-stack depth.

## F — Normal and boundary dry runs

Lomuto normal[4,2,5,1,3],pivot3: accepted2 then1 move left; final swap gives[2,1,3,4,5], pivot index2. Sort[2,1] to[1,2], right[4,5] already ordered. Tricky all2s selects the final index each time under≤, producing quadratic work, but smaller-side recursion stays bounded.

Hoare normal same input,pivot5 returns split3 and[4,2,3,1,5]; split value1 is not pivot5. Recursive ranges0..3 and4..4 produce sorted output. Tricky[2,2] swaps equal endpoints then crosses and returns0, so both recursive pieces shrink; using Lomuto exclusion ranges would be wrong for general Hoare results.

Three-way normal same input,pivot3 gives[2,1,3,5,4], equal[2,2]; sort outer pieces. Tricky[2,2,2],pivot2 gives equal[0,2] and no recursive outer work. A pivot absent from the explicit range can yield an empty equal band; quicksort always chooses a present pivot.

Random normal[3,1,3,2,3,0],seed42: actual pivot indices5/value0→[0,3,2,3,1,3],equal[0,0]; range1..5 pivot2/value2→[0,1,2,3,3,3],equal[2,2]; range3..5 pivot3/value3→equal[3,5]. Tricky all equal forms one band regardless of selected index; empty/single makes no random partition call. These seed traces were executed locally.

## G — Approaches

Lomuto is simple but performs poorly on sorted/equal last-pivot data. Hoare often reduces swaps and splits equals better. Three-way is useful for many duplicates. Random pivots give expected balance under a uniform random-choice model, not deterministic protection against every pivot sequence. Heap/introspective fallback supplies a stronger worst bound; OpenJDK's primitive sort is more elaborate than this teaching quicksort.

## H — Complexity

Each partition O(length)/O(1). Comparison quicksort average/expected O(n log n) under appropriate pivot assumptions, worst O(n²). Random three-way processes all-equal input O(n). Smaller-side recursion gives O(log n) stack for all three variants even when time is quadratic. Fixed seeds are reproducible; probabilistic claims refer to the random-choice model, not a universal guarantee for one seed. Generic stability is not promised.

## I — Recognition

In-place comparison sorting with ordinary memory locality suggests quicksort; high duplicate counts suggest equal bands. A partition-based selection task needs only one region, unlike full sorting. A final pivot rank and an arbitrary Hoare split cannot be interchanged.

## J — Common mistakes

Do not skip classifying a right-swapped value, recurse over the equal band, mix Hoare/Lomuto ranges, rely on randomization for guaranteed worst-case time, or call an array-mutating recursive method O(1) total space. Compare values safely, not by overflowing differences.

## K — Practice

[912. Sort an Array](https://leetcode.com/problems/sort-an-array/) (reported Medium), [215. Kth Largest Element in an Array](https://leetcode.com/problems/kth-largest-element-in-an-array/) (Medium), [75. Sort Colors](https://leetcode.com/problems/sort-colors/) (Medium). Official metadata/access unverified. Must Do912/215, Recommended75;35–40 minutes; Not Started.215/75 have existing dedicated array implementations and different exact output/domain contracts.

## L — Worked task

For the Hoare normal trace, split3/value1 shows why “return index of pivot” is an incorrect API description. Correct left0..3 still contains4,2,3,1 and requires sorting; excluding index3 as though finalized could leave1 misplaced. Regional guarantees, not the function's name, determine recursion.

## M — Exercises

1. Check every partition's region/permutation/outside invariants on short subranges and compare all quicksort outputs with a library sort.
2. Trace actual seeded random bands and prove smaller-side stack depth separately from expected comparison work. [Answers](../SOLUTIONS.md).

## N — Interview checks

Why not advance after a greater swap? New value remains unknown. Why smaller recursion? Its size at most halves along stacked frames. Why duplicates can be quadratic in Lomuto? Each equal goes to≤side. Why random not a guarantee? Unbalanced pivot choices remain possible.

## O — Revision and references

Write the returned partition contract and exact recursive ranges before coding. Princeton Quick/Quick3way and OpenJDK primitive sort sources retrieved2026-12-09; [receipts](../../research/source-checks.json). Variants/code/proofs original.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Solutions](../SOLUTIONS.md) · [Handbook](../../README.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [169. Majority Element](https://leetcode.com/problems/majority-element/) | Easy | Array, Hash Table, Divide and Conquer, Counting, Sorting, Boyer-Moore Voting | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#169) | Not Started |
| [56. Merge Intervals](https://leetcode.com/problems/merge-intervals/) | Medium | Array, Sorting, Quick Sort | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#56) | Not Started |
| [315. Count of Smaller Numbers After Self](https://leetcode.com/problems/count-of-smaller-numbers-after-self/) | Hard | Binary Indexed Tree, Segment Tree, Array, Binary Search, Divide and Conquer, Ordered Set, Treap, Merge Sort | Must Do | 65 min | [Three prompts](../../PRACTICE_HINTS.md#315) | Not Started |

[Previous lesson](../02-merge-stability/README.md) · [Next lesson](../04-heap-sort/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
