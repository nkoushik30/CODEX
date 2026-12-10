# Partition DP with mandatory blocks and signed values

## A — Purpose and contract

Cover the entire int array by contiguous blocks of lengths1..k. Replace every element in each block by that block’s maximum, maximizing total sum. partitionMaximum returns exact value and immutable half-open ranges. k>0; empty array has0/no blocks. Negative values are allowed; discarding elements is forbidden. Transition-domain cap n·min(k,n)≤2million.

## B — State and correctness

P(end) is the best value covering prefix[0,end). Its final block begins start=end−length, for1≤length≤k. Candidate P(start)+length·max(values[start,end)) covers every legal final block. Optimal prefixes can replace one another without changing that block. P0=0; positive prefixes are initialized unknown, not0, so negative mandatory optima survive.

## C — State diagram

```text
[1,15,7] | [9] | [2,5,10]
45 +9 +30 =84, k3
range output[0,3),[3,4),[4,7)
```

## D — Algorithm steps

Scan prefix end increasing, extend candidate final block backward up to k while maintaining its maximum, compare exact candidates and store the best start. Reconstruct ranges by jumping to prior starts, then reverse them.

## E — Executable Java

[DpIntervals.java](../examples/DpIntervals.java) contains the complete Java17 implementations and mains. New material is generated under the testing waiver; traces below are worked derivations, not new execution claims.

## F — Normal and boundary dry runs

Normal[1,15,7,9,2,5,10],k3 has value84 with the displayed blocks. Boundary[-3,-2,-4],k2 has optimum[-3]|[-2,-4]=−7; initializing all P to0 would wrongly permit skipping. k1 leaves every value unchanged; empty returns0, while k0 rejects.

## G — Approaches

Enumerating all allowed cut sets is an exponential baseline. Prefix DP shares the same already-covered prefix. Minimum palindrome cuts is another partition DP: the block predicate is palindrome and the combine/objective is different.

## H — Complexity

O(n·min(k,n)) BigInteger operations/O(n) values/parents plus O(n) range output. Each block product and total can exceed int; exact arithmetic preserves the signed objective. No recursion. The explicit transition cap is not a claim of tested runtime/memory.

## I — Recognition

“Split into contiguous groups covering all input” suggests prefix partition states. Specify block legality, contribution and whether every item is mandatory before defining the base.

## J — Mistakes and failures

Do not allow gaps/overlap, confuse half-open range endpoints, charge the maximum only once rather than per element, use0 as a feasible empty replacement for a negative nonempty prefix, or scan blocks larger than k.

## K — Practice

Local partition task and [palindrome minimum cuts](../18-palindrome-dp/README.md). A different objective/constraint requires a different recurrence; no invented practice ID is assigned.

## L — Worked reasoning

For the negative example, length2 block[-2,-4] contributes−4 and prefix[-3] contributes−3, total−7. Covering all three with k3 would give−6, but that block is illegal under k2.

## M — Exercises

27. Derive the final-block recurrence, ranges and negative boundary. [Answers](../SOLUTIONS.md#27-partition).

## N — Interview checks

Why parent[start] reconstruction terminates? Every chosen block has positive length, so endpoints strictly decrease. Is zero a safe impossible marker? No, it may be a real optimum.

## O — Revision and references

Original derivations and manually worked traces. Further execution/testing was explicitly skipped at the user’s request on2026-12-10. Historical checks of reused examples remain historical, not a claim about newly generated code. See [validation policy](../../VALIDATION_REPORT.md), [actual research receipts](../../research/source-checks.json) and [references](../../REFERENCES.md).

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [121. Best Time to Buy and Sell Stock](https://leetcode.com/problems/best-time-to-buy-and-sell-stock/) | Easy | Array, Dynamic Programming | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#121) | Not Started |
| [70. Climbing Stairs](https://leetcode.com/problems/climbing-stairs/) | Easy | Memoization, Math, Dynamic Programming | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#70) | Not Started |
| [53. Maximum Subarray](https://leetcode.com/problems/maximum-subarray/) | Medium | Array, Divide and Conquer, Dynamic Programming | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#53) | Not Started |

[Previous lesson](../26-burst-balloons/README.md) · [Next lesson](../28-digit-dp/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
