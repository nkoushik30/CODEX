# Stable two-list/K-list merging and linked merge sort

## A — Purpose and contract

Merging consumes sorted, acyclic, pairwise-disjoint chains and reuses every input node. Equal values retain first-list precedence in two-way merge and input-list-origin precedence in K-way merge. Top-down linked merge sort accepts one finite acyclic chain and returns a stable sorted chain, mutating links. Shared tails are valid for intersection, but violate disjoint merge ownership and can create cycles if merged destructively.

## B — Invariant and correctness

Two-way merge maintains a sorted output prefix; choose smaller head (first on tie), advance it and append remaining chain when one ends. Dummy gives one predecessor for every first-node case. K-way heap holds exactly the smallest unconsumed node per active input list; its smallest head is globally smallest available. Comparator(value,origin) resolves equal cross-list order, and only one head per origin preserves within-list order. Capture next before detaching the chosen node. Merge sort cuts into two strictly smaller contiguous parts, recursively sorts, then stable-merges; original-index halves and left ties preserve identity order.

## C — Model

```text
A:1a ->3a       B:1b ->2b
stable merge:1a ->1b ->2b ->3a
K heap: one frontier node/list; tie by origin
sort: cut links -> sort halves -> stable merge
```

## D — Steps

Use a dummy/tail for merging. K-way iterate heads directly (works with non-random-access List), enqueue nonnull heads with origin, pop/min then enqueue saved successor and clear output tail.next. For sort use slow=head,fast=head.next to find lower middle; cut middle.next before recursion. A2-node list must split1/1, not retain an unchanged left half.

## E — Complete Java

[ListAlgorithms.java](../examples/ListAlgorithms.java): mergeSorted,mergeKSorted/HeapEntry,mergeSort/lowerMiddle. [ListAlgorithmChecks.java](../tests/ListAlgorithmChecks.java) builds independent node-identity lists and stably sorts expected records by value, checking exact returned identities and acyclic termination. K-head containers include LinkedList to keep the actual O(k) setup promise.

## F — Normal and boundary dry runs

Two-way normal A1a→3a,B1b→2b: choose1a,1b,2b,append3a. Tricky one/both empty returns the other/null without adding a payload dummy; all equal chooses all first-list equals before second-list equals.

K normal heads[1a→4a,1b→3b,2c]: heap chooses1a (origin0),1b(origin1),2c,3b,4a; each successor enters after predecessor leaves. Tricky empty/all-null heads yieldsnull; equal values across origins use explicit tie order, not PriorityQueue's unspecified equal tie behavior.

Sort normal4→1→3→1 cuts[4,1]/[3,1], sorts1b→4a and1d→3c, merges1b→1d→3c→4a, preserving equal original order. Tricky2→1 cuts into singletons before recursion, preventing a nonshrinking call. Empty/single returns unchanged identity; no payload copying.

## G — Approaches

Flatten values to an array, sort and rebuild is easy but may lose node identity/require O(n) storage. Sequential K merges can cost O(Nk); heap O(N log k), balanced divide-and-merge also O(N log k). Linked merge sort fits pointer storage and stable sorting better than index-heavy quicksort/heap methods.

## H — Complexity

Two-way O(m+n) time/O(1) workspace plus one temporary dummy. K total O(k+N log(k'+1)), k' active lists, O(k') heap state; one new heap record per processed node over time, not retained N records. List sort O(n log n) time/O(log n) recursion plus constant live merge state; dummy allocations occur over the run but no new payload nodes remain. Order/disjointness are caller preconditions, not hidden full validation scans.

## I — Recognition

Sorted streams/frontiers suggest merge; many streams suggest a priority frontier. A linked list naturally supports sequential merging and O(1) split cuts. Known input ownership matters because destructive transforms are unsafe on overlapping node sets.

## J — Common mistakes

Do not merge shared tails destructively, forget to cut halves, choose right on ties while claiming stability, compare ints by subtraction, call remove(Object) on PriorityQueue expecting log n, or use indexed get over a LinkedList heads container while claiming O(k) setup.

## K — Practice

[21. Merge Two Sorted Lists](https://leetcode.com/problems/merge-two-sorted-lists/) (reported Easy), [23. Merge k Sorted Lists](https://leetcode.com/problems/merge-k-sorted-lists/) (Hard), [148. Sort List](https://leetcode.com/problems/sort-list/) (Medium). Official metadata/access unverified. Must Do all;25/45/40 minutes; Not Started.

## L — Worked task

Local23 lists[1,4,5],[1,3,4],[2,6] output[1,1,2,3,4,4,5,6], reusing the original nodes. Equal1 from list0 precedes list1 by comparator origin. Local148 should preserve original equal-key order under this implementation even if a judge only checks values; tests explicitly verify identities rather than accepting a newly allocated sorted copy.

## M — Exercises

1. Merge disjoint sorted lists/K frontiers and verify both values and exact stable identities, including null inputs.
2. Sort a finite list by cutting halves and compare with stable sorted original node references. [Answers](../SOLUTIONS.md).

## N — Interview checks

Why one frontier enough? Each sorted list's later nodes cannot precede its head. Why origin tie? PriorityQueue itself is not stable. Why head.next fast start? It guarantees a smaller left half at length2. Why disjoint? Reusing one shared node twice corrupts links.

## O — Revision and references

Specify sortedness/acyclicity/disjoint ownership, returned identities and tie policy. OpenJDK PriorityQueue/LinkedList references retrieved2026-12-09; [receipts](../../research/source-checks.json). Algorithms/proofs original.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Solutions](../SOLUTIONS.md) · [Handbook](../../README.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [21. Merge Two Sorted Lists](https://leetcode.com/problems/merge-two-sorted-lists/) | Easy | Recursion, Linked List | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#21) | Not Started |
| [23. Merge k Sorted Lists](https://leetcode.com/problems/merge-k-sorted-lists/) | Hard | Linked List, Divide and Conquer, Heap (Priority Queue), Merge Sort, Tournament Sort | Must Do | 65 min | [Three prompts](../../PRACTICE_HINTS.md#23) | Not Started |
| [148. Sort List](https://leetcode.com/problems/sort-list/) | Medium | Linked List, Two Pointers, Divide and Conquer, Sorting, Merge Sort | Recommended | 40 min | [Three prompts](../../PRACTICE_HINTS.md#148) | Not Started |

[Previous lesson](../02-reversal-cycles/README.md) · [Next lesson](../04-rearrangements/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
