# Merge sort, observable stability, workspace and adaptation

## A — Purpose and contract

Merge sort recursively sorts halves and stably combines them. The canonical int method mutates input using one O(n) buffer; generic stableMerge(T[],Comparator) sorts records with observable identities. Both skip merging when sorted halves already meet in order. Comparator must be non-null, consistent/transitive and valid for every supplied element; caller arrays are non-null.

## B — Invariant and correctness

Induction: singletons sorted; recursive halves sorted; merge repeatedly takes the smallest front and maintains a sorted written prefix. On equal keys take from the left, preserving original cross-half order; induction preserves within-half order, proving stability. If left maximum≤right minimum, concatenation is already sorted and skipping merge preserves stability. Allocation of a separate buffer prevents unread data corruption. “Mutates input” describes output placement, not O(1) workspace.

## C — Model

```text
[3] [1,2] -> compare fronts ->1,2,3
[2a] [1b,2c] ->1b,2a,2c  (left wins equal2)
ordered halves [1,2] [3,4] -> no merge needed
```

## D — Steps

Allocate buffer once; recurse on half-open[low,high); return for length<2; after both halves sorted check their meeting boundary; otherwise merge into buffer and copy the interval back. Generic code clones the typed array for a T[] buffer, avoiding unsafe generic-array casts. The public int merge helper is shared by pair counting and assumes distinct sufficient buffer and already-sorted valid halves.

## E — Complete Java

[SortingAlgorithms.java](../examples/SortingAlgorithms.java): mergeSort/mergeRange/merge and stableMerge/stableRange. [JavaSortLab.java](../examples/JavaSortLab.java) supplies Entry(key,originalOrder). [SortingChecks.java](../tests/SortingChecks.java) checks sorted values and increasing originalOrder among equal-key records, plus a linear comparison bound on already sorted records.

## F — Normal and boundary dry runs

Normal[3,1,2] splits[3] and[1,2]; right halves already ordered, then merge takes1,2,3. Tricky equal records[2a,1b,2c]: merge right[1b,2c], then1b<2a, then2a ties2c and wins, output[1b,2a,2c]. Already sorted[1,2,3,4] skips every merge; empty/single returns without reading a boundary. Stability is checked through payload identities, not indistinguishable primitive duplicates.

## G — Approaches

Naive repeated insertion merge can become quadratic. Standard top-down/bottom-up merges use O(n) buffers for linear merges and O(n log n) total. Our ordered-halves optimization adapts fully sorted input to linear comparisons. Full natural-run TimSort adapts to broader run structure; we use/inspect the Java library for that algorithm rather than falsely calling this simpler skip optimization TimSort.

## H — Complexity

Worst O(n log n) time/O(n) buffer plus O(log n) recursion. On sorted input, the recursion tree has O(n) nodes and each internal node performs one boundary comparison, so Θ(n) time including allocation; output remains in the supplied array. Generic comparison cost multiplies operation count. Stable object sorting does not imply immutable objects or deep copies.

## I — Recognition

Stable equal-key records, predictable worst bounds and merge-based pair counting suggest merge sort. Very tight O(1) workspace suggests heap sort, while partially sorted object workloads often suit library adaptive stable sorting. External sorting uses the same merge idea with I/O-specific costs.

## J — Common mistakes

Do not take right on equal keys if promising stability, allocate new buffers at every comparison, overwrite unread data, call the buffer method constant-space, or confuse explicit tie-breakers with stability. A comparator including originalOrder makes keys unequal and does not itself test preservation of true comparator ties.

## K — Practice

[912. Sort an Array](https://leetcode.com/problems/sort-an-array/) (reported Medium), [148. Sort List](https://leetcode.com/problems/sort-list/) (Medium), [493. Reverse Pairs](https://leetcode.com/problems/reverse-pairs/) (Hard). Official metadata/access unverified. Must Do912, Recommended148/493;35/40/50 minutes; Not Started. Linked merge has different node/workspace mechanics.

## L — Worked task

Sort Entries[(2,0),(1,1),(2,2),(1,3)] by key only. Correct stable output[(1,1),(1,3),(2,0),(2,2)] retains identity order inside both equal groups. Generic stableMerge and Java object/library sorts are independently checked against this contract. A primitive-only array cannot reveal which equal value moved first.

## M — Exercises

1. Implement int/generic stable merge and test record identities with a key-only comparator.
2. Verify sorted input uses linear comparisons, then explain the difference from broader natural-run adaptation. [Answers](../SOLUTIONS.md).

## N — Interview checks

Why stable? Left wins ties at every merge. Why extra space? Buffer separates output from unread inputs. Why adaptive sorted case? Ordered halves skip data merging. Is cloning deep? No, record/object references are copied, not referenced objects.

## O — Revision and references

Derive merge correctness and tie order separately from time/space. Princeton Merge and OpenJDK TimSort/Arrays source retrieved2026-12-09; [pinned receipts](../../research/source-checks.json). Java implementation/explanation original.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Solutions](../SOLUTIONS.md) · [Handbook](../../README.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [169. Majority Element](https://leetcode.com/problems/majority-element/) | Easy | Array, Hash Table, Divide and Conquer, Counting, Sorting, Boyer-Moore Voting | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#169) | Not Started |
| [56. Merge Intervals](https://leetcode.com/problems/merge-intervals/) | Medium | Array, Sorting, Quick Sort | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#56) | Not Started |
| [315. Count of Smaller Numbers After Self](https://leetcode.com/problems/count-of-smaller-numbers-after-self/) | Hard | Binary Indexed Tree, Segment Tree, Array, Binary Search, Divide and Conquer, Ordered Set, Treap, Merge Sort | Must Do | 65 min | [Three prompts](../../PRACTICE_HINTS.md#315) | Not Started |

[Previous lesson](../01-elementary-shell/README.md) · [Next lesson](../03-quick-partitions/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
