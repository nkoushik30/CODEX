# Streaming medians with a lower max heap and upper min heap

## A — Purpose and contract

StreamingMedian accepts every int value,including duplicates,one observation at a time. median returns OptionalDouble.empty before any data. Lower is a max heap,upper a min heap;lower has the same size as upper or one extra. This API supports additions only,not sliding-window removal.295's wrapper follows the judge's nonempty median-query precondition.

## B — Invariant and correctness

Every lower value≤every upper value,and the size balance places the middle element at lower.root,or the middle pair at both roots. Insert by comparison with lower.root;then move at most one root to restore sizes. Moving lower's maximum or upper's minimum preserves the partition order. With odd count,lower.root is the middle;with even count,the average of roots is correct. Cast before adding the two ints to avoid overflow.

## C — Model

```text
lower max-heap | upper min-heap
       [1,2]  | [5,9]   (conceptual sorted halves)
median=(2+5)/2=3.5
actual heap arrays need not be sorted internally
```

## D — Steps

Check count increment,insert into lower if empty orvalue≤lower.root,otherwiseupper. If lower exceeds upper bymorethan1,move itsroot to upper;if lower is smaller,moveupper.root down. Assign new count. Median reads lower.root forodd or((long)lower.root+upper.root)/2.0foreven. Diagnosticvalidchecks sizes/partitionroots without changing data.

## E — Complete Java

[StreamingMedian.java](../examples/StreamingMedian.java),[MedianSchedulerChecks.java](../tests/MedianSchedulerChecks.java),[295adapter](../leetcode-solutions/295/MedianFinder.java). The independent oracle inserts into a sorted list and reads middle positions after every observation,including frequent int extremes.

## F — Normal and boundary dry runs

Normal input5,1,9,2:yields5;after1lower1/upper5median3;after9rebalance lower has1/5,upper9median5;after2lower1/2,upper5/9median3.5. These outputs match the executable main.

Boundary empty has no median;singletonMINreturnsMIN. TwoMAXvalues averageMAXrather than overflow to−1. MINandMAXaverage−0.5exactly after long addition. Equal values distribute across halves without requiring stable tie identity;all2values keep median2. Adding to an existing balanced state moves at most one boundary root.

## G — Approaches

Maintaining a sorted array/list gives cheap median but O(n)insertion shifts. Re-sorting after every insertion costs more. Two heaps retain just the ordered partition boundaries with logarithmic updates. Sliding-window medians need a deletion-aware multiset or lazy-index mechanism;this addition-only class does not claim to implement that extension.

## H — Complexity

add O(log n)amortized with PQ growth,median/sizeO(1),O(n)stored observations. A growth event can copyO(n). There are no recursive frames. Fixed-width int sums fit long;half-integer medians are exactly representable in double here. valid is a constant-time invariant diagnostic because both PQs maintain their own heap order.

## I — Recognition

A dynamic middle rank suggests partitioning into two balanced halves whose boundary extremes are easy to access. Define which heap owns the extra item. Median is a rank question,not an average of all observations.

## J — Common mistakes

Do not use two min heaps,rebalance by numeric value instead of counts,average ints before casting,return a sentinel for empty,or promise removal support. A correct size split alone is insufficient if lower contains a value greater than upper.

## K — Practice

Must Do[295.Find Median from Data Stream](https://leetcode.com/problems/find-median-from-data-stream/),reportedHard,45minutes. Metadata/access unverified;Not Started. Extend to arbitrary quantiles only after deriving new size invariants.

## L — Worked task

ForMIN/MAX,the mathematical middle is−0.5. Adding them in int would happen to give−1here,but twoMAXwould overflow;the general implementation therefore always widens BEFORE addition. The local wrapper check explicitly tests repeatedMAX.

## M — Exercises

1. Trace all root/size moves for5/1/9/2and odd/even/duplicate/extreme boundaries.
2. Compare every running median with an independently sorted list. [Answers](../SOLUTIONS.md#5-two-heap-medians).

## N — Interview checks

Why lower root is median when odd? Lower owns one extra element and all its values precede upper. Why move only a root? It is the partition boundary. Does median computation scan either heap? No.

## O — Revision and references

Actual combined MedianSchedulerChecks182,045assertions include10000medianprefixes and scheduler checks. Original implementation/proof/oracle;shared PQ references:[receipts](../../research/source-checks.json). No online acceptance claim.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [295. Find Median from Data Stream](https://leetcode.com/problems/find-median-from-data-stream/) | Hard | Design, Two Pointers, Data Stream, Sorting, Heap (Priority Queue) | Must Do | 65 min | [Three prompts](../../PRACTICE_HINTS.md#295) | Not Started |
| [215. Kth Largest Element in an Array](https://leetcode.com/problems/kth-largest-element-in-an-array/) | Medium | Array, Divide and Conquer, Quickselect, Sorting, Heap (Priority Queue) | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#215) | Not Started |
| [347. Top K Frequent Elements](https://leetcode.com/problems/top-k-frequent-elements/) | Medium | Array, Hash Table, Divide and Conquer, Bucket Sort, Counting, Quickselect, Sorting, Heap (Priority Queue) | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#347) | Not Started |

[Previous lesson](../04-k-way-merge/README.md) · [Next lesson](../06-scheduling-greedy-lazy/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
