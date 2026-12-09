# Dynamic programming exercise solutions

The base recurrences and four approaches are in [DpPatterns.java](examples/DpPatterns.java). The four extensions below are implemented separately in [DpExercises.java](examples/DpExercises.java), with [generated tests](tests/DpExercisesChecks.java).

## House Robber 1 — Reconstruct selected indices

Retain the full suffix table rather than compressing it. At i, compare skip `dp[i+1]` with take `values[i]+dp[i+2]`. Choose skip on a tie for deterministic behavior. If take is strictly better, append i and advance by two; otherwise advance by one. The recurrence guarantees that each selected branch preserves the optimum for the remaining suffix. The returned list is increasing and has no adjacent indices. `[2,7,9,3,1]` returns `[0,2,4]`; empty/all-negative inputs return `[]`. Time O(n), table O(n), returned indices O(n). Value-only constant-space DP cannot directly reconstruct without recovering or recomputing states.

## House Robber 2 — Circular boundary

For n≥2, a valid selection cannot contain both endpoints. Every solution lies within either indices `[0,n−1)` (last excluded) or `[1,n)` (first excluded). Solve the two linear ranges and take maximum. Overlap is harmless because we optimize a value, not count solutions. Special-case n=0→0 and n=1→max(0,value); otherwise excluding both endpoints accidentally discards the sole item. `[2,3,2]` returns3; `[1]` returns1. Time O(n), O(1) auxiliary space. The generated oracle enumerates circularly valid masks independently.

## Knapsack 1 — Chosen item indices

Build the suffix table `dp[i][c]`, then walk i from zero with remaining capacity. If taking fits and `dp[i][remaining] > dp[i+1][remaining]`, the chosen optimum needs the item: append i and reduce remaining by its weight. On ties, skip. The table's max recurrence ensures the remaining optimum matches the transition selected. Example weights `[2,3,4]`, profits `[4,5,7]`, C=5 returns `[0,1]`. Negative-profit items are skipped; duplicate weights/profits are still different item indices. Time/table O(n(C+1)); reconstruction O(n); result O(n). The tests independently verify index uniqueness, feasible weight and equality with the value-only optimum.

## Knapsack 2 — Boolean subset sum

For nonnegative integer weights and target≥0, initialize `reachable[0]=true`. For each weight w, descend sum from target to w, updating `reachable[sum] |= reachable[sum−w]`. Descending sum ensures a positive-weight item is used at most once. When w=0, each state ORs itself, which is correct for feasibility; counting subsets would require separate zero handling and counts rather than booleans. `[2,3,4]` reaches5 but not1; target0 is always feasible via empty selection. Negative weights/target are rejected because they invalidate this array-index state model. Time O(n(target+1)), O(target+1) memory. The generated oracle enumerates every subset on small inputs.

## Validation evidence

Executed the Java 17 source/target compiler fallback against `DpPatterns`, `DpExercises` and `DpExercisesChecks`, then ran the checks: **4,667 assertions passed across 500 generated extension cases**. This is local validation, not online judge acceptance. Supported table sizes remain bounded by Java allocation and numeric limits.
