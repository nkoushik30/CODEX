# Rod cutting as mandatory exact-fill unbounded DP

## A — Purpose and contract

price[i] is the signed long revenue for a piece of length i+1; cut a rod of supported length L into these lengths and sell every unit. rodRevenue returns exact maximum revenue or absence. Unlike at-most knapsack, discarding the rod is not allowed when L>0. L0 has revenue0 even with no prices; no prices and positive L has no solution. Inputs unchanged.

## B — State and correctness

R[0]=0; every positive-length sale ends with some piece p≤L whose preceding length L−p is reachable. R[L]=max(R[L−p]+price[p−1]) over legal pieces. Null marks unreachable states because negative revenues are valid answers. Positive piece lengths make dependencies acyclic and permit unlimited reuse; removing the last piece establishes optimal substructure.

## C — State diagram

```text
prices[2,5,7,8], length4
R0=0,R1=2,R2=5,R3=7,R4=10
best4 = piece2+piece2:5+5
single piece4 gives8
```

## D — Algorithm steps

Validate length/cap, allocate null exact states and seed0. Scan total lengths ascending; for each supported piece length, skip null predecessor and maximize the exact candidate. Return Optional.ofNullable at L. Do not initialize all states0: that would permit throwing away unsold length and suppress negative optima.

## E — Executable Java

[DpSubsetCoins.java](../examples/DpSubsetCoins.java), [DpSubsetChecks.java](../tests/DpSubsetChecks.java). All numeric tables explicitly cap target/capacity at1,000,000; larger needed tables throw instead of claiming infeasibility. This cap bounds one dimension, not total work or JVM safety. Inputs unchanged. Independent tests enumerate every ordered cut sequence for small rods and compare signed revenues; permutation duplication does not affect a maximum, though it would affect counting.

## F — Normal and boundary dry runs

Normal displayed prices produce revenue10 from2+2, versus8 without cuts. Boundary price[−3],length2 requires two1-length pieces and returns−6, whereas optional at-most knapsack could choose nothing and return0. Empty prices/length3 returns absence; empty prices/length0 returns0.

## G — Approaches

Brute cut enumeration is exponential and validates tiny cases. Full unbounded knapsack at-most capacity has similar transitions but different initialization/output meaning. A variant with cut fees or missing piece lengths must modify the recurrence and keep reachability separate from numeric value.

## H — Complexity

O(L·min(priceCount,L)) BigInteger comparisons/additions and O(L) retained values. Every legal sale uses≤L pieces, so signed magnitude requires O(64+log(L+1)) bits. No recursive core frames; the exhaustive oracle recurses only on small L. Numeric table cap does not guarantee a bounded total transition count for huge price arrays.

## I — Recognition

Exact fill is signaled by “use the whole length/budget” rather than “at most.” If no solution is possible, distinguish absence from zero/negative revenue. Shared transition shape does not justify shared base initialization.

## J — Mistakes and failures

Do not treat−1 as a missing price because all signed prices are valid here, allow piece0, skip negative candidates as if sales were optional, or conflate impossible length with revenue0. A piece index i denotes length i+1, not i.

## K — Practice

Local rod task: compare positive and negative prices under exact-fill versus at-most contracts. All learner statuses Not Started. No fabricated LeetCode ID; practice related unbounded/coin recurrences after explaining their semantic differences.

## L — Worked reasoning

For length4, last piece1 givesR3+2=9;piece2 givesR2+5=10;piece3 givesR1+7=9;piece4 givesR0+8=8. Taking the maximum yields10. For negative prices, null reachability ensures a real−6 optimum is not incorrectly beaten by a nonexistent zero sale.

## M — Exercises

14. Fill the displayed table, derive−6 and design a per-cut-fee recurrence. [Answers](../SOLUTIONS.md#14-rod-cutting).

## N — Interview checks

Why null instead of−1?−1 can be a valid revenue. Does ascending length imply reusing a piece? Yes, earlier smaller lengths may already contain that length type. Is unused rod allowed? No.

## O — Revision and references

Original Java/proofs and independent mask/route/count-vector tests. Pinned CP-Algorithms knapsack was retrieved/read on2026-12-10; [receipts](../../research/source-checks.json) and [notes](../../REFERENCES.md). Official practice metadata/access remains unverified; learner items Not Started.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [121. Best Time to Buy and Sell Stock](https://leetcode.com/problems/best-time-to-buy-and-sell-stock/) | Easy | Array, Dynamic Programming | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#121) | Not Started |
| [70. Climbing Stairs](https://leetcode.com/problems/climbing-stairs/) | Easy | Memoization, Math, Dynamic Programming | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#70) | Not Started |
| [53. Maximum Subarray](https://leetcode.com/problems/maximum-subarray/) | Medium | Array, Divide and Conquer, Dynamic Programming | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#53) | Not Started |

[Previous lesson](../13-coin-variants/README.md) · [Next lesson](../15-lcs-substring/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
