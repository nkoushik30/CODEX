# Three-dimensional stock states and reconstructed trade plans

## A — Purpose and contract

plan(prices,k,fee,cooldownDays) maximizes realized profit with at most k completed sells, fee charged once on each sale and a mandatory number of rest days after selling. One share at most, no shorting, no open holding at the horizon, one action per day. It returns exact long profit and immutable(buyDay,sellDay) pairs. Negative parameters/prices reject. k is capped to floor(n/2) and the generic reconstruction table caps2,000,000 scalar states.

## B — State and correctness

State C(day,left) is best future cash change while not holding; H(day,left) is best future change while already holding, with left sells available. Together(day,left,holdingBoolean) is a three-dimensional conceptual state, stored as two2D arrays. Base C(n,left)=0,H(n,left)=−infinity. For left>0:

`C=max(C(day+1,left), -price+H(day+1,left))`.
`H=max(H(day+1,left), price-fee+C(next,left-1))`, next=min(n,day+cooldown+1).

Legal skip/buy/sell alternatives partition all future action plans. Every dependency is a later day; backward induction proves optimality. Buy does not consume a completed sell, sale does. Impossible holding is guarded before arithmetic, and zero remaining sells cannot leave an open position.

## C — State diagram

```text
(day,left,cash) --buy--> (day+1,left,holding)
(day,left,holding) --sell--> (day+cooldown+1,left-1,cash)
both can skip one day; terminal holding forbidden
```

## D — Algorithm steps

Validate input and table domain before allocation; fill holding impossible, cash0. Scan days backward and remaining sells through the table, using widened cooldown-index arithmetic. Reconstruct forward: choose action only when strictly better than skip; capture buy index, emit sale pair, decrement sells and jump rest days. Equal-value ties skip deterministically.

## E — Executable Java

[DpStocks.java](../examples/DpStocks.java), [DpStockChecks.java](../tests/DpStockChecks.java). Nonnegative int prices, no shorting, at most one held share and one action per day. Signed long profit avoids int overflow; invalid prices/fees/counts reject. Empty input/optional no trades gives0. Inputs unchanged.

## F — Normal and boundary dry runs

Normal[1,2,3,0,2],k5,fee0,cooldown1 caps k2 and returns profit3 with trades(0,1),(3,4): sell1, rest2, buy3. Boundary empty input returns0/[],k0 returns0/[]; singleton cannot complete a trade. A cooldownMAX safely jumps to the horizon after a sale. A reconstruction domain above the cap throws before allocating rather than reporting a suboptimal plan.

## G — Approaches

Exhaustive day-by-day actions are a small independent oracle. The full table supports a concrete witness and arbitrary cooldown length; compressed value methods can be much faster/lighter but do not retain all reconstruction decisions. Memoization would need all three dimensions; day-only or day/holding caching can merge unequal sell budgets.

## H — Complexity

Let K=min(k,n/2). O(nK) transition time/O(nK) long state plus O(K) returned trades; two holding states count toward the explicit2million budget. Scalar state values fit long for nonnegative int prices and a Java int-indexed array: realized profitable trades≤floor(n/2), each gain≤MAX. The impossible MIN sentinel is outside valid values and is never added unchecked. No recursive frames.

## I — Recognition

Future constraints depending on inventory, remaining actions or time since a transition require additional state dimensions. Storing them as separate arrays does not make the mathematical state two-dimensional. State-machine DP is about legal transitions, not merely array syntax.

## J — Mistakes and failures

Do not subtract k on both buy and sell, allow terminal unsold profit, reuse an impossible sentinel in addition, charge fee twice, buy during a rest day, or let day+cooldown overflow int before clamping. A table-domain exception is not evidence of0 optimal profit.

## K — Practice

Local reconstruction task: validate every buy<sell, nonoverlap/rest spacing,≤k trades and exact sum of sale−buy−fee. Practice variants121/122/123/188/309/714 have separate value adapters below. All Not Started, metadata unverified.

## L — Worked reasoning

Why terminal holding is impossible rather than0: choosing a cheap buy on the final day must not be treated as a completed investment with free disappearance of inventory. Why skip on ties? It yields one reproducible optimum without claiming a unique trade plan.

## M — Exercises

22. Derive all three state axes, trace the cooldown witness and prove the table order. [Answers](../SOLUTIONS.md#22-stock-states).

## N — Interview checks

What does left count? Remaining completed sells. Is positive holding-state value impossible? No, it can include already realized cash in forward formulations or future sale value here. Does the core permit shorting? No.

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

[Previous lesson](../20-patience-tails/README.md) · [Next lesson](../23-stock-transaction-limits/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
