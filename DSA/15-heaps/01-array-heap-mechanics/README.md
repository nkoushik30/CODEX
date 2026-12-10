# Binary heaps in arrays: insertion, deletion, sift and linear construction

## A — Purpose and contract

IntHeap stores duplicate-allowing int values in a complete binary tree represented by an owned array. A min heap's parent≤children;max reverses the relation. Only the root is globally extreme;the array is not sorted. add inserts,peek/poll use OptionalInt absence,removeAt removes a CURRENT PHYSICAL slot rather than a sorted rank,and replaceRoot requires nonempty input. Constructor copies values and heapifies;no caller array is mutated.

## B — Invariant and correctness

For0-based indexi,parent=(i−1)/2,left=2i+1,right=2i+2. Insert appends at the next complete-tree slot;only its ancestor path can violate order,so sift up swaps with a worse parent until fixed. Removing a slot fills it with the last live value,keeping shape;if it beats its new parent,sift up,otherwise only a downward path can violate order. Sift down selects the better child,so the repaired parent satisfies both child comparisons. Build visits internal nodes bottom-up after their child subtrees are heaps.

## C — Model

```text
min array[1,2,8,3,5]:       1
                            /                            2   8
                          /                          3   5
indices parent1=(1-1)/2=0; children of1are3/4
```

## D — Steps

Use strict better(a,b)with direct comparisons,not subtraction. Grow the owned array when full,append and sift up. poll delegates to physical removeAt0;copy the last live value,reduce size,then choose up/down. replaceRoot writes and sifts down. Constructor sifts roots n/2−1down to0. Sift-down's index<size/2guard ensures child arithmetic remains in int range. Growth computes doubled capacity in long and caps at the int array limit.

## E — Complete Java

[IntHeap.java](../examples/IntHeap.java),[HeapCoreChecks.java](../tests/HeapCoreChecks.java). The independent PriorityQueue model handles both modes,root replacement and arbitrary physical removals by matching the removed value's multiplicity. Exhaustive ternary arrays through length7check build/output ordering;library sorting and caller snapshots are independent oracles.

## F — Normal and boundary dry runs

Min build[5,3,8,1,2]:sift node1throughchild1→[5,1,8,3,2],thenroot5through1/2→[1,2,8,3,5]. Add0atindex5,sift through8then1→[0,2,1,3,5,8]. Poll0moves8to root,sifts through1→[1,2,8,3,5]. Max build of the original input gives[8,3,5,1,2]. These snapshots match the main.

Physical deletion upward case min[1,10,2,11,12,3,4],remove index3:replace11withlast4,then4<parent10so siftup→[1,4,2,10,12,3]. Downward case[1,2,8,3,5],remove index1:replace2with5,thenchild3wins→[1,3,8,5]. Removing the last slot needs no repair. Empty peek/poll are absent;empty replaceRoot throws;invalid indices reject. Equal values and MIN/MAX preserve multiplicities and comparison safety.

## G — Approaches

Repeated add builds in O(nlog n)worst-case comparison work;bottom-up heapify is O(n)because most nodes are near leaves. Summing at most n/2^(h+1)nodes of height h gives n*sum(h/2^h)=O(n). A sorted array gives cheap extremes but expensive updates;an unsorted array gives cheap append but linear extreme search.

## H — Complexity

Bottom-up build O(n);peek O(1);poll/removeAt/replaceRoot O(log n)worst-case,withO(1)navigation workspace. add is amortizedO(log n),but an array growth can copyO(n). Storage is O(maximum retained capacity),which does not shrink on removal;live values occupy only[0,size). snapshots areO(n)time/output. Primitive stale cells retain no object references.

## I — Recognition

Repeated best-item removal suggests a heap when full sorted iteration or arbitrary bounds are unnecessary. Distinguish the complete-tree SHAPE invariant from parent/child ORDER. A binary search tree has a different ordering rule and need not have complete shape.

## J — Common mistakes

Do not interpret snapshot positions as ranks,compare siblings as if globally sorted,repair only downward after arbitrary removal,overflow child/growth arithmetic,lose duplicate counts,or claim every growing-array insertion has worst-case logarithmic time. Empty absence must not reserve a valid int sentinel.

## K — Practice

Original Must Do:min/max construction,physical removal in both directions,duplicate/extreme cases and model checks. Recommended[1046.Last Stone Weight](https://leetcode.com/problems/last-stone-weight/)after deriving its max-heap simulation;metadata/access unverified,Not Started. This lesson implements the data structure,not an unshown1046adapter.

## L — Worked task

To remove11from physical index3in the upward example,the last4cannot simply sift down:its children are absent,but its parent10is now wrong. Choosing direction by the parent comparison is what restores order. The independent test removes the same value from a multiset model rather than assuming any particular heap layout.

## M — Exercises

1. Reproduce constructor/add/poll snapshots and both arbitrary-deletion directions.
2. Compare min/max operations with PriorityQueue while preserving input arrays and full int/duplicate semantics. [Answers](../SOLUTIONS.md#1-heap-mechanics).

## N — Interview checks

Why build is linear? Node heights are geometrically distributed. Why shape survives deletion? The last slot fills the hole before size shrinks. Why replaceRoot needs only down? Root has no parent;only child order can fail. Why OptionalInt? Every int remains usable data.

## O — Revision and references

Actual Java17 HeapCoreChecks passed300,888assertions,including20000elements. Shared pinned PriorityQueue/array references:[receipts](../../research/source-checks.json). Original code/proofs/tests;no online acceptance is claimed.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [215. Kth Largest Element in an Array](https://leetcode.com/problems/kth-largest-element-in-an-array/) | Medium | Array, Divide and Conquer, Quickselect, Sorting, Heap (Priority Queue) | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#215) | Not Started |
| [347. Top K Frequent Elements](https://leetcode.com/problems/top-k-frequent-elements/) | Medium | Array, Hash Table, Divide and Conquer, Bucket Sort, Counting, Quickselect, Sorting, Heap (Priority Queue) | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#347) | Not Started |
| [295. Find Median from Data Stream](https://leetcode.com/problems/find-median-from-data-stream/) | Hard | Design, Two Pointers, Data Stream, Sorting, Heap (Priority Queue) | Must Do | 65 min | [Three prompts](../../PRACTICE_HINTS.md#295) | Not Started |

[Previous lesson](../../14-binary-search-trees/08-ordered-map-applications/README.md) · [Next lesson](../02-sort-java-comparators/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
