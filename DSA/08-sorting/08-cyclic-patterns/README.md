# Cyclic placement as a bounded-domain sorting pattern

## A — Purpose and contract

Cyclic placement uses value→destination mapping rather than comparisons. The canonical cyclicSortPermutation sorts a permutation of1..n by swapping value v into index v−1. It validates the value range before mutation and detects duplicate destinations during placement; a duplicate failure may leave a partially reordered array. It is not a general sort for arbitrary ints/duplicates. Related missing-value variants have their own duplicate/range guards and are already taught in the substantive Arrays cyclic lesson.

## B — Invariant and correctness

At current i, if values[i] belongs elsewhere, swapping to values[i]−1 places that value into its final slot. With a true permutation the target slot cannot already contain the same value unless current is correct. Each effective swap fixes at least one destination, so at most O(n) swaps occur; when current is correct advance i. After all positions advanced, values[i]=i+1. Range prevalidation prevents out-of-range destinations; the target-equality guard detects duplicates and stops infinite swaps, potentially after earlier mutations.

## C — Model

```text
[3,1,2] -> swap index0 with2 ->[2,1,3]
        -> swap index0 with1 ->[1,2,3]
value3 belongs index2; value2 belongs index1
```

## D — Steps

Validate every value1..n first, then place until each current index is correct, rejecting a duplicate when the target already holds the same value. For missing/duplicate variants use their explicitly different contracts and target-equality guards; do not reuse the permutation sorter unchanged. Out-of-range rejection occurs before mutation; duplicate rejection can occur after swaps. No membership structure is allocated.

## E — Complete Java

Canonical [ArrayFamilies.java](../../01-arrays/examples/ArrayFamilies.java): cyclicSortPermutation and related missing-value methods. [Full A–O cyclic/permutation lesson](../../01-arrays/08-cyclic-and-permutation/README.md) includes ordinary/invalid/missing/permutation traces and separate answers. [ArrayFamiliesChecks.java](../../01-arrays/tests/ArrayFamiliesChecks.java) tests all small permutations and guards. Root validation executes these shared checks.

## F — Normal and boundary dry runs

Normal[3,1,2] follows the diagram and sorts after two swaps. Tricky[1,1] hits the duplicate guard without a swap. For[2,3,2], swaps produce[3,2,2] then[2,2,3] before the duplicate2 guard throws, demonstrating allowed partial mutation. Empty is the unique empty permutation and remains empty. [2,1] swaps once; already[1,2,3] only advances. Missing-value variants including duplicates/values outside1..n use separate source methods and their own shared detailed traces.

## G — Approaches

General comparison sorts need O(n log n) efficient worst work and handle wider domains. Direct counting needs key-range memory. Cyclic placement achieves O(n) placement for a strong destination mapping. A general rearrangement with nonunique values cannot infer one destination per value without extra rules.

## H — Complexity

Range validation and placement together take O(n) time/O(1) auxiliary space; uniqueness is enforced through destination checks rather than a separate membership table. A checked-no-mutation-on-any-invalid-input API would require a separate validation policy and its associated cost. Shared missing-value APIs have distinct contracts.

## I — Recognition

Values1..n with a unique expected position suggest cyclic placement, missing or duplicate analysis. Arbitrary values/no bounded mapping suggest another sorting/searching method. Input promises are algorithmic resources, not optional documentation.

## J — Common mistakes

Do not claim general sorting, index by unchecked v−1, loop on duplicate identical destinations, claim duplicate failure always leaves input unchanged, or count a catalog link as a taught algorithm. The linked shared lesson supplies complete canonical code/tests, not just a topic label.

## K — Practice

[448. Find All Numbers Disappeared in an Array](https://leetcode.com/problems/find-all-numbers-disappeared-in-an-array/) (reported Easy), [41. First Missing Positive](https://leetcode.com/problems/first-missing-positive/) (Hard), [268. Missing Number](https://leetcode.com/problems/missing-number/) (Easy). Official metadata/access unverified. Must Do41/448, Recommended268;25–45 minutes; Not Started. These use related but different input/output contracts taught in Arrays.

## L — Worked task

For permutation[3,1,2], the value3 fixes index2 and value2 fixes index1; index0 then must hold1. For missing[4,3,2,7,8,2,3,1], duplicates mean a generic permutation sorter must reject; the dedicated missing-in-range method instead guards repeated target values then reads mismatches. Contract selection precedes swapping.

## M — Exercises

1. Test all small permutations, out-of-range rejection before mutation, and the allowed partial-mutation duplicate example.
2. Explain why missing/duplicate variants need target guards and state the range-validation and duplicate-failure mutation policy. [Answers](../SOLUTIONS.md).

## N — Interview checks

Why linear placement? Every useful swap fixes a destination. Why duplicates problematic? Destination already occupied by same value can stall. Why total space O(1)? Range scanning/destination checks need no membership table. Why not apply to negatives? They have no valid1..n destination under this contract.

## O — Revision and references

State value→position mapping and all validation/mutation rules. Full shared original instruction/source/references: [Arrays cyclic lesson](../../01-arrays/08-cyclic-and-permutation/README.md), [research limitations](../../REFERENCES.md).

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Solutions](../SOLUTIONS.md) · [Handbook](../../README.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [169. Majority Element](https://leetcode.com/problems/majority-element/) | Easy | Array, Hash Table, Divide and Conquer, Counting, Sorting, Boyer-Moore Voting | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#169) | Not Started |
| [56. Merge Intervals](https://leetcode.com/problems/merge-intervals/) | Medium | Array, Sorting, Quick Sort | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#56) | Not Started |
| [315. Count of Smaller Numbers After Self](https://leetcode.com/problems/count-of-smaller-numbers-after-self/) | Hard | Binary Indexed Tree, Segment Tree, Array, Binary Search, Divide and Conquer, Ordered Set, Treap, Merge Sort | Must Do | 65 min | [Three prompts](../../PRACTICE_HINTS.md#315) | Not Started |

[Previous lesson](../07-java-selection/README.md) · [Next lesson](../../09-recursion-divide-conquer/01-functions-frames/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
