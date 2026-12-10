# Same-direction pointers, duplicate compaction and partition boundaries

## A — Separate reading from writing

Same-direction pointers maintain a meaningful output prefix while scanning an unread suffix. They appear in stable filtering, duplicate removal and move-zero tasks. A returned logical length defines the useful prefix; cells beyond it need not be cleared. Partitioning instead divides the sequence by a predicate and may discard original order. State whether stability matters.

Here sorted compaction trusts a nondecreasing non-null array and retains at most limit copies of each value. Negative limits reject; zero returns0 without changing input. Array partition variants are taught in the linked substantive [array foundations](../../01-arrays/01-array-foundations/README.md) and [Dutch partition lesson](../../01-arrays/03-partition-selection/README.md), with complete Java and tests.

## B — Invariant and correctness

Before processing read, output[0:write) is the correct retained version of the processed prefix and write≤read. For unique compaction, append when current differs from the last retained value. For at-most-limit, append if write<limit or current differs from output[write−limit]. Sortedness groups equal values contiguously: equality at that older retained position means the current value already occupies limit output slots. Otherwise another occurrence is permitted. Writes never pass read, so unread values remain available.

For a same-direction predicate partition maintain accepted[0:boundary), rejected[boundary:read), unread[read:n). On acceptance swap into boundary and increment it. This partitions in O(n)/O(1) but can reorder rejects, so it is not stable. Stable compaction can preserve just accepted values; preserving both partitions stably requires a different copying/rotation strategy.

## C — Diagram

```text
before read: [retained output | processed leftover | unread]
                          write                  read
at most2: [1,1,1,2,2,3] -> meaningful prefix [1,1,2,2,3]
```

## D — Steps

Scan each original value once, apply the retained-prefix test, and write accepted values at write++. Return write. For unique-only removal seed the first item if any. Predicate partition swaps accepted items across the boundary; Dutch three-way partition additionally maintains an unexamined region and does not advance the current index after swapping from the right.

## E — Code

[TwoPointerPatterns.java](../examples/TwoPointerPatterns.java): removeDuplicatesSorted. [PointerApplications.java](../examples/PointerApplications.java): keepAtMost. [ArrayBasics.java](../../01-arrays/examples/ArrayBasics.java): stable compaction/moveZeros/unstable and copy-stable partition. [ArrayAlgorithms.java](../../01-arrays/examples/ArrayAlgorithms.java): validated Dutch colors. Full root verification includes these sources/suites; tests for at-most compaction independently count occurrences in each processed sorted prefix.

## F — Two dry runs per pattern

Unique normal[1,1,2,2,3]: write initially1; read1 equal→skip; read2 value2→write index1, write2; read3 value2 equal→skip; read4 value3→write index2, return3/prefix[1,2,3]. Boundary empty returns0; all[7,7,7] returns1/prefix[7].

At-most normal[1,1,1,2,2,3],limit2: write counts1,2,2,3,4,5; the third1 equals output[0] and skips, two2s compare against retained1s and append,3 appends. Prefix[1,1,2,2,3]. Tricky limit0 returns0 immediately; limit1 reduces to unique compaction; limit larger than n retains everything. Negative rejects.

Predicate partition normal[3,-1,2,-2],accept negative: read0 rejects; read1 swaps−1 with3→[-1,3,2,-2],boundary1; read2 rejects; read3 swaps−2 with3→[-1,-2,2,3],boundary2. Reject order changed from[3,2] to[2,3], demonstrating instability. Boundary no accepted values leaves boundary0; all accepted yields n. Dutch normal/invalid-input traces are fully worked in the linked array lesson, not a claim that this two-way invariant covers three-way swaps unchanged.

## G — Approaches

Building a new retained list is straightforward O(n) extra space. Same-array stable accepted-prefix compaction uses O(1) workspace. Removing from the middle repeatedly shifts elements and can cost O(n²). Stable two-sided partition by copying uses O(n) space; in-place rotation-based stable approaches trade additional movement/time for reduced storage.

## H — Complexity

Compaction and two-way boundary partition Θ(n) time/O(1) extra space. The meaningful output reuses the array; copying it for a caller costs O(result length). Sortedness is a precondition, not checked by these APIs; adding validation costs one linear pass but does not change asymptotic time. Dutch validation likewise takes O(n) before mutation and is explicit in its own source.

## I — Recognition

“In place,” “remove,” “retain order,” and “return new length” suggest read/write boundaries. “Partition by property” requires checking whether both groups must be stable. “At most k duplicates” suggests comparing against the kth prior retained position on sorted data.

## J — Mistakes

Do not inspect stale suffix cells as output, compare against the wrong original position after writes, claim stable two-sided order from swaps, or use the duplicate rule on unsorted data. Writing accepted values after the read index can destroy unread input. For Dutch colors, swapped-in right values still need classification.

## K — Practice

[26. Remove Duplicates from Sorted Array](https://leetcode.com/problems/remove-duplicates-from-sorted-array/) (reported Easy), [80. Remove Duplicates from Sorted Array II](https://leetcode.com/problems/remove-duplicates-from-sorted-array-ii/) (Medium), [27. Remove Element](https://leetcode.com/problems/remove-element/) (Easy), [283. Move Zeroes](https://leetcode.com/problems/move-zeroes/) (Easy). Official metadata/access unverified. Must Do26/283, Recommended80/27;20–30 minutes; Not Started.

## L — Worked task

Local80 summary[0,0,1,1,1,1,2,3,3] with limit2 retains[0,0,1,1,2,3,3], length7. Extra1s compare equal to the value two retained slots behind and are skipped. Any stale values after index6 are irrelevant to the returned-prefix contract.

## M — Exercises

1. Implement unique/at-most-limit compaction and compare meaningful prefixes with independently counted occurrences.
2. Show the unstable partition trace above and implement the stable-copy alternative; explain which order each guarantees.

[Answers](../SOLUTIONS.md).

## N — Interview checks

**Why write≤read?** Prevents unread corruption. **Why sortedness?** Equal values must form a contiguous group. **Does O(1) extra memory imply no mutation?** No, the output reuses and changes input. **Why not clear the suffix?** It is outside the specified logical output.

## O — Revision

Draw processed/output/unread regions before coding. Review linked array proofs/tests for partition variants. [Java references](../../research/source-checks.json), retrieved2026-12-09, plus independently authored invariants/code.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Solutions](../SOLUTIONS.md) · [Handbook](../../README.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [26. Remove Duplicates from Sorted Array](https://leetcode.com/problems/remove-duplicates-from-sorted-array/) | Easy | Array, Two Pointers | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#26) | Not Started |
| [80. Remove Duplicates from Sorted Array II](https://leetcode.com/problems/remove-duplicates-from-sorted-array-ii/) | Medium | Array, Two Pointers | Recommended | 40 min | [Three prompts](../../PRACTICE_HINTS.md#80) | Not Started |
| [141. Linked List Cycle](https://leetcode.com/problems/linked-list-cycle/) | Easy | Hash Table, Linked List, Two Pointers, Floyd Cycle Detection | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#141) | Not Started |

[Previous lesson](../01-sorted-sums/README.md) · [Next lesson](../03-palindromes-water/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
