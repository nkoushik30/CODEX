# Bubble, selection, insertion and halving-gap Shell sort

## A — Purpose and contract

These in-place comparison sorts expose basic loop invariants and tradeoffs. All accept non-null int arrays, sort ascending and mutate the supplied array; empty/single arrays need no movement. Bubble and insertion are stable under their strict greater-than move rules. Selection and Shell are generally unstable. Payload labels in stability traces are conceptual equal-key identities; observable object stability is tested separately with generic merge/library sorts.

## B — Invariant and correctness

Bubble: after a left-to-right pass, the largest remaining value is at end; sorted suffix grows. No swaps means every adjacent pair is ordered, so stop. Selection: before start, prefix contains the smallest values in order; scanning the suffix finds its minimum and swapping places the next correct value. Insertion: processed prefix is sorted; hold the next value and shift strictly larger predecessors to open its position. Shell performs insertion independently on gap-separated subsequences; each pass makes the array gap-sorted, and final gap1 guarantees ordinary sortedness. Long-distance moves do not imply equal-key stability.

## C — Model

```text
bubble:    move largest toward right boundary
selection: bring minimum to next left boundary
insertion: sorted prefix + held value + hole
Shell:     gap-sorted subsequences, gaps n/2,n/4,...,1
```

## D — Steps

Implement adjacent swaps and an early-exit flag for bubble; suffix minimum for selection; held-value/hole shifts for insertion; the same insertion stride with halving gaps for Shell. Never use subtraction as the comparison: direct int comparisons avoid overflow. Swaps/holding preserve the multiset; each invariant proves final order.

## E — Complete Java

[SortingAlgorithms.java](../examples/SortingAlgorithms.java): bubbleSort,selectionSort,insertionSort,shellSort. [SortingChecks.java](../tests/SortingChecks.java) compares all with Arrays.sort over random, sorted, reversed, equal and extreme ints. No timing benchmark is claimed; complexity follows operation bounds.

## F — Normal and boundary dry runs

Bubble normal[3,1,2]: pass swaps to[1,3,2] then[1,2,3]; next pass has no swap and stops. Tricky reverse[3,2,1] becomes[2,1,3] after first pass then[1,2,3], requiring quadratic-style swaps.

Selection normal[3,1,2]: select1→[1,3,2], select2→[1,2,3]. Tricky[2a,2b,1] first exchange gives[1,2b,2a], proving instability even though equal keys were not directly compared as out-of-order. Sorted input still scans every suffix.

Insertion normal[3,1,2]: hold1 shifts3→[1,3,2], hold2 shifts3→[1,2,3]. Tricky sorted[1,2,3] performs no shifts and linear comparisons; equal-key moves use strict>, retaining earlier equals.

Shell normal[4,1,3,2]: gap2 inserts3 before4→[3,1,4,2]; gap1 yields[1,2,3,4]. Tricky[2a,3,1,2b]: gap2 creates[1,2b,2a,3], then gap1 retains reversed equal2s, so unstable. Empty/single gap0 exits safely.

## G — Approaches

Repeated minimum extraction and adjacent interchange are easy but quadratic. Insertion is excellent for small/nearly sorted runs and is used inside larger hybrids. Shell reduces movement on many inputs but its bounds depend on the exact gap sequence. For large general inputs choose a guaranteed/expected O(n log n) method or the standard library.

## H — Complexity

Bubble Θ(n) already sorted with early exit, O(n²) worst. Selection Θ(n²) comparisons even sorted, O(n) swaps. Insertion Θ(n) sorted, O(n+I) shifts/comparisons relative to inversion count I, O(n²) worst. Halving-gap Shell has O(n²) worst bound; sorted input still visits O(n log n) gap positions. All four use O(1) auxiliary storage. Mutation and stability are independent properties.

## I — Recognition

Small/nearly sorted online prefixes suggest insertion. Teaching swap invariants suggests bubble/selection. If memory is tight but worst-case time matters, heap sort provides a stronger bound than these elementary methods. Do not choose solely by a familiar name.

## J — Common mistakes

Do not overwrite held insertion data, use>=and break stable tie order, claim selection adaptive on sorted input, call every Shell sequence O(n log n), or assume in-place means stable. Distinguish comparisons from swaps and sorted-output length from original array size.

## K — Practice

[912. Sort an Array](https://leetcode.com/problems/sort-an-array/) (reported Medium) is a final efficient-sort target; elementary quadratic variants are educational references and may be unsuitable for large inputs. [147. Insertion Sort List](https://leetcode.com/problems/insertion-sort-list/) (Medium) adapts insertion to nodes. Metadata/access unverified; Recommended,30–40 minutes; Not Started. Original small-array exercises directly test these implementations.

## L — Worked task

Sort[3,1,2] under all four invariants and compare the same final[1,2,3] with different movement histories. A correct final order alone does not establish stability: the labeled selection/Shell counterexamples show why associated records must be tracked to assess equal-key order.

## M — Exercises

1. Implement/compare the four algorithms with a trusted sort and prove their invariants.
2. Trace stability counterexamples and count sorted-versus-reversed insertion/bubble work. [Answers](../SOLUTIONS.md).

## N — Interview checks

Why early exit valid? No adjacent inversion remains. Why insertion stable? Only strictly larger keys shift. Why Shell unstable? Distant shifts cross equal keys. Why selection always quadratic comparisons? Each suffix is fully scanned regardless of order.

## O — Revision and references

Remember invariant, strictness, domain, mutation and real gap sequence. Code/proofs are original; related [Princeton/Java references](../../research/source-checks.json) retrieved2026-12-09. [Research limits](../../REFERENCES.md).

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Solutions](../SOLUTIONS.md) · [Handbook](../../README.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [147. Insertion Sort List](https://leetcode.com/problems/insertion-sort-list/) | Medium | Linked List, Sorting | Recommended | 40 min | [Three prompts](../../PRACTICE_HINTS.md#147) | Not Started |
| [169. Majority Element](https://leetcode.com/problems/majority-element/) | Easy | Array, Hash Table, Divide and Conquer, Counting, Sorting, Boyer-Moore Voting | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#169) | Not Started |
| [56. Merge Intervals](https://leetcode.com/problems/merge-intervals/) | Medium | Array, Sorting, Quick Sort | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#56) | Not Started |

[Previous lesson](../../07-searching/06-matrix-search/README.md) · [Next lesson](../02-merge-stability/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
