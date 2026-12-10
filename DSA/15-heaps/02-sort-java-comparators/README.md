# Heap sort, Java PriorityQueue, comparators and balanced-tree tradeoffs

## A — Purpose and contract

Canonical in-place heap sort returns ascending order by using a max heap. IntHeap.sortedCopy is a separate nonmutating heap-output baseline. Java PriorityQueue exposes minimum under its comparator;reverseOrder gives maximum. Comparator equality does not imply stable insertion order. Heap iteration is not sorted. Choose a heap for extreme access and an ordered tree for predecessor/range/rank operations with the appropriate augmentation.

## B — Invariant and correctness

Heap sort maintains a max-heap prefix and an ascending finalized suffix. Swap the root with the last prefix element,reduce the prefix and sift its new root;the removed maximum is no smaller than any remaining prefix value. Induction finalizes the entire suffix. A valid comparator must be transitive and consistent with its declared ordering;comparingInt/comparingLong avoid subtraction overflow. A heap guarantees only that no element outranks its root,not neighbor relationships in sorted key order.

## C — Model

```text
max-heap prefix | sorted suffix
[3,1,2]         | []
swap3toend,sift: [2,1] | [3]
next:           [1]   | [2,3]
```

PriorityQueue's array iterator can expose any valid heap layout;polling repeatedly is what produces comparator order.

## D — Steps

Use [SortingAlgorithms.heapSort](../../08-sorting/examples/SortingAlgorithms.java):bottom-up max build,root/end swap and bounded-prefix sift. Use IntHeap.sortedCopy only when allocating output is intended. Java examples use Comparator.comparingInt(Count::frequency).thenComparing(...)for total tie policy and comparingLong for deadlines. Do not negate an int key to reverse it:MIN cannot be negated safely;use reversed().

## E — Complete Java

[Canonical SortingAlgorithms.java](../../08-sorting/examples/SortingAlgorithms.java),[sorting lesson](../../08-sorting/04-heap-sort/README.md),[IntHeap.java](../examples/IntHeap.java),[HeapApplications.java](../examples/HeapApplications.java),[VersionedScheduler.java](../examples/VersionedScheduler.java). Existing SortingChecks/partition suites validate the canonical sort;HeapCoreChecks compares sortedCopy with Arrays.sort. Later lessons explain the exact comparator fields.

## F — Normal and boundary dry runs

Normal sort[3,1,2]buildsmaxroot3,swaps3toend→[2,1,3],sifts prefix2then swaps→[1,2,3]. Boundary[]/singletonneed no extraction;[2,2]remains numerically equal,but the algorithm is not generally stable for distinguishable equal-key records. sortedCopy leaves caller input unchanged,whereas canonical heapSort mutates it.

Comparator normal top-frequency entries(value1,freq2)/(value2,freq2)are ordered by explicit key tie policy,not unspecified heap tie order. Boundary keysMIN/MAXmust compare correctly without subtraction;deadlineMIN/MAXuse comparingLong. Empty PriorityQueue peek/poll return null,while element/remove throw. contains/remove(Object)search arbitrary entries rather than only the root.

## G — Approaches

In-place heapsort has guaranteed O(nlog n)time/O(1)auxiliary storage and is generally unstable. Merge sort offers stability with extra storage;quicksort has different expected/worst tradeoffs covered in Sorting. Balanced BSTs offer floor/ceiling and ordered iteration;augmented sets offer rank/select. A heap has cheaper/narrower structure for repeated extremes but linear arbitrary search.

## H — Complexity

Canonical heapSort O(nlog n)time/O(1)workspace;sortedCopy O(nlog n)time/O(n)heap/output. Java PQ peekO(1),offer/poll O(log n)amortized including resizing;growth can copyO(n). contains/remove(Object)O(n);a comparator does not change that lookup bound. Poll-all sorting costsO(nlog n)and destroys the queue unless copied. Diagnostic iteration isO(n),not sorted output.

## I — Recognition

“Always take the current best”fits a heap. “Find the nearest key below x”fits an ordered tree. “Sort this array in constant extra space with a worst-case bound”suggests in-place heapsort. Specify stability and mutation requirements before choosing.

## J — Common mistakes

Do not claim comparator order makes iteration sorted,assume equal priorities are FIFO,subtract extreme keys,forget custom comparators must remain stable while entries are live,or mutate a task's priority in place without removal/versioning. Do not attribute sortedCopy's linear storage to the canonical constant-workspace sort.

## K — Practice

Original Must Do:compare heapsort with Arrays.sort,demonstrate extreme-key comparator safety,and list PQ versus balanced-set operations/costs. Existing[sorting problems](../../08-sorting/PROBLEMS.md)and[BST applications](../../14-binary-search-trees/08-ordered-map-applications/README.md)provide related practice. Not Started;official metadata/access unverified.

## L — Worked task

A scheduler with equal deadlines needs version/sequence as a second comparator field to guarantee a declared tie order. The versioned scheduler uses(deadline,version),so a rescheduled task joins after earlier equal-deadline tasks. Java PQ by deadline alone would not promise this.

## M — Exercises

1. Trace heap prefix/sorted suffix on[3,1,2]and duplicate/empty cases.
2. Design safe deterministic comparators and compare arbitrary lookup/bounds with TreeMap. [Answers](../SOLUTIONS.md#2-sort-java-and-comparators).

## N — Interview checks

Why max heap for ascending in-place sort? Maxima are moved to the right finalized suffix. Is comparator tie stability automatic? No. Can PriorityQueue perform logarithmic floor queries? Not with its ordinary API. Why immutable priority records? In-place field edits would invalidate heap order.

## O — Revision and references

Pinned OpenJDK PriorityQueue/TreeMap sources were previously retrieved/read;[receipts](../../research/source-checks.json). Actual sort and comparator behavior is locally tested on Java17. No external acceptance or unperformed documentation check is claimed.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [215. Kth Largest Element in an Array](https://leetcode.com/problems/kth-largest-element-in-an-array/) | Medium | Array, Divide and Conquer, Quickselect, Sorting, Heap (Priority Queue) | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#215) | Not Started |
| [347. Top K Frequent Elements](https://leetcode.com/problems/top-k-frequent-elements/) | Medium | Array, Hash Table, Divide and Conquer, Bucket Sort, Counting, Quickselect, Sorting, Heap (Priority Queue) | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#347) | Not Started |
| [295. Find Median from Data Stream](https://leetcode.com/problems/find-median-from-data-stream/) | Hard | Design, Two Pointers, Data Stream, Sorting, Heap (Priority Queue) | Must Do | 65 min | [Three prompts](../../PRACTICE_HINTS.md#295) | Not Started |

[Previous lesson](../01-array-heap-mechanics/README.md) · [Next lesson](../03-top-k/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
