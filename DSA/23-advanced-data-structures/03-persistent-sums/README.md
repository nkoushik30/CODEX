# Persistent segment trees and immutable versions

## A — Purpose and contract

A PersistentSum is an immutable version over a fixed-size array. set(i,value) returns a new version while the old remains queryable. Nodes are immutable records. Only point assignments and range sums are provided; persistence itself does not add range updates.

## B — Invariant and correctness

Every node’s sum equals the sums of its immutable children. A point update rebuilds only nodes whose intervals contain the changed index; disjoint subtrees are safely shared. Unchanged versions retain their original roots and all reachable values. Induction from the replaced leaf to the root proves both the new sum and old-version preservation.

## C — State diagram

```text
old root -> old left -> old leaf0
new root -> new left -> new leaf0
Both roots share the entire unchanged right subtree.
```

## D — Algorithm steps

Build a balanced interval tree. For set, create a new leaf, recursively replace the selected child and create a new ancestor with recomputed sum. Reuse the other child by reference. Return a wrapper with the new root. Query any version using the ordinary overlap rules.

## E — Java implementation

[RangeStructures.java](../examples/RangeStructures.java) contains the complete implementation and demonstration main. Compile this source independently with Java 17 if you later choose to execute it. No new compilation or tests were run.

## F — Two normal and boundary dry runs

From [2,1,3,4], version v0 sums to 10. v1=v0.set(0,9) sums to 17; v0 remains 10. Independently v2=v0.set(3,0) sums to 6 and shares v0’s left subtree, not v1’s updated leaf. Boundary: an empty version sums [0,0) to 0 and rejects set. Setting a leaf to its existing value still creates a path; this implementation makes no deduplication promise.

## G — Baseline and optimized approaches

Copying a whole array costs O(n) per version. Path copying costs O(log n) new nodes. Fat nodes with versioned fields are another technique but require version lookup. Immutable linked stacks similarly share unchanged tails; arbitrary mutable objects are not persistent merely because several references exist.

## H — Complexity

O(n) initial build, O(log n) time/new nodes per assignment, O(log n) query and recursive depth. Keeping k versions costs O(n+k log n) reachable nodes in the worst case. Garbage collection may reclaim unreachable versions.

## I — Recognition

Historical queries, branching edits, undo snapshots and offline prefix-version queries suggest persistence. A frequency-based kth-order-statistic tree requires additional nonnegative count semantics, not this generic sum API.

## J — Mistakes and failure modes

Never mutate a shared child. Copying only the root while modifying descendants corrupts old versions. Do not claim O(log n) total space across unlimited retained versions. Persistence gives immutability of nodes, not a guarantee that all external containers are thread-safe.

## K — Practice

Original branching-version tasks below are the direct contract. Compare the persistent binary trie in Chapter 20 for prefix-count differencing. No unrelated judge ID is substituted.

## L — Worked reasoning

For four leaves and set at index 0, the copied path is [0,4)→[0,2)→[0,1): three new nodes. [1,2) and the whole [2,4) subtree remain shared. Only sums on this path can change.

## M — Exercises

3. Reproduce the operations above, draw the state after each update, and explain the boundary contracts. Then solve the variant in [separate exercises](../EXERCISES.md). [Answers](../SOLUTIONS.md#3-persistent-sums).

## N — Interview checks

Partial versus full persistence? Partial permits updates only to the newest version; this immutable wrapper permits updating any retained version. Why are shared subtrees safe? No node fields ever change.

## O — Revision and references

Review on days 1, 3, 7, 14 and 30. Original derivation and manual traces; no new official problem verification or execution claims. [Validation policy](../../VALIDATION_REPORT.md).

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [307. Range Sum Query - Mutable](https://leetcode.com/problems/range-sum-query-mutable/) | Medium | Design, Binary Indexed Tree, Segment Tree, Array, Divide and Conquer, Sqrt Decomposition | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#307) | Not Started |
| [327. Count of Range Sum](https://leetcode.com/problems/count-of-range-sum/) | Hard | Binary Indexed Tree, Segment Tree, Array, Binary Search, Divide and Conquer, Ordered Set, Treap, Merge Sort | Must Do | 65 min | [Three prompts](../../PRACTICE_HINTS.md#327) | Not Started |
| [406. Queue Reconstruction by Height](https://leetcode.com/problems/queue-reconstruction-by-height/) | Medium | Binary Indexed Tree, Segment Tree, Array, Sorting | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#406) | Not Started |

[Previous lesson](../02-segment-lazy/README.md) · [Next lesson](../04-sparse-table/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
