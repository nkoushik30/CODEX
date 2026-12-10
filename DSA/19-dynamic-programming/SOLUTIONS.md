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

## 3. State models

F(n) returns one mathematical sequence value. Stairs S(n) counts ordered1/2-step sequences, so S0=1 while F0=0. Energy E(i) is minimum cost to i; crossing needs(index,lastJump). Knapsack F(i,c) needs suffix and capacity: one weight3/profit5 item returns0 at capacity2 but5 at3, disproving index-only caching. Pick/not-pick alternatives are complete because every subset either includes the item or excludes it.

## 4. Fibonacci methods

F6=8. Memo stores F0=0,F1=1,F2=1,F3=2,F4=3,F5=5,F6=8 and reuses repeated dependencies; a literal call tree repeats F4/F3/F2. Table visits seven states once. Null distinguishes uncomputed from valid cached0. F100=354224848179261915075 requires more than long. Literal35/memo512 are educational caps; exact arithmetic does not remove stack/runtime/memory constraints.

## 5. Rolling stairs

Before i, Fibonacci pair(a,b)=(F(i),F(i+1)); compute next before replacing a or the recurrence reads the wrong pair. Ordered climbs with d double steps and n−2d single steps have n−d total pieces, withC(n−d,d) double-step positions. Summing d gives n5:1+4+3=8. Rolling keeps the value frontier, not a full parent history, so it cannot directly emit one route without extra information/recomputation. Constant BigInteger references still contain growing bit payload.

## 6. Frog variants

Energy costs[0,20,30,30]: index3 chooses predecessor1 because20+|20−30|=30 versus30+|20−40|=50. Witness[0,1,3] is valid. MIN→MAX costs4294967295 after widening. Crossing witness indices[0,1,2,3,5,6,7] means coordinates0,1,3,5,8,12,17 and jumps1,2,2,3,4,5. Last-jump state controls next legal lengths, so reaching the same stone via another jump is not equivalent. Witness tie order is unspecified; validate legality rather than requiring one arbitrary path.

## 7. Grid counts

Open-center-blocked3×3 rows are[1,1,1],[1,0,1],[1,1,2]. Blocked cells reset prior-row values to0 before any left addition. Blocked start yields all0; open1×1 has one empty-move route; a zero dimension has no cells/source/goal and count0. Conceptual state still has two coordinates even when the live frontier is a one-dimensional array. Open3×7 chooses2 down positions among8 moves,28 routes.

## 8. Grid costs

Rows of prefix costs are[1,4,5],[2,7,6],[6,8,7]. Endpoint cost1 adds to min6/8, giving7. Singleton−5 is a required path of cost−5, not an optional empty selection0. AllMAX2×2 paths contain three cells, exact27670116110564327421. Empty Optional means no cells/path, while Optional0 could be a valid signed zero-sum path. Right/down topology prevents negative cycles.

## 9. Triangle and falling

Triangle bottom[4,1,8,3] becomes[7,6,10], then[9,10], then11. Left-to-right keeps lower-row indices c/c+1 untouched until used. Falling top[2,1,3] becomes[7,6,5], then[13,13,14], minimum13. Updating that row in place would overwrite a prior-row left neighbor needed by the next cell; use a new row. One-column twoMIN values sum exactly−18446744073709551616. Both require full paths despite negative values.
