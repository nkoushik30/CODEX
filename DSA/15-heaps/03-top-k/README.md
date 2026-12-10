# Bounded heaps for kth elements and deterministic top-frequency selection

## A — Purpose and contract

kthLargest/kthSmallest use1-based k in1..n;duplicates count as separate observations and input is unchanged. topFrequent returns exactly kDISTINCT values ordered by frequency descending then value ascending;0≤k≤distinct,k0returns[]. The703adapter maintains kth largest over a stream and only returns a rank once enough observations exist.

## B — Invariant and correctness

For kth largest,keep the kbest observations in a MIN heap:its root is the weakest retained value. Before full,insert;after full,replace only if incoming is greater. Any rejected value is no better than the current kth threshold,which never decreases,so it cannot belong to a better final candidate set. kth smallest mirrors with a max heap. Frequency selection uses a min-priority heap whose worst entry has lowest frequency,then largest value;the same exchange invariant retains the desired kentries. Final sorting supplies the declared output order.

## C — Model

```text
kth largest k2,stream3,2,1,5,6,4
kept extremes threshold: -,2,2,3,5,5
min heap keeps BEST values;root is WORST among those retained
frequency tie: smaller value ranks better
```

## D — Steps

Validate rank,fill a bounded IntHeap and replaceRoot only for improvement. Count frequencies with checked integer increments;validate k against distinct count. Compare entries by ascending frequency/reversed value so the worst is root;retain improvements,then sort selected entries by descending frequency/ascending value.703uses the same retention rule incrementally and does not store discarded observations.

## E — Complete Java

[HeapApplications.java](../examples/HeapApplications.java):kthLargest,kthSmallest,kth,topFrequent;[HeapApplicationChecks.java](../tests/HeapApplicationChecks.java)compares every rank with sorting and every frequency subset with a complete deterministic sort. Adapters[215](../leetcode-solutions/215/Solution.java),[347](../leetcode-solutions/347/Solution.java),[703](../leetcode-solutions/703/KthLargest.java).

## F — Normal and boundary dry runs

Normal kth-largest2on[3,2,1,5,6,4]:keep[2,3],reject1,replace2with5(threshold3),replace3with6(threshold5),reject4→5. kth-smallest2retains1/2andreturns2. Boundary k1isglobalextreme,knoppositeextreme;[2,2,2],k2returns2because duplicates count. Empty/rank0/rank>nreject;MIN/MAXcomparisonsdo not subtract.

Frequency normal[1,1,2,2,3],k2returns[1,2]. Boundary[3,2,1],allfreq1,k2returns[1,2]by key tie,independent of HashMap traversal. k0returns[],k>distinctrejects.703normal k3,initial[4,5,8,2],adds3/5/10/9/4yield4/5/5/8/8;before k observations its add rejects the rank query while retaining the newly observed value.

## G — Approaches

Sorting all observations is O(nlog n)and an independent baseline. Quickselect offers expected linear batch selection with a different mutation/worst-case policy. A bounded heap is useful when k is small or observations stream. Sorting all dfrequency entries costsO(dlog d);retaining kcuts the selection state/work but still requires frequency storage.

## H — Complexity

Rank selection O(nlog(k+1))amortized time/O(k)heap. Frequency count expectedO(n),selectionO(dlog(k+1)),finalsortO(klog k),spaceO(d+k)plusoutput.703add amortizedO(log k),retained storageO(k);it does not retain history. The complete core array method validates kbefore processing.

## I — Recognition

“K best”often means keep a heap whose root is the CURRENT WORST accepted item. Distinguish observations versus distinct values and whether output must be sorted. A streaming rank contract must say what happens before enough data exists.

## J — Common mistakes

Do not keep a max heap for kth-largest retention then discard its best value,drop duplicates from rank selection,forget frequency tie rules,return PriorityQueue iteration as sorted top-K,or claim O(k)total space for frequency counting when dcounts remain necessary.

## K — Practice

Must Do[215.Kth Largest](https://leetcode.com/problems/kth-largest-element-in-an-array/),[347.Top K Frequent](https://leetcode.com/problems/top-k-frequent-elements/),[703.Kth Largest Stream](https://leetcode.com/problems/kth-largest-element-in-a-stream/),reportedMedium/Medium/Easy,30–40minutes. Metadata/access unverified;Not Started.

## L — Worked task

For347ties,the worst of retained equal-frequency values is the largest numeric key. Reversed-key secondary order makes it the heap root and therefore the first evicted when a smaller tied value arrives. Final ascending-key tie sorting makes the result deterministic,which the judge may not require but this core explicitly promises.

## M — Exercises

1. Track every accepted/rejected item and threshold in the normal kth trace,then mirror for smallest.
2. Compare top-frequency output with a fully sorted map across all k,including ties/extremes/zero. [Answers](../SOLUTIONS.md#3-top-k).

## N — Interview checks

Why min heap for largest? It exposes the weakest retained candidate. Why discarded observations never return? The threshold only improves. Why frequency heap needs a tie comparator? The declared output selection order includes ties. Does 703need old discarded data? No.

## O — Revision and references

Actual HeapApplicationChecks111,508focused assertions cover ranks/frequency/merge/scheduling oracles. Original algorithms/proofs/tests;shared Java PQ references:[receipts](../../research/source-checks.json). No online acceptance claim.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [215. Kth Largest Element in an Array](https://leetcode.com/problems/kth-largest-element-in-an-array/) | Medium | Array, Divide and Conquer, Quickselect, Sorting, Heap (Priority Queue) | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#215) | Not Started |
| [347. Top K Frequent Elements](https://leetcode.com/problems/top-k-frequent-elements/) | Medium | Array, Hash Table, Divide and Conquer, Bucket Sort, Counting, Quickselect, Sorting, Heap (Priority Queue) | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#347) | Not Started |
| [703. Kth Largest Element in a Stream](https://leetcode.com/problems/kth-largest-element-in-a-stream/) | Easy | Tree, Design, Binary Search Tree, Binary Tree, Data Stream, Heap (Priority Queue) | Recommended | 25 min | [Three prompts](../../PRACTICE_HINTS.md#703) | Not Started |

[Previous lesson](../02-sort-java-comparators/README.md) · [Next lesson](../04-k-way-merge/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
