# Transaction fees and one-day cooldown as different state machines

## A — Purpose and contract

withFee charges a nonnegative fee on each sale and has no cooldown. withCooldown has exactly one full rest day after every sale and no fee. Both permit unlimited transaction count otherwise and return realized long profit. Generic plan handles combined fee/arbitrary cooldown/sell-budget constraints and reconstruction; these optimized routines intentionally have narrower contracts.

## B — State and correctness

Fee states cash/holding use only previous-day values: newHolding=max(oldHolding,oldCash−price), newCash=max(oldCash,oldHolding+price−fee) if holding is reachable. These are complete legal skip/buy/sell alternatives; fee belongs to the sale once.

Cooldown states are free(not holding and eligible for a buy next day), sold(just sold today, so cannot buy tomorrow) and holding. newHolding=max(oldHolding,oldFree−price); newSold=oldHolding+price; newFree=max(oldFree,oldSold). An oldSold migrates through a full rest day into free, while it cannot directly fund today's buy. Final answer=max(free,sold), excluding open holdings.

## C — State diagram

```text
fee[1,3,2,8,4,9], fee2: buy1/sell8→5;buy4/sell9→3;total8
cooldown[1,2,3,0,2]:buy1/sell2→1,rest at3,buy0/sell2→2;total3
```

## D — Algorithm steps

Validate price/fee domain. Snapshot old states before every day's updates. Use MIN only as unreachable holding/sold and guard it before arithmetic. Fee keeps two scalar states; cooldown three. Final realized cash can include a sale on the last day even if its subsequent rest extends beyond the horizon.

## E — Executable Java

[DpStocks.java](../examples/DpStocks.java), [DpStockChecks.java](../tests/DpStockChecks.java). Nonnegative int prices, no shorting, at most one held share and one action per day. Signed long profit avoids int overflow; invalid prices/fees/counts reject. Empty input/optional no trades gives0. Inputs unchanged.

## F — Normal and boundary dry runs

Fee normal[1,3,2,8,4,9],fee2 yields cash0,0,0,5,5,8 and holdings−1,−1,−1,−1,1,1. Boundary a fee exceeding every gain yields0; empty prices returns0; negative fee rejects rather than modeling subsidized rapid trades.

Cooldown normal[1,2,3,0,2] ends at profit3, with free/sold after each day (0,impossible),(0,1),(1,2),(2,−1),(2,3). Boundary[1,2] can sell on the final day for1; empty gives0. Unlimited no-cooldown would return4 on the normal input, proving these models differ.

## G — Approaches

Exhaustive actions with explicit waiting counter are an independent oracle. Generic multidimensional DP supports combined constraints and witnesses. Fee can also be charged at buy with a consistently redefined state, but not at both transitions. A cooldown counter can be represented explicitly or by future-day jumps in the generic solver.

## H — Complexity

Both O(n) time/O(1) scalar state, no recursive frames/witness output. Long arithmetic is justified by the same int-price/trade-count bound; MIN is never treated as a valid realized value. Snapshotting states costs constant work and prevents accidentally allowing forbidden same-day actions.

## I — Recognition

A fee changes edge reward; cooldown changes which transitions are legal across days. They are not interchangeable “penalties.” A state must encode inventory and readiness separately when yesterday's sale restricts today's buy.

## J — Mistakes and failures

Do not buy from oldSold during cooldown, carry only one free-cash scalar without readiness information, charge fee on every day held, omit final sold profits, or conflate a valid negative intermediate holding with unreachable MIN. Only the final realized objective is constrained≥0 by optional no-trade.

## K — Practice

LC714 Best Time to Buy and Sell Stock with Transaction Fee and309 with Cooldown, reported Medium;45/50 minutes, Not Started.714's title/tags were actually read from a pinned secondary header on2026-12-10; official/access/premium remain unknown. Separate adapters preserve the model distinction.

## L — Worked reasoning

For cooldown sample, selling at day2(price3) prevents buying at day3(price0), so its greedy-looking gain2 blocks the later gain2. Selling earlier at day1 gains1, rests day2, then captures2 from day3→4, total3. The state machine compares these histories rather than choosing the largest immediate sale.

## M — Exercises

24. Reproduce both state traces, explain positive holding value after realized gains and contrast combined constraints. [Answers](../SOLUTIONS.md#24-stock-constraints).

## N — Interview checks

Why can holding be positive? Prior realized profit may exceed a new purchase price. Does a final-day sale need room for rest afterward? No future buy is required. Is cooldown one day in both APIs? Only optimized withCooldown; plan accepts arbitrary nonnegative days.

## O — Revision and references

Original Java17/proofs and independent mask/action-tree oracles. Pinned CP LIS was retrieved/read on2026-12-10; [receipts](../../research/source-checks.json) and [reference notes](../../REFERENCES.md). Stock state derivations are original and use the already retrieved DP framework. Official practice metadata/access remains unverified; no online acceptance claimed.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md)
