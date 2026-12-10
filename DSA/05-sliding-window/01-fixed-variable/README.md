# Fixed windows, monotone variable windows and shortest nonnegative sums

## A — Maintain one contiguous range

A fixed window has a prescribed length; adding one new item and removing one old item preserves its size. A variable window needs a justified validity relationship when endpoints move. Nonnegative-sum thresholds supply such monotonicity; arbitrary signed sums do not. Longest valid windows usually shrink while invalid, whereas shortest qualifying windows shrink while valid and record before breaking feasibility.

Fixed maximum sum requires1≤width≤n; invalid widths reject, including empty input. Nonnegative shortest-sum permits zeros, rejects negatives, returns0 when no positive-target answer exists and defines target≤0 to allow the empty length0. Do not assume this empty-range policy applies to every other method.

## B — Invariants and proof

Fixed sum equals the exact sum of current width-w interval. Advancing right adds its value and removes the prior left, preserving the equality. Every width-w interval is considered once, so the maximum is correct even with negative elements.

For shortest sum≥target>0 over nonnegative values, sum is the current interval's sum. Expand right; while qualifying, record length and remove left. Deletion cannot increase a nonnegative sum, so once invalid, further deletion cannot restore qualification. Every potentially shorter qualifying range ending here is considered. A discarded left already yielded its earliest qualifying end, so any later end with that same left would be longer and cannot improve the recorded answer.

## C — Diagram

```text
fixed width2: [2,-1],5,1 -> 2,[-1,5],1 -> 2,-1,[5,1]
variable: add right until valid; record; remove left while still valid
```

## D — Steps

Initialize fixed sum with the first full window and set best to that sum (not0). Roll add/remove and update best. For nonnegative shortest, validate domain first, handle target≤0, then expand and contract while sum≥target. A best0 sentinel distinguishes “no qualifying positive length yet” without reserving a legitimate large length.

## E — Java

[WindowPatterns.java](../examples/WindowPatterns.java): maxFixedWindowSum. [WindowApplications.java](../examples/WindowApplications.java): minimumLengthNonnegative. [WindowChecks.java](../tests/WindowChecks.java) enumerates every fixed interval sum and every candidate shortest range independently; full validation uses Java17. All arguments non-null and arrays unmodified.

## F — Two dry runs per algorithm

Fixed normal[2,-1,5,1],width2: first sum1/best1; add5 remove2→sum4/best4; add1 remove−1→sum6/best6. Tricky[-5,-2,-3],width2: first−7, next−5, answer−5. Initial best0 would be incorrect. Width1 selects the maximum individual value; width n the whole sum.

Shortest normal[2,3,1,2,4,3],target7: right0/1/2 sums2,5,6; right3 sum8 records length4, removes2→6. Right4 sum10 records length4, removes3→7 records3, removes1→6. Right5 sum9 records3, removes2→7 records2, removes4→3. Best2 from[4,3].

Tricky[0,0,5],target5: at right2 sum5, record3/remove0, still5 record2/remove0, still5 record1/remove5→0; answer1. Zeros do not break monotonicity. Empty/positive target has no answer0; target0 permits empty0; negative input rejects even if target≤0.

## G — Approaches

Recomputing every fixed sum costs O(nw); rolling gives O(n) and prefix sums offer another O(n) preprocessing/O(1) specified-range approach. Brute shortest sums O(n²); nonnegative expand/shrink O(n). Arbitrary signed shortest sums need a different invariant, such as [prefix/deque](../06-failure-signed/README.md), rather than claiming this loop still works.

## H — Complexity

Fixed Θ(n) time/O(1) storage. Shortest Θ(n) time including domain validation/O(1) storage; each endpoint moves at most n. Int-array sums fit long for int-indexed lengths. Scalar output needs no substring/array copy. Invalid fixed sizes reject instead of returning an arbitrary sentinel sum.

## I — Recognition

“Exactly w consecutive elements” suggests rolling state. “Shortest sum threshold” over nonnegative values suggests shrink while qualifying. Always test a signed counterexample before applying sum monotonicity. “Longest valid” requires the opposite shrink condition and a separately proved predicate.

## J — Mistakes

Do not initialize a maximum to0 for all-negative input, forget the outgoing element, update a shortest answer after losing validity, or ignore zeros while shrinking. An O(n) endpoint bound does not prove correctness without the safe-discard argument.

## K — Practice

[643. Maximum Average Subarray I](https://leetcode.com/problems/maximum-average-subarray-i/) (reported Easy), [209. Minimum Size Subarray Sum](https://leetcode.com/problems/minimum-size-subarray-sum/) (Medium), [1456. Maximum Number of Vowels in a Substring of Given Length](https://leetcode.com/problems/maximum-number-of-vowels-in-a-substring-of-given-length/) (Medium). Official metadata/access unverified. Recommended643/1456, Must Do209;20/30/25 minutes; Not Started.643 maximizes sum then divides by fixed width;1456 rolls a vowel count under an explicit alphabet policy.

## L — Worked task

Local209 summary[2,3,1,2,4,3],target7 returns2, as the paired trace shows. Single4 or3 cannot reach7; pair[4,3] can, proving the found length2 is optimal. Local643 summary[1,12,-5,-6,50,3],width4 has sums2,51,42, so best average51/4=12.75; divide in floating point after finding the exact best long sum.

## M — Exercises

1. Implement fixed maximum sum and compare every width against direct range sums, including all-negative values.
2. Implement shortest nonnegative threshold with zero/empty/domain tests, then explain why the same shrink rule fails on signed values.

[Separate answers](../SOLUTIONS.md).

## N — Interview checks

**Why both loops linear?** No endpoint moves backward. **Why zeros allowed?** Removing them cannot increase sum and repeated valid shrinking is safe. **Why best first sum?** All candidate sums may be negative. **Why target policy?** Empty ranges and “no answer” must be defined explicitly.

## O — Revision

Write state, entry/exit updates, record point and monotonicity proof. Independent oracle tests are executable evidence; related [prefix lessons](../../06-prefix-range/README.md) and [reference receipts](../../research/source-checks.json) show the broader curriculum context.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Solutions](../SOLUTIONS.md) · [Handbook](../../README.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [1456. Maximum Number of Vowels in a Substring of Given Length](https://leetcode.com/problems/maximum-number-of-vowels-in-a-substring-of-given-length/) | Medium | String, Sliding Window | Recommended | 40 min | [Three prompts](../../PRACTICE_HINTS.md#1456) | Not Started |
| [209. Minimum Size Subarray Sum](https://leetcode.com/problems/minimum-size-subarray-sum/) | Medium | Array, Binary Search, Prefix Sum, Sliding Window | Recommended | 40 min | [Three prompts](../../PRACTICE_HINTS.md#209) | Not Started |
| [643. Maximum Average Subarray I](https://leetcode.com/problems/maximum-average-subarray-i/) | Easy | Array, Sliding Window | Recommended | 25 min | [Three prompts](../../PRACTICE_HINTS.md#643) | Not Started |

[Previous lesson](../../04-two-pointers/05-fast-slow/README.md) · [Next lesson](../02-distinct-counts/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
