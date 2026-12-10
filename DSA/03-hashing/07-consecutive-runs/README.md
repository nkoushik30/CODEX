# Longest consecutive values with a start-only set scan

## A — Consecutive values, arbitrary positions

Find the longest run of integer values differing by1, regardless of original array positions. Duplicates do not lengthen a run. This is neither longest increasing subsequence nor a contiguous input subarray. A set removes duplicate values; scan only values whose predecessor is absent.

Every int is valid, including MIN/MAX. The input is non-null and unmodified; empty returns0. We return only length, so equal-length runs need no tie rule.

## B — Invariant and proof

Every maximal consecutive value component has exactly one smallest value, whose predecessor is absent or below MIN_VALUE. Starting only there visits the entire component exactly once. Values with a present predecessor skip expansion, so a long component is not rescanned from every member. Every distinct value belongs to one component and is counted in one expansion, proving both completeness and total linear visit count.

Before evaluating x−1 or x+1, guard the integer boundary. MIN_VALUE has no representable predecessor and MAX_VALUE no successor. Wraparound would falsely connect opposite extremes into a run.

## C — Model

```text
input [100,4,200,1,3,2,2]
set components [1,2,3,4] [100] [200]
start checks: 1,100,200 expand; 2,3,4 skip
```

## D — Steps

Build HashSet<Integer>. For each distinct v, skip if v!=MIN and v−1 exists. Otherwise follow successive values while x!=MAX and x+1 exists, count length, update maximum. Set iteration order is irrelevant because the proof does not depend on visitation order.

## E — Java

[HashPatterns.java](../examples/HashPatterns.java), longestConsecutive, includes normal/boundary smoke checks. [HashApplicationChecks.java](../tests/HashApplicationChecks.java) compares with a brute reference that starts from every input value and repeatedly scans the original array, including extreme ints. The oracle intentionally does not use the optimized start-only set rule.

## F — Two dry runs

Normal[100,4,200,1,3,2]: starts100→length1,200→1,1→visit2,3,4→length4. Values2,3,4 have predecessors and skip. Result4 regardless of set iteration order.

Tricky[MAX_VALUE,MIN_VALUE,MIN_VALUE+1]: MIN starts and advances once→length2, then stops. MAX has no successor and gives1. No wraparound joins MAX to MIN. Duplicates[7,7,7] collapse to one value and result1; empty gives0.

## G — Approaches

Trying every starting value and rescanning for successors can be quadratic or worse with naive membership. Sorting a copy takes O(n log n), then one scan skips duplicates and counts runs with boundary-safe differences. Hashing gives expected O(n) total work with O(n) memory. Union-find can merge neighboring values but is unnecessary complexity for this static length task.

## H — Complexity

Set construction expected O(n). Outer start checks O(d), expansions visit d distinct values total, so expected O(n) time and O(d) space under normal hashing assumptions. The inner while is not automatically quadratic: its visits are disjoint across starts. Worst hash behavior degrades the cost of individual set operations. Run length cannot exceed the number of input elements, so int length is safe.

## I — Recognition

“Consecutive values in any order” suggests membership and component starts. “Increasing while preserving input order” is LIS; “adjacent array elements consecutive” is a direct contiguous scan. State the distinction with a counterexample before implementing.

## J — Mistakes

Starting from every set member can revisit a run quadratically. Duplicates must not increment length. Sorting in place changes the caller's array. MAX+1 and MIN−1 wrap; a missing boundary guard changes the mathematical domain.

## K — Practice

[128. Longest Consecutive Sequence](https://leetcode.com/problems/longest-consecutive-sequence/) (reported Medium), [217. Contains Duplicate](https://leetcode.com/problems/contains-duplicate/) (Easy). Official metadata/access unverified. Must Do128, Recommended217;30/15 minutes; Not Started. The original extreme-boundary exercise is required even if a judge's current range is narrower.

## L — Worked task

Local128 example[0,3,7,2,5,8,4,6,0,1] deduplicates repeated0, starts at0, follows1..8 and returns9. The input's first contiguous segment0,3 is not itself a consecutive run; the answer describes available values, not original positions.

## M — Exercises

1. Implement start-only expansion and compare with sorting/brute scanning.
2. Test MIN/MAX together and explain why they are not adjacent. Produce an input separating this task from LIS.

[Answers](../SOLUTIONS.md).

## N — Interview checks

**Why only one start per component?** Every other member has its predecessor. **Why is nested scanning linear?** Expansions are disjoint. **Does input order matter?** No. **Do hash sets have sorted iteration?** No, and this algorithm does not require it.

## O — Revision

Explain total work by charging every distinct value once, then test a duplicate and an integer boundary. [HashSet source receipt](../../research/source-checks.json), retrieved2026-12-09, supports API assumptions; component proof and code here are original.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Answers](../SOLUTIONS.md) · [Handbook](../../README.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [128. Longest Consecutive Sequence](https://leetcode.com/problems/longest-consecutive-sequence/) | Medium | Union Find, Array, Hash Table | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#128) | Not Started |
| [1. Two Sum](https://leetcode.com/problems/two-sum/) | Easy | Array, Hash Table | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#1) | Not Started |
| [15. 3Sum](https://leetcode.com/problems/3sum/) | Medium | Array, Two Pointers, Sorting | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#15) | Not Started |

[Previous lesson](../06-anagram-groups/README.md) · [Next lesson](../08-hash-designs/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
