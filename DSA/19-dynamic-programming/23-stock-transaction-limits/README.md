# Single, unlimited and k-transaction stock profit

## A — Purpose and contract

single permits at most one buy/sell pair; unlimited permits any number of nonoverlapping pairs with no fee/cooldown; atMost permits≤k. All return realized long profit only, optional no trades gives0. They share the no-short/one-share/one-action-per-day contract. Generic plan in the previous lesson reconstructs constrained witnesses when its table domain fits.

## B — State and correctness

Single scan keeps the least price seen and best sale−minimum, representing every possible earlier buy for each sell.

Unlimited profit equals the sum of positive adjacent differences: any trade's interval sum is≤its positive increments; maximal rising runs attain all positive increments and can be merged across flat boundaries, so the upper bound is achievable.

For atMost, cash[t] is best not-holding profit with≤t completed transactions; holding[t] represents an open t-th transaction after≤t−1 completed. Sell from old holding[t], buy from previous-day cash[t−1]. Descending t preserves that previous-day predecessor. If k≥floor(n/2), every feasible positive-length trade plan already fits, so unlimited is equivalent.

## C — State diagram

```text
prices[7,1,5,3,6,4]
single buy1/sell6 →5
unlimited (5−1)+(6−3)=7
[3,2,6,5,0,3], k2 →(6−2)+(3−0)=7
```

## D — Algorithm steps

Validate prices. Single updates running minimum/best. Unlimited sums positive widened differences. atMost handles k0/short input, takes the proved unlimited shortcut for large k, otherwise keeps cash/holding arrays, iterates t descending and uses the old holding for sale before replacement affects it. Return cash[k], never an unfinished holding value.

## E — Executable Java

[DpStocks.java](../examples/DpStocks.java), [DpStockChecks.java](../tests/DpStockChecks.java). Nonnegative int prices, no shorting, at most one held share and one action per day. Signed long profit avoids int overflow; invalid prices/fees/counts reject. Empty input/optional no trades gives0. Inputs unchanged.

## F — Normal and boundary dry runs

Single normal[7,1,5,3,6,4] best values0,0,4,4,5,5→5. Boundary decreasing[5,4,3] or singleton returns0, because no trade is mandatory.

Unlimited normal same prices returns4+3=7. Boundary constant prices returns0;100k alternating0/MAX produces50000·MAX, intentionally beyond int but within long.

K normal[3,2,6,5,0,3],k2 returns7, while k1 returns4. Boundary k0 returns0; very large k uses the unlimited shortcut without allocating a huge k table. Negative k rejects.

## G — Approaches

Enumerating all trade action trees is an independent baseline. Full day×k×holding tables reconstruct plans; rolling arrays save state for values only. Unlimited greedy is valid only without extra fee/cooldown/transaction constraints. A one-transaction minimum-price proof cannot be applied to an arbitrary k budget.

## H — Complexity

Single/unlimited O(n) time/O(1) extra values. atMost O(nk) time/O(k) state when k<n/2, otherwise O(n)/O(1). No recursion and no witness output in these optimized methods. Long total is necessary even though each price is int; wrapper conversions remain checked. O(k) space does not cap n·k work.

## I — Recognition

Transaction count changes the state from one minimum to rolling per-budget cash/holding frontiers. Check whether k is effectively unlimited before paying a quadratic product. Unused transaction capacity is allowed, so initial cash[t]=0 for all budgets is correct.

## J — Mistakes and failures

Do not use int for total profit, accumulate only the single largest rise for unlimited, take the unlimited shortcut with fee/cooldown unchanged, update t ascending and accidentally mix day states, or sell from a holding value created earlier in the same day under this explicit action model.

## K — Practice

LC121(Easy),122(Medium),123(Hard) and188(Hard), reported secondary difficulty;30/35/50/55 minutes, Not Started.123 calls atMost(k2);188 takes caller k. Official metadata/access unknown; checked int judge interfaces embed the tested core methods.

## L — Worked reasoning

For[3,2,6,5,0,3], first profitable interval2→6 gives4, second0→3 gives3. A budget1 cannot combine both; the best single gain is4. Larger k is not a reason to create impossible same-day trades; the floor(n/2) shortcut is based on legitimate distinct buy/sell days.

## M — Exercises

23. Trace per-budget states and prove unlimited's positive-difference upper bound/attainment. [Answers](../SOLUTIONS.md#23-stock-limits).

## N — Interview checks

Why cash[t−1] on buy? It opens the t-th transaction after earlier completions. Why old holding on sell? Today's new buy is not a legal earlier holding. Can decline-only prices produce negative optimum? No, skip all.

## O — Revision and references

Original Java17/proofs and independent mask/action-tree oracles. Pinned CP LIS was retrieved/read on2026-12-10; [receipts](../../research/source-checks.json) and [reference notes](../../REFERENCES.md). Stock state derivations are original and use the already retrieved DP framework. Official practice metadata/access remains unverified; no online acceptance claimed.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [121. Best Time to Buy and Sell Stock](https://leetcode.com/problems/best-time-to-buy-and-sell-stock/) | Easy | Array, Dynamic Programming | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#121) | Not Started |
| [188. Best Time to Buy and Sell Stock IV](https://leetcode.com/problems/best-time-to-buy-and-sell-stock-iv/) | Hard | Array, Dynamic Programming | Must Do | 65 min | [Three prompts](../../PRACTICE_HINTS.md#188) | Not Started |
| [123. Best Time to Buy and Sell Stock III](https://leetcode.com/problems/best-time-to-buy-and-sell-stock-iii/) | Hard | Array, Dynamic Programming | Advanced | 65 min | [Three prompts](../../PRACTICE_HINTS.md#123) | Not Started |
| [122. Best Time to Buy and Sell Stock II](https://leetcode.com/problems/best-time-to-buy-and-sell-stock-ii/) | Medium | Greedy, Array, Dynamic Programming | Recommended | 40 min | [Three prompts](../../PRACTICE_HINTS.md#122) | Not Started |

[Previous lesson](../22-stock-state-model/README.md) · [Next lesson](../25-matrix-chain/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
