# Chapter 15 — Heaps and Priority Queues

Six A–O lessons cover22 base topics with four original Java17 examples,three independent suites,six isolated judge adapters and explicit shared canonical sort/list sources. Paired traces,proofs and separate exercises/answers accompany the code. Final per-topic audit remains open.

| Lesson | Scope | Complete Java |
|---|---|---|
| [1.Array mechanics](01-array-heap-mechanics/README.md) | Min/max,shape,array indices,sift,insert/delete,linear build | [IntHeap](examples/IntHeap.java) |
| [2.Sort/Java/comparators](02-sort-java-comparators/README.md) | In-place sort,PQ contracts,safe ties,heap vs BST | [Canonical SortingAlgorithms](../08-sorting/examples/SortingAlgorithms.java) |
| [3.Top-K](03-top-k/README.md) | Kth largest/smallest,frequencies,stream retention | [HeapApplications](examples/HeapApplications.java) |
| [4.K-way merge](04-k-way-merge/README.md) | Read-only sorted arrays/destructive disjoint lists | [HeapApplications](examples/HeapApplications.java),[canonical ListAlgorithms](../10-linked-lists/examples/ListAlgorithms.java) |
| [5.Two-heap medians](05-two-heap-medians/README.md) | Partition/size invariants,overflow-safe average | [StreamingMedian](examples/StreamingMedian.java) |
| [6.Scheduling/greedy/lazy](06-scheduling-greedy-lazy/README.md) | Rooms,optimal merge cost,versions/cancel/compaction | [HeapApplications](examples/HeapApplications.java),[VersionedScheduler](examples/VersionedScheduler.java) |

```mermaid
flowchart TD
    A[Define priority and tie order] --> B[Heap shape plus parent-child order]
    B --> C[Build, sift and update]
    C --> D[Retain top K or one frontier per source]
    C --> E[Partition two heaps for middle ranks]
    C --> F[Schedule best current item]
    F --> G[Immutable versions and stale pruning]
    G --> H[Rebuild stale entries and retained capacity]
```

IntHeap allows duplicates/all int values and returns OptionalInt absence. Physical indices are not ranks. Constructor copies;sortedCopy allocates,while canonical heapSort mutates in place. Core ranks are1-based;frequency k0allowed with deterministic ties. Array merge validates sorted sources/copies output;linked merge trusts finite sorted disjoint ownership and rewires nodes. Median is addition-only. Meetings use nonempty half-open long intervals;merge lengths are nonnegative/checked. Scheduler is single-threaded educational code returning Task records;it performs no external work. It rebuilds both containers under stale/high-water bounds.

From repository root:

```sh
mkdir -p /tmp/dsa-heaps-all
javac --release 17 -Xlint:all -Werror -d /tmp/dsa-heaps-all DSA/15-heaps/examples/*.java DSA/15-heaps/tests/*.java
java -cp /tmp/dsa-heaps-all HeapCoreChecks
java -cp /tmp/dsa-heaps-all HeapApplicationChecks
java -cp /tmp/dsa-heaps-all MedianSchedulerChecks
```

Oracles use PriorityQueue/multiset snapshots,exhaustive heapify arrays,library sorting,full frequency order,concatenation sorting,all possible small pair-merges,interval overlap scans,sorted-prefix medians and full live-task scans. Canonical in-place sorting and linked-node merge keep their existing suites. The [full validator](../scripts/README.md) isolates [six new interfaces](leetcode-solutions/README.md),including MedianFinder/KthLargest discovery. No online acceptance is claimed.

[Exercises](EXERCISES.md) · [Separate answers](SOLUTIONS.md) · [Problems](PROBLEMS.md) · [Cheat sheet](CHEAT_SHEET.md) · [Revision](REVISION.md).

Pinned OpenJDK PriorityQueue/HashMap/TreeMap references:[receipts](../research/source-checks.json),[research limits](../REFERENCES.md). New1167metadata is from a pinned secondary header;official access/premium status remain unknown. Implementations/proofs/tests are original.

[Previous: BSTs](../14-binary-search-trees/README.md) · [Handbook](../README.md) · [Next: backtracking](../16-backtracking/README.md)

<!-- generated-chapter-index -->

## Complete subtopic index

- [Binary heaps in arrays: insertion, deletion, sift and linear construction](01-array-heap-mechanics/README.md)
- [Heap sort, Java PriorityQueue, comparators and balanced-tree tradeoffs](02-sort-java-comparators/README.md)
- [Bounded heaps for kth elements and deterministic top-frequency selection](03-top-k/README.md)
- [K-way merge frontiers for sorted arrays and disjoint linked lists](04-k-way-merge/README.md)
- [Streaming medians with a lower max heap and upper min heap](05-two-heap-medians/README.md)
- [Heap scheduling, greedy merge costs and bounded lazy invalidation](06-scheduling-greedy-lazy/README.md)

## References and evidence

Original explanations and Java implementations accompany the [attributed research references](../REFERENCES.md) and [dated source receipts](../research/source-checks.json). External metadata/access is not verified by local code or index generation. New code after the user’s testing waiver is unexecuted. [Exercises](EXERCISES.md) · [Separate answers](SOLUTIONS.md) · [Practice hints](../PRACTICE_HINTS.md).
