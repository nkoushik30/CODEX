# Merge-based inversion and reverse-pair counting

## A — Purpose and contract

Count original index pairs i<j satisfying a[i]>a[j] (inversions) or a[i]>2*a[j] (reverse pairs). These are different relations, especially with negatives. Methods clone input and return long without mutation; internal halves are sorted for cross counting. Empty/single count0. A conventional int judge result is checked when narrowed.

## B — Invariant and correctness

Every original index pair is wholly in left, wholly in right, or crosses the recursive split, disjoint categories. Recursive calls count the first two. With sorted halves, for each left value a monotone right pointer includes exactly the right values satisfying the relation; add right−middle. Increasing left values cannot decrease the eligible right prefix. For reverse comparison promote before2*value to avoid int overflow. Merge preserves sortedness for the caller. Cross counts must be computed even if concatenated halves already look sorted: negative values can satisfy a[i]>2*a[j] without an ordinary inversion.

## C — Model

```text
split: original-index left | original-index right
count inside both + all valid cross pairs -> disjoint exhaustive total
[-4] | [-3]: ordinary -4>-3 false, reverse -4>-6 true
```

## D — Steps

Clone/allocate one buffer, recurse, scan cross pairs with a monotone right pointer, then merge only if ordinary half-boundary order requires it. Reuse canonical stable int merge. Count arithmetic uses long and threshold2L*right is safe for any int value. Do not infer reverse count0 from sorted input.

## E — Complete Java

[OrderPairCounts.java](../examples/OrderPairCounts.java), using [SortingAlgorithms.merge](../examples/SortingAlgorithms.java). [PartitionPairChecks.java](../tests/PartitionPairChecks.java) independently enumerates every i<j for both relations, checks unchanged input and numeric extremes. Compile all chapter examples/tests together; this explicit dependency is included by root verification.

## F — Normal and boundary dry runs

Inversions normal[2,4,1,3,5]: qualifying(2,1),(4,1),(4,3),total3. Tricky equal[2,2] has0 because comparison is strict; reverse sorted[3,2,1] gives3, empty0.

Reverse normal[1,3,2,3,1]: each of the two3s with final1 qualifies, total2. Tricky already sorted[-4,-3] gives1 because−4>−6, while inversion count0. [MAX,MIN] comparison uses2L*MIN=−4294967296 and qualifies safely; int doubling would wrap. These outputs are actual executed fixtures.

## G — Approaches

Brute O(n²) pairs is the direct reference and fine for tiny inputs. Merge counting O(n log n) exploits sorted halves; Fenwick/compressed-order structures offer another O(n log n) approach with rank/threshold care. Prefix sums alone do not count these value-order relations. Sorting original input before counting would lose original i<j relationships.

## H — Complexity

O(n log n) time/O(n) arrays plus O(log n) recursion, O(1) scalar output. Cross scan O(length) per recursion level. Maximum number n(n−1)/2 fits long for int-indexed arrays but may exceed int. Cloning is included and preserves caller order. Sorted boundary can skip merging, not reverse counting.

## I — Recognition

“How many out-of-order index pairs” suggests merge/Fenwick counting. A scaled value relation needs threshold promotion and separate proof. “Count smaller after each position” asks per-index counts rather than one total and requires extra output bookkeeping.

## J — Common mistakes

Do not sort caller input silently, double an int before casting, include equal pairs in strict inversions, reset the right pointer for every left value (quadratic), or use an ordinary-sorted shortcut before reverse cross counting. Distinct recursive categories prevent double counting.

## K — Practice

[493. Reverse Pairs](https://leetcode.com/problems/reverse-pairs/) (reported Hard), [315. Count of Smaller Numbers After Self](https://leetcode.com/problems/count-of-smaller-numbers-after-self/) (Hard), plus original total-inversion exercises. Official metadata/access unverified. Must Do493, Recommended315 extension;50 minutes each; Not Started.315 needs per-index bookkeeping not returned by this total-count API.

## L — Worked task

Local493 summary[2,4,3,5,1] gives3 pairs:4/1,3/1,5/1. Value2 with1 does not qualify because2>2 is false. This strict boundary and[-4,-3] separate the task from ordinary inversion counting; all are checked by direct original-index enumeration.

## M — Exercises

1. Implement both counts without mutation and compare every small pair directly.
2. Explain negative sorted reverse pairs and threshold overflow, then demonstrate why cross counting precedes any merge-skip optimization. [Answers](../SOLUTIONS.md).

## N — Interview checks

Why sorted halves? Eligible right values form a prefix. Why no double counting? Pair categories are disjoint by split. Why long? Pair count can be quadratic. Why can sorted negatives have reverse pairs? Scaling changes the relation.

## O — Revision and references

Write the exact pair predicate and original-index partition before optimization. Merge reference retrieved2026-12-09; [receipt](../../research/source-checks.json). Counting derivation/code original.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Solutions](../SOLUTIONS.md) · [Handbook](../../README.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [315. Count of Smaller Numbers After Self](https://leetcode.com/problems/count-of-smaller-numbers-after-self/) | Hard | Binary Indexed Tree, Segment Tree, Array, Binary Search, Divide and Conquer, Ordered Set, Treap, Merge Sort | Must Do | 65 min | [Three prompts](../../PRACTICE_HINTS.md#315) | Not Started |
| [493. Reverse Pairs](https://leetcode.com/problems/reverse-pairs/) | Hard | Binary Indexed Tree, Segment Tree, Array, Binary Search, Divide and Conquer, Ordered Set, Treap, Merge Sort | Advanced | 65 min | [Three prompts](../../PRACTICE_HINTS.md#493) | Not Started |
| [169. Majority Element](https://leetcode.com/problems/majority-element/) | Easy | Array, Hash Table, Divide and Conquer, Counting, Sorting, Boyer-Moore Voting | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#169) | Not Started |

[Previous lesson](../05-distribution-sorts/README.md) · [Next lesson](../07-java-selection/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
