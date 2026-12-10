# Quadratic LIS/LDS with parent reconstruction

## A — Purpose and contract

A subsequence preserves index order but may skip values. Increasing/decreasing here is STRICT, so equal values cannot extend a chain. lisQuadratic and ldsQuadratic return one maximum-length index/value witness; empty input returns two empty lists. Values can span the full int range. Ties keep the first strict improvement, not a lexicographic-minimum guarantee.

## B — State and correctness

L[i] is the longest legal monotone subsequence ending exactly at i. Base L[i]=1. For each j<i with value[j]<value[i] (or> for decreasing), consider L[j]+1 and remember a maximizing predecessor. Every non-singleton optimum ending i has such a previous index, so induction proves the recurrence. The global optimum is max_i L[i], not necessarily the last state. Parents always point to a smaller index, guaranteeing finite reconstruction.

## C — State diagram

```text
input [10,9,2,5,3,7,101,18]
LIS ending lengths [1,1,1,2,2,3,4,4]
quadratic witness indices[2,3,5,6], values[2,5,7,101]
LDS witness [10,9,5,3], indices[0,1,3,4]
```

## D — Algorithm steps

Validate quadratic length cap, initialize length1/parent−1, scan endpoints left-to-right and predecessors before each endpoint. Update only for a longer candidate. Track the first longest endpoint. Walk its parents backward, reverse indices and map source values into immutable snapshots. LDS reverses comparison, never negates int values.

## E — Executable Java

[DpSequences.java](../examples/DpSequences.java), [DpSequenceChecks.java](../tests/DpSequenceChecks.java). Source arrays remain unchanged; returned index/value lists are immutable. Quadratic/count routines explicitly cap n at5000; tails methods are subject to ordinary time/memory limits rather than that cap.

## F — Normal and boundary dry runs

LIS normal displayed input returns length4/[2,5,7,101]. At index5 value7, best predecessor5 or3 has length2, making length3;101 extends it to4. Boundary[2,2,2] returns one element, empty returns0/[]; a chain[MIN,MAX] has length2 without a finite sentinel.

LDS normal returns10,9,5,3 length4. Boundary increasing[1,2,3] has decreasing length1, not3; MIN negation is never used, avoiding the int overflow trap. More than5000 items throws for these quadratic methods before allocation/work.

## G — Approaches

All2^n index masks provide a tiny independent oracle. Quadratic DP is simple to prove and reconstruct but scales poorly. Tails/binary search improves ordinary strict LIS/LDS length and witnesses to n log n; it changes the state representation, not the objective. Sorting the source would destroy the original order constraint.

## H — Complexity

O(n²) comparisons/time, O(n) length/parent arrays plus O(n) witness. Values and lengths fit int; comparisons use< or> without subtraction/negation. No recursive frames. The cap is a teaching resource contract, not a claim that every platform can handle all permitted inputs equally quickly.

## I — Recognition

“Keep original order, choose a monotone subset” suggests LIS/LDS. “Contiguous” instead suggests a run/window. An ending-at-i state often permits a DAG recurrence over earlier compatible endpoints.

## J — Mistakes and failures

Do not sort input and call it a subsequence result, allow equal values under strict semantics, return only the final L[n−1], reverse index order incorrectly, or reconstruct from lengths without storing/rederiving valid predecessor relations.

## K — Practice

LC300 Longest Increasing Subsequence, reported Medium,45 minutes; compare this baseline with the next lesson's canonical adapter. Local LDS tasks use the same engine with reversed comparison. Not Started, metadata/access unverified.

## L — Worked reasoning

For[3,1,2], ending lengths1,1,2 give witness1,2. For[2,3,1], lengths1,2,1 show why the answer is max2 rather than final1. Both arrays expose the ending-state meaning independently of table syntax.

## M — Exercises

19. Fill both ending tables, validate every witness index/value and explain duplicate/extreme cases. [Answers](../SOLUTIONS.md#19-monotone-subsequences).

## N — Interview checks

Why parents cannot cycle? They always decrease indices. Does maximum length imply a unique witness? No. Why no int negation for LDS?−MIN overflows.

## O — Revision and references

Original Java17/proofs and independent mask/action-tree oracles. Pinned CP LIS was retrieved/read on2026-12-10; [receipts](../../research/source-checks.json) and [reference notes](../../REFERENCES.md). Stock state derivations are original and use the already retrieved DP framework. Official practice metadata/access remains unverified; no online acceptance claimed.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [121. Best Time to Buy and Sell Stock](https://leetcode.com/problems/best-time-to-buy-and-sell-stock/) | Easy | Array, Dynamic Programming | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#121) | Not Started |
| [70. Climbing Stairs](https://leetcode.com/problems/climbing-stairs/) | Easy | Memoization, Math, Dynamic Programming | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#70) | Not Started |
| [53. Maximum Subarray](https://leetcode.com/problems/maximum-subarray/) | Medium | Array, Divide and Conquer, Dynamic Programming | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#53) | Not Started |

[Previous lesson](../18-palindrome-dp/README.md) · [Next lesson](../20-patience-tails/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
