# Heap worked answers

## 1. Heap mechanics

Min heapify[5,3,8,1,2]gives[1,2,8,3,5];add0gives[0,2,1,3,5,8];poll0restores[1,2,8,3,5]. Max build gives[8,3,5,1,2]. Removing index3from[1,10,2,11,12,3,4]moves4up over10,ending[1,4,2,10,12,3]. Removing index1from[1,2,8,3,5]moves5down under3,ending[1,3,8,5]. Copy last,reduce size,then compare with parent to choose direction. Empty peek/poll absent,invalid physical indices reject. Bottom-up build is linear by summing geometrically distributed node heights. [Source](examples/IntHeap.java),[PriorityQueue/exhaustive tests](tests/HeapCoreChecks.java),[proof/traces](01-array-heap-mechanics/README.md).

## 2. Sort Java and comparators

Max heap[3,1,2]moves3to the suffix,leaving[2,1]|[3],then[1]|[2,3]. Canonical in-place sort usesO(1)workspace;sortedCopy allocates heap/output. Use comparingInt/comparingLong/reversed rather than subtraction/negation. Explicit tie fields provide declared order;PQ iteration does not. PQ arbitrary contains/remove(Object)islinear;TreeMap supports logarithmic ordered navigation. [Canonical sort](../08-sorting/examples/SortingAlgorithms.java),[HeapApplications comparators](examples/HeapApplications.java),[lesson](02-sort-java-comparators/README.md).

## 3. Top K

For kth-largest2,thresholds after[3,2,1,5,6,4]are not-yet-full,2,2,3,5,5. Keep a MIN heap exposing the weakest accepted observation;mirror for smallest. Duplicates count. Top frequency[1,1,2,2,3],k2selects[1,2];all-one frequencies on[3,2,1]also select[1,2]by ascending value ties. The heap's worst tie is largest value;final sort gives promised output order.703k3initial[4,5,8,2]andadds3/5/10/9/4returns4/5/5/8/8. [Source](examples/HeapApplications.java),[sort-based rank/frequency tests](tests/HeapApplicationChecks.java),[stream adapter](leetcode-solutions/703/KthLargest.java),[proof/traces](03-top-k/README.md).

## 4. K way merge

Frontier(1,source0),(1,source1)emits source0first,then source1,then3and4. Only the popped source advances;sortedness means its head bounds everything behind it. Array output[1,1,3,4]is new and inputs unchanged. Linked identities1a/4a,1b/3bmerge as1a,1b,3b,4a;save successors before detaching nodes. Empty arrays/list heads yieldempty/null. Repeated arrays are safe read-only sources;shared linked tails violate destructive ownership. [Array source](examples/HeapApplications.java),[canonical linked source](../10-linked-lists/examples/ListAlgorithms.java),[array tests](tests/HeapApplicationChecks.java),[lesson](04-k-way-merge/README.md).

## 5. Two heap medians

Lower is max heap,upper min heap;all lower≤all upper,and lower has equal size or one extra.5/1/9/2produces5/3/5/3.5. Odd reads lower.root;even uses((long)lower.root+upper.root)/2.0. TwoMAXaverageMAX;MIN/MAXaverage−0.5. Empty is absence,not a numeric sentinel. Addition-only support does not imply sliding-window deletion. [Source](examples/StreamingMedian.java),[sorted-prefix tests](tests/MedianSchedulerChecks.java),[proof/traces](05-two-heap-medians/README.md).

## 6. Scheduling greedy and lazy deletion

Meetings[0,10),[5,8),[10,12)peak at2;expire ends≤next start so touching can reuse. Merge[4,3,2,6]joins2+3=5,cost5;4+5=9,cost14;6+9=15,cost29. Exchange places the smallest weights at deepest sibling leaves,then induction justifies the greedy heap choice.

Schedule1@10v1,2@5v2,1@3v3:map points to1v3;old1v1is stale. Peek1v3,ready2empty,ready3returns1v3,cancel2thenpollprunes all obsolete records. Equal deadlines order by scheduling version;rescheduling moves an ID later in that tie order. Append-only lazy deletion needs compaction:rebuild when physicalP>2m+32. A high-water>4m+64trigger replaces BOTH queue/map containers,also releasing retained capacity during ordinary valid-task drains. One operation can collect deferred work,so costs are amortized. [Sources](examples/HeapApplications.java),[version engine](examples/VersionedScheduler.java),[overlap/all-pair oracle](tests/HeapApplicationChecks.java),[scan/compaction tests](tests/MedianSchedulerChecks.java),[lesson](06-scheduling-greedy-lazy/README.md).

[Exercises](EXERCISES.md) · [Chapter](README.md)
