# Ordered sets, Java multisets and treaps

## A — Purpose and contract

TreeSet stores distinct sorted keys; TreeMap<Key,count> models multiplicities. The provided Multiset supports insert, remove-one, count, first, ceiling and immutable sorted snapshots, with long multiplicities. BalancedSets.Treap in Chapter14 provides an ordered set with rank/select, partition and join. Compile that file independently when studying it.

## B — Invariant and correctness

A multiset entry exists iff its count is positive, and total size is the sum of counts. Removing the last copy deletes the key. A treap maintains BST key order and random-priority heap order simultaneously. Rotations preserve inorder keys while restoring heap order. Subtree sizes support rank/select. Split partitions keys below a boundary from the rest; join requires every left key to be less than every right key.

## C — Diagram

```text
bag [4,4,1] -> TreeMap {1:1,4:2}
removeOne(4) -> {1:1,4:1}
treap: BST by key + heap by independent random priority
```

## D — Algorithm steps

For a bag, update the count and total together; remove zero-count entries. Use ceilingKey/floorKey for ordered neighbors. For treaps, descend by key, rotate on heap violations, and recompute metadata. Existing partition/join methods consume their input sets, transferring ownership rather than sharing mutable nodes.

## E — Java implementation

[Complete Java source](../examples/OrderedProbabilistic.java). Generated source has not been compiled or executed after the user’s testing waiver. Demonstration mains are examples, not recorded test results.

## F — Two normal and boundary traces

Normal bag: add4, add4, add1, removeOne4 gives sorted snapshot {1=1,4=1}, size2, first1 and ceiling2=4. Second normal: add−3 changes first to−3 while count4 remains1. Treap keys1,3,5 split at3 give {1} and {3,5}; joining ordered parts restores all keys. Boundary: remove absent key returns false; empty first/ceiling are empty; duplicate treap keys do not add multiplicity.

## G — Baseline and optimized approaches

An unsorted bag needs a scan for neighbors. TreeMap gives deterministic balanced operations. A treap offers expected balancing and convenient split/join; sorted-array binary search has cheap queries but O(n) insertion. Java TreeMap does not expose order-statistic ranks in O(log n).

## H — Complexity

TreeMap bag operations O(log d), d distinct keys; size O(1), snapshot O(d) time/space. Treap operations have expected O(log n) height/time and O(n) worst case; recursive stack follows height. Fixed seeded pseudorandom priorities aid reproducibility but do not guarantee balance against informed adversaries.

## I — Recognition

Ordered neighbor queries, duplicate-aware scheduling, dynamic ranks and split/join operations suggest these distinct variants. Choose exact duplicate and ownership semantics first.

## J — Mistakes and failures

TreeSet silently discards duplicates. Never decrement total size when removal failed. Do not compare ints by subtraction. Do not call expected treap depth a worst-case guarantee or join overlapping key ranges.

## K — Practice

LC220 Contains Duplicate III (Hard), LC729 My Calendar I (Medium), LC480 Sliding Window Median (Hard) are related ordered-structure tasks; they need their own window/interval/balancing logic. Allow 45–75 minutes. Metadata/access unverified; Not Started.

## L — Worked reasoning

Bag multiplicity is independent of ordered distinct rank: {1:1,4:2} has total3 but only2 keys. A treap subtree-size field in the supplied ordered SET counts keys, not bag copies. Adding bag order statistics would require count-weighted subtree metadata.

## M — Exercises

8. Reproduce both ordinary cases and boundary cases above; derive the proof without reading it. Then solve the corresponding [exercise](../EXERCISES.md). [Separate answer](../SOLUTIONS.md#8-ordered-multiset-treap).

## N — Interview checks

Why are snapshot entries safe? The method copies the map before wrapping it as unmodifiable. What does treap join require? Disjoint ordered ranges and ownership transfer. [Treap source](../../14-binary-search-trees/examples/BalancedSets.java).

## O — Revision and references

Review on days 1, 3, 7, 14 and 30. Original manual reasoning; external metadata/access remain unverified. [Execution policy](../../VALIDATION_REPORT.md).

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [307. Range Sum Query - Mutable](https://leetcode.com/problems/range-sum-query-mutable/) | Medium | Design, Binary Indexed Tree, Segment Tree, Array, Divide and Conquer, Sqrt Decomposition | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#307) | Not Started |
| [327. Count of Range Sum](https://leetcode.com/problems/count-of-range-sum/) | Hard | Binary Indexed Tree, Segment Tree, Array, Binary Search, Divide and Conquer, Ordered Set, Treap, Merge Sort | Must Do | 65 min | [Three prompts](../../PRACTICE_HINTS.md#327) | Not Started |
| [406. Queue Reconstruction by Height](https://leetcode.com/problems/queue-reconstruction-by-height/) | Medium | Binary Indexed Tree, Segment Tree, Array, Sorting | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#406) | Not Started |

[Previous lesson](../07-disjoint-sets/README.md) · [Next lesson](../09-interval-tree/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
