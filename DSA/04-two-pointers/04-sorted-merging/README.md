# Merging sorted sequences with forward and backward pointers

## A — Choose where output can safely go

Two sorted sequences can be merged by repeatedly selecting the smaller front. If the first array already contains a sorted meaningful prefix and spare trailing capacity, write backward by selecting the larger tail; forward writes could overwrite unread first-array elements. Both algorithms trust sorted input. The in-place method requires distinct source arrays and validated prefix lengths/capacity.

Equal values retain their multiplicity. For record-like payloads, choosing first on a forward tie (or second on a backward tie) preserves first-source-before-second-source order. Here payloads are ints, so equal-source identity is not observable in the output.

## B — Invariants and proofs

Forward: output before write is the sorted merge of consumed prefixes; remaining minima are at the two unread fronts. Choosing the smaller is the smallest possible next output, preserving sortedness and completeness. When one source ends, append the other remainder.

Backward: destination after write is the correct largest suffix. Choose the larger unread tail. Because destination has room for both remaining prefixes, writing from the back cannot overwrite first-array values still needed at a≤write. Once the second source is exhausted, the remaining first prefix is already correctly positioned and requires no copying. Distinct arrays prevent aliasing from invalidating unread-source assumptions.

## C — Diagram

```text
first [1,3,_,_]  second [2,4]
backward largest choices: 4 -> 3 -> 2 ; 1 already in place
forward new output:        1 -> 2 -> 3 -> 4
```

## D — Steps

New output uses checked length addition, two source indices and one write index. Backward output validates nonnegative lengths, second prefix bounds, destination room and nonaliasing; set a=m−1,b=n−1,write=m+n−1. While b≥0 select first[a] if available and larger, otherwise second[b], then decrement the selected pointer and write.

## E — Java

[PointerApplications.java](../examples/PointerApplications.java): mergeSorted/mergeIntoFirst. [PointerApplicationsChecks.java](../tests/PointerApplicationsChecks.java) compares both with concatenation followed by an independent library sort, over empty/duplicate/random arrays. The full Java17 validator executes these methods and isolates conventional merge adapter checks.

## F — Two dry runs per method

Forward normal[1,3]/[2,4]: compare1/2→1,3/2→2,3/4→3, first ends, append4→[1,2,3,4]. Boundary[]/[1,1] copies second unchanged, preserving both copies. Empty/empty gives[].

Backward normal first[1,3,0,0],m2; second[2,4],n2: write3 takes4→[1,3,0,4]; write2 takes3→[1,3,3,4]; write1 takes2→[1,2,3,4]; second ends, stop. Tricky first[2,0],m1; second[1],n1: write1 takes2→[2,2]; write0 takes1→[1,2]. A forward write of1 at0 would destroy unread2. Empty first prefix copies all second; empty second leaves first unchanged.

## G — Approaches

Concatenate/sort costs O((m+n)log(m+n)) work and ignores existing order. Repeated insertion into the front may shift O(mn) cells. Forward merging achieves O(m+n) with output storage; backward merging achieves O(m+n) with spare destination capacity and O(1) workspace. Without spare capacity, merging two separate fixed arrays in place is a different contract/tradeoff.

## H — Complexity

Forward Θ(m+n) time and Θ(m+n) new output, O(1) other workspace. Backward O(m+n) time/O(1) extra memory; it may stop once second is exhausted. Capacity/alias checks are O(1); sorting is trusted, not scanned for validation. Checked new-output length prevents integer wrap but does not prevent allocation failure for huge arrays.

## I — Recognition

Sorted inputs suggest merging rather than resorting. Spare trailing capacity suggests backward writing. A streaming merge uses the same front-minimum invariant with iterators; many sorted sequences can use a heap rather than pairwise endpoint choices.

## J — Mistakes

Do not treat placeholder zeros as meaningful data, overwrite unread first values from the front, lose leftover second values, or forget the empty-prefix case. Passing the same array as both sources violates this method and rejects. Prefix counts refer to used lengths, not full capacities.

## K — Practice

[88. Merge Sorted Array](https://leetcode.com/problems/merge-sorted-array/) (reported Easy), [21. Merge Two Sorted Lists](https://leetcode.com/problems/merge-two-sorted-lists/) (Easy), [986. Interval List Intersections](https://leetcode.com/problems/interval-list-intersections/) (Medium). Metadata/access unverified. Must Do88/21, Recommended986;25/25/35 minutes; Not Started. Linked merge/interval intersection need their own node/endpoint invariants; they are related applications, not identical code.

## L — Worked task

Local88 summary first[1,2,3,0,0,0],m3; second[2,5,6],n3 yields[1,2,2,3,5,6]. Backward selection writes6,5,3, then second2 on tie, then first2, leaving1. Trailing zeros are storage capacity; legitimate zero values inside either meaningful prefix must remain as data.

## M — Exercises

1. Implement both merges and compare with concatenate-and-sort on random sorted inputs.
2. Prove why backward writing preserves unread values; reject insufficient room/invalid counts/alias, and test empty prefixes and repeated zeros.

[Answers](../SOLUTIONS.md).

## N — Interview checks

**Why backward?** The free region is at the end. **Why while b≥0 only?** Any unconsumed first prefix is already positioned. **Why tie policy?** Stable source ordering when payloads carry identity. **Does spare capacity imply meaningful zeros?** No, counts define meaningful ranges.

## O — Revision

Draw unread first/second and written suffix, then trace one overwrite counterexample. Implementations/proofs are original; [Java reference receipts](../../research/source-checks.json) support array/integer assumptions. [Chapter](../README.md).

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Solutions](../SOLUTIONS.md) · [Handbook](../../README.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [88. Merge Sorted Array](https://leetcode.com/problems/merge-sorted-array/) | Easy | Array, Two Pointers, Sorting | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#88) | Not Started |
| [141. Linked List Cycle](https://leetcode.com/problems/linked-list-cycle/) | Easy | Hash Table, Linked List, Two Pointers, Floyd Cycle Detection | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#141) | Not Started |
| [11. Container With Most Water](https://leetcode.com/problems/container-with-most-water/) | Medium | Greedy, Array, Two Pointers | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#11) | Not Started |

[Previous lesson](../03-palindromes-water/README.md) · [Next lesson](../05-fast-slow/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
