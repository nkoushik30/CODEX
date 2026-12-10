# Local peaks, ternary global search and unimodality conditions

## A — Purpose and contract

A local peak is at least its existing neighbors; missing endpoint neighbors impose no condition. weakPeakIndex finds one in any nonempty int array, not necessarily the global maximum. With adjacent unequal values its result is strict. TernaryMaximumIndex instead finds a global maximum only under trusted strict increase, optional global-maximum plateau, then strict decrease. Flat suboptimal shoulders or multiple peaks violate its contract. Both return−1 on empty and never mutate.

## B — Invariant and correctness

Binary peak keeps a region containing a weak local peak. A rising middle edge implies a peak to its right (follow increases until a drop/end); otherwise one remains at/before mid under the retained boundary condition. Set left=mid+1 or right=mid. Ternary compares two inner values: f(m1)<f(m2) rules out the left region under strict unimodality; > rules out the right; equality retains[m1,m2], which contains a global maximum by strictness outside the maximum plateau. Scan the final≤4 positions. A trusted condition is necessary; the routine does not spend O(n) validating it.

## C — Model

```text
local: [1,2,2,3] -> index1 is weak peak2, but global value3 is later
strict mountain: [1,3,7,9,8,4,0] -> unique global peak at3
ternary comparisons require one global unimodal shape
```

## D — Steps

Peak compares mid and mid+1 while left<right, so mid+1 is in range. Ternary uses thirds only while right−left>3, compares inner points, then directly scans leftovers to avoid discrete nonprogress. It returns any maximum, not a globally leftmost plateau position. Continuous ternary variants need separate stopping/rounding and objective-cost analysis.

## E — Complete Java

[SearchExtensions.java](../examples/SearchExtensions.java): weakPeakIndex,ternaryMaximumIndex. [SearchChecks.java](../tests/SearchChecks.java) checks local neighbors on arbitrary generated arrays and global values on constructed strictly increasing/decreasing mountains with maximum plateaus. It does not assert correctness outside ternary's domain.

## F — Normal and boundary dry runs

Peak normal[1,2,3,1]: (0,3) mid1 rises2<3→left2; mid2 falls3>1→right2; return2. Tricky[1,2,2,3]: mid1 equal→right1; mid0 rises→left1; returns1, a valid weak2 but not global3. Singleton0 index; empty−1.

Ternary normal[1,3,7,9,8,4,0]: thirds indices2/4 have7<8, set left3; interval3..6 is small, scan gives index3/value9. Tricky[1,3,9,9,9,4,0]: inner2/4 both9, retain2..4; scan returns a maximum (any allowed). Invalid[0,0,0,0,0,1] has flat low shoulders: equality can discard the true far-right maximum. This counterexample explains strictness rather than a promised supported input.

## G — Approaches

A linear global scan O(n) works for arbitrary arrays. Binary local-peak search O(log n) solves a weaker objective without global unimodality. Under strict unimodality a binary slope peak is also global and usually simpler than ternary on discrete arrays. Ternary is a general objective-comparison technique when a slope relation is unavailable; never apply it to arbitrary multimodal functions.

## H — Complexity

Both discrete searches O(log(n+1)) comparisons/O(1) workspace under their own contracts. A local peak need not maximize globally. Ternary recurrence shrinks by roughly2/3, then constant final scan. For expensive objectives multiply by evaluation cost; a numerical continuous implementation only approximates an optimum and requires finite-domain/error policy.

## I — Recognition

“Find any local peak” differs from “global optimum of a unimodal objective.” Determine strict versus weak and local versus global before selecting the search. A mountain-array promise supplies structure; a generic array does not.

## J — Common mistakes

Do not claim weakPeak finds the global maximum, ignore adjacent-equality policy in a strict-peak task, shrink equal ternary values across flat suboptimal regions, or loop discrete thirds until endpoints coincide without a small-interval scan. A plotted function looking single-peaked is not a proof.

## K — Practice

[162. Find Peak Element](https://leetcode.com/problems/find-peak-element/) (reported Medium), [852. Peak Index in a Mountain Array](https://leetcode.com/problems/peak-index-in-a-mountain-array/) (Medium), plus original ternary strictness/plateau exercises. Official metadata/access unverified. Must Do162, Recommended852;30/25 minutes; Not Started.162's adjacent-unequal condition makes our weak result strict;852's mountain makes it global.

## L — Worked task

Local162 summary[1,2,1,3,5,6,4] may return index5/value6; index1/value2 is also a valid local peak. A requirement for the largest peak would be another task. For a strictly unimodal mountain, the sole peak is global, so the same slope search satisfies852 under that stronger input promise.

## M — Exercises

1. Validate weak peaks against neighbors on arbitrary arrays, including equal plateaus/endpoints.
2. Construct valid ternary mountains/maximum plateaus and a flat-low-shoulder counterexample; explain exactly which precondition fails. [Answers](../SOLUTIONS.md).

## N — Interview checks

Why can slopes find a local peak? Following a rise must stop at a peak/end. Why ternary strictness? Equality must imply a retained maximum between points. Is a final scan necessary? It guarantees discrete termination. Why no leftmost guarantee? Shrinking may discard earlier equal maxima while retaining another.

## O — Revision and references

State domain and output strength first. CP ternary source retrieved2026-12-09, pinned9392ad98aabadd2bc2feab65b91881918dfe560e; [receipt](../../research/source-checks.json). Implementations/traces are original.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Solutions](../SOLUTIONS.md) · [Handbook](../../README.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [162. Find Peak Element](https://leetcode.com/problems/find-peak-element/) | Medium | Array, Binary Search | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#162) | Not Started |
| [852. Peak Index in a Mountain Array](https://leetcode.com/problems/peak-index-in-a-mountain-array/) | Medium | Array, Binary Search, Ternary Search | Recommended | 40 min | [Three prompts](../../PRACTICE_HINTS.md#852) | Not Started |
| [704. Binary Search](https://leetcode.com/problems/binary-search/) | Easy | Array, Binary Search | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#704) | Not Started |

[Previous lesson](../02-rotated-arrays/README.md) · [Next lesson](../04-answer-greedy/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
