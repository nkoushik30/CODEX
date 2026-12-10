# K-way merge frontiers for sorted arrays and disjoint linked lists

## A — Purpose and contract

mergeSortedArrays accepts stable,nonnull sorted int arrays in a list,returns a new sorted array and never changes inputs. Empty arrays/list allowed;unsorted sources reject. Combined output must fit an int-indexed array. Equal values prefer lower source index. Shared ListAlgorithms.mergeKSorted consumes finite sorted PAIRWISE DISJOINT linked chains,reuses their nodes and returns one chain with the same source tie policy. Arrays may be repeated read-only sources;linked chains may not share nodes.

## B — Invariant and correctness

The heap holds exactly the first unconsumed element of each nonempty source. Every other unconsumed element in that source is at least its head,so the minimum frontier head is globally next. Emit it and replace only that source's head. This preserves the invariant until all sources end. Source index breaks value ties;within one source,successive nodes/offsets enter in order. For lists,save the old successor before detaching/appending the popped node.

## C — Model

```text
source0 [1a,4a], source1 [1b,3b], source2 []
frontier (1,0),(1,1) -> 1a; then(4,0),(1,1) -> 1b
then3b,4a -> merged1a,1b,3b,4a
```

## D — Steps

Array method normalizes the outer list to random access,validates every sorted source and sums output length in long. Push Cursor(value,source,offset0)for nonempty arrays;pop/emit,push its next offset. Linked method iterates initial heads without repeated LinkedList.get,uses(node,origin)entries and sets tail.next=nullafter saving next. Preserve its sorted/disjoint/ownership preconditions rather than silently treating arbitrary graphs as lists.

## E — Complete Java

[HeapApplications.java](../examples/HeapApplications.java):mergeSortedArrays,Cursor;[HeapApplicationChecks.java](../tests/HeapApplicationChecks.java)compares concatenate+sort and input snapshots with LinkedList outer sources. Canonical linked implementation:[ListAlgorithms.java](../../10-linked-lists/examples/ListAlgorithms.java),[detailed list merge lesson](../../10-linked-lists/03-sorted-merges/README.md),[identity tests](../../10-linked-lists/tests/ListAlgorithmChecks.java),[23adapter](../../10-linked-lists/leetcode-solutions/23/Solution.java).

## F — Normal and boundary dry runs

Normal arrays[1,4],[1,3],[]emit1fromsource0,1fromsource1,3fromsource1,4fromsource0→[1,1,3,4]. Annotating corresponding disjoint list nodes1a/4a and1b/3b gives exact identity order1a,1b,3b,4a;tails are relinked,not copied.

Boundary all empty arrays return[];all null list heads returnnull. A single array[MIN,MAX]copies unchanged order,while a single list returns its original ordered nodes. Unsorted array[2,1]rejects before output allocation. Shared-tail linked inputs violate the destructive contract even if their numeric values look sorted. Repeating one array twice is safe because it is only read and contributes two observation streams.

## G — Approaches

Concatenate+sort costsO(Nlog N)and is a simple independent array oracle. Sequentially merging one new source into a growing result may costO(Nk);balanced pairwise merging also achievesO(Nlog k). A frontier heap adapts naturally to unequal lengths and streamed sources. Linked consumption avoids allocating Nreplacementnodes but requires exclusive ownership.

## H — Complexity

Let H be nonempty sources,Ntotalvalues,kallsourcecount. Array validation/copy setupO(k+N),mergeO(Nlog(H+1));sourcescopyO(k),heapO(H),outputO(N),withO(N)short-lived Cursor allocations. Linked mergeO(k+Nlog(H+1)),O(H)heap plus dummy;nodes are reused. Sortedness/ownership validation for linked sources is a trusted precondition,not hidden extraO(N)memory.

## I — Recognition

Several individually sorted sources and one globally ordered result suggest frontier merging. Keep one next item per source,not all items. Decide whether the operation copies observations or transfers ownership of nodes.

## J — Common mistakes

Do not push every element while claiming frontier space,advance all sources after one pop,omit deterministic source ties when promising stability,mutate read-only arrays,overwrite a node's next before saving it,or ignore linked-source aliasing. Normalize/iterate an outer LinkedList rather than introducing O(k²)indexed setup.

## K — Practice

Must Do[23.Merge K Sorted Lists](https://leetcode.com/problems/merge-k-sorted-lists/),reportedHard,45minutes;its one unique problem record remains canonical in Chapter10. Original array/empty/source-tie exercises complement it. Metadata/access unverified;Not Started.

## L — Worked task

When source0's1is emitted,the only new candidate needed is its4. Source1's3cannot precede its own1,so it must not enter early. The frontier argument explains both why the result is sorted and why at most Hentries are live.

## M — Exercises

1. Trace source/offset or node identity for the normal merge and empty/single-source boundaries.
2. Compare arrays with concatenation sorting and list outputs with exact original identity order. [Answers](../SOLUTIONS.md#4-k-way-merge).

## N — Interview checks

Why sorted sources required? Hidden smaller values behind a head would invalidate global-minimum selection. Why origin tie enough? Only one item per source is live. Why arrays and lists have different alias rules? One copies read-only values;the other destructively rewires nodes.

## O — Revision and references

Original array and shared list suites execute on Java17. Pinned Java PriorityQueue source/docs were retrieved/read;[receipts](../../research/source-checks.json). No online acceptance claim.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [215. Kth Largest Element in an Array](https://leetcode.com/problems/kth-largest-element-in-an-array/) | Medium | Array, Divide and Conquer, Quickselect, Sorting, Heap (Priority Queue) | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#215) | Not Started |
| [347. Top K Frequent Elements](https://leetcode.com/problems/top-k-frequent-elements/) | Medium | Array, Hash Table, Divide and Conquer, Bucket Sort, Counting, Quickselect, Sorting, Heap (Priority Queue) | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#347) | Not Started |
| [295. Find Median from Data Stream](https://leetcode.com/problems/find-median-from-data-stream/) | Hard | Design, Two Pointers, Data Stream, Sorting, Heap (Priority Queue) | Must Do | 65 min | [Three prompts](../../PRACTICE_HINTS.md#295) | Not Started |

[Previous lesson](../03-top-k/README.md) · [Next lesson](../05-two-heap-medians/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
