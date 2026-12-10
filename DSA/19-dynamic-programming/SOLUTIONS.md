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

## 10. Subset partition

With one2 and target4, descending sums test4 before2, so only2 becomes reachable and4 stays false. Ascending would incorrectly reuse the same occurrence to reach4. Equal partition has even total S and a subset S/2 iff its complement also sums S/2; all values are included in S, including repeated indices/zeros. Empty groups at S0 are legal. A table-limit exception is an unsupported computation, not mathematical false.

## 11. Target signs

Let minus sum M and total S; plus sum S−M gives target S−2M, so M=(S−target)/2. Range/parity failures have0 assignments. Five1s,target3 choose one negative index,5 ways. Two zeros plus1,target1 have4 assignments because each zero has two independent signs.100 zeros have exact2^100 ways in a single numeric state. Indexed duplicates must not be deduplicated; sparse signed-sum maps are a separate possible representation, not a license to return0 when the dense resource cap fails.

## 12. Knapsack variants

Weights2/3,values4/5,capacity7: unlimited takes2+2+3 for13; with counts1/2, best3+3 has value10, while2+3 yields9. For count13, bundles1/2/4 span0..7; adding6 extends6..13 with overlap, so every0..13 is represented. Descending updates make each bundle0/1. Nonpositive profits may be skipped only because empty selection/unused capacity is allowed; mandatory exact fill can require negative revenue.

## 13. Coins

[1,2,5],amount11 minimum is3 via5+5+1. Unordered amount5 has11111,1112,122,5:4 combinations. Ordered[1,2],amount3 has111,12,21:3 sequences versus2 combinations. Duplicate denomination1 is not a new coin identity. Greedy[1,3,4],amount6 takes4+1+1 but optimum3+3 uses2. Coin-outer ascending amounts counts denomination vectors; amount-outer sums all possible final denominations and therefore sequence orders. Empty amount has one empty construction.

## 14. Rod cutting

Prices2/5/7/8 produceR0=0,R1=2,R2=5,R3=7,R4=max7+2,5+5,2+7,0+8=10. Price−3 for length1 and rod2 requires−6; optional-empty knapsack's0 is invalid here. Null means unreachable because−1/0 are legitimate revenues. A fee f per cut can be modeled by choosing a first piece p and charging f only when a nonempty remainder exists: R(L)=max(price[p−1]+R(L−p)−(L>p?f:0)), with exact reachability/base handling preserved.

## 15. Common text

LCS abcde/ace has matched diagonal increments at a,c,e, producing3/ace; any valid witness must be a subsequence of both. Longest common substring xabcd/yabcz has aligned ending runs a1,b2,c3, then mismatch resets0; retain global bestabc, starts1/1. Empty/disjoint cases yield0. LCS skips mismatched endpoints via max; substring cannot skip within a run. A char-array filled backward preserves chosen raw units without relying on StringBuilder.reverse's surrogate-pair handling. Emoji strings measure two char units here.

## 16. Edit counts

horse→rorse (substituteh→r)→rose (delete the third-positionr)→ros (deletee) uses3 edits. Prefix DP proves no cheaper sequence by comparing all final operations. Empty→abc needs3 insertions. Rabbbit/rabbit chooses two of three indexed b occurrences,C(3,2)=3. Sourcea/targetaa must count0; descending j prevents reusing that one source index, while ascending could falsely produce1. Empty target has one empty selection.100 a choose50 a is an exact binomial count, retained in BigInteger before any judge conversion.

## 17. Patterns

Glob adceb/*a*b uses empty leading star,a,star consumingdce,b. Regex aab/c*a*b uses zero c,two a,one b. Glob star consumes arbitrary units and skips one token for empty; regex star repeats its preceding atom and skips two tokens for empty. Thus glob** matches empty, regex** is malformed. Regex.* matches ab; glob.* requires a literal dot and does not. Emoji/? or emoji/. fails because one token consumes only one raw unit;??/.. succeeds. Dot includes newline under this explicit restricted grammar; backslash is literal, with no escape parsing.

## 18. Palindromes

bbbab outer b pair adds2 to an interior LPS2, giving4; the selected bbbb is not contiguous. At aab, palindromeaa lets prefix2 have0 cuts, then finalb adds1. Internal cuts0=−1 makes a whole-prefix palindrome count−1+1=0; empty input returns0 before exposing that helper base. abc needs2 cuts, abba0. LPS and cuts return values only, not witnesses. Raw-unit emoji has unequal high/low units, so LPS1/cuts1; a code-point formulation would require a different representation and contract.

## 19. Monotone subsequences

LIS lengths for10/9/2/5/3/7/101/18 are1/1/1/2/2/3/4/4, giving first-longest parent witness indices2/3/5/6 (2/5/7/101). LDS yields10/9/5/3. Equal2 values cannot extend a strict chain, so all-equal input has length1. Empty has length0. Parents decrease indices and values satisfy the chosen strict comparison; no MIN negation is needed.

## 20. Tails

Tails evolve10→9→2→[2,5]→[2,3]→[2,3,7]→[2,3,7,101]→[2,3,7,18]. Smaller final value at a fixed length dominates larger tails for future extensions. For[2,3,1], tail summaries[1,3] are out of input order; saved parent of3 still points to original2 and reconstructs[2,3]. Lower-bound first≥ maintains strictness; an upper-bound variant would allow equal-value extension and solve a different problem.

## 21. LIS counts

For1/3/5/4/7, endpoint lengths1/2/3/3/4 and counts1/1/1/1/2 produce two LIS. Strictly longer predecessor replaces old count; equal-length candidate adds disjoint indexed paths. For100 increasing groups each duplicated twice, every optimum chooses one of each pair,2^100 ways. Ordinary tails discards that multiplicity. Core empty0/1 is a defined mathematical optimum;673 wrapper empty0 is explicitly a practice boundary convention.

## 22. Stock states

C(day,left) maximizes future cash change not holding; H(day,left) assumes one share already held. Skip advances1; buy subtracts price and enters next-day H with unchanged remaining sells; sell adds price−fee and jumps cooldown+1 days into C with one fewer sell. C(n)=0,H(n)=impossible ensures no unfinished holding is credited. For1/2/3/0/2 with rest1, planbuy0/sell1,rest2,buy3/sell4 earns1+2=3. Three conceptual axes remain even when holding is stored as two separate2D arrays. Strictly better action beats skip; equal ties skip.

## 23. Stock limits

Single7/1/5/3/6/4 keeps minimum1 and best gain5. Unlimited collects positive adjacent differences4+3=7; maximal rising runs attain that upper bound. For3/2/6/5/0/3, two transactions earn4+3=7, one earns4. Rolling k states descend so buy uses previous-day cash[t−1], and sell uses old holding[t]. Any completed trade needs distinct buy/sell days, so at most floor(n/2) trades are needed; above that the no-fee/no-cooldown unlimited shortcut is exact. Other constraints require their own states.

## 24. Stock constraints

Fee2 on1/3/2/8/4/9 gives cash0/0/0/5/5/8, with profitable trades1→8 and4→9 (5+3). A fee is charged once at sale. Cooldown1 on1/2/3/0/2 gives free/sold pairs(0,impossible),(0,1),(1,2),(2,−1),(2,3), final3. Buying from oldSold would illegally reuse sale proceeds during the required rest day. Positive holding1 near the end represents earlier realized profit minus a new zero-price purchase, not shorting. A final-day sale is valid even if no days remain to rest afterward.

## 25. Matrix chain

For10×30,30×5,5×60: left grouping costs1500+3000=4500; right grouping9000+18000=27000. State(i,j) minimizes final split cost plus optimal subproducts, whose dimensions remain fixed. The40/20/30/10/30 example groupsA2A3 first(6000), thenA1(8000), thenA4(12000), total26000. Singleton cost0; no matrix means empty parenthesization. Exact factors must be widened before multiplication.

## 26. Balloons

Burst original indices1,2,0,3 for3/1/5/8: first3·1·5=15, then3·5·8=120, then1·3·8=24, finally8, total167. The final balloon in an open interval has fixed surviving outside neighbors, making its left/right intervals independent. Emit it after both child orders. A0-score candidate still initializes a legal last index; all-zero inputs need a complete order, not an empty one.

## 27. Partition

Blocks[1,15,7],[9],[2,5,10] produce45+9+30=84. Each chosen final block contributes its maximum times length to an already covered prefix. Negative[-3,-2,-4],k2 has optimum[-3]|[-2,-4]=−7; mandatory coverage forbids replacing a nonempty negative prefix by0. Stored starts strictly decrease the reconstruction endpoint, then reversal yields adjacent half-open ranges.

## 28. Digits

0..20 with sum2 are2,11,20; range10..20 contains11,20. All21 numbers except11 have no equal canonical adjacent digits, so20. Leading padding0 is ignored until started; zero has exactly one all-padding path. A loose prefix can never become tight again. Count[lower,upper]=F(upper)−F(lower−1); helperF(−1)=0 handles lower0 without overflowing an upperMAX+1 expression.

## 29. Probability

2d6sum7 has ordered pairs(1,6),(2,5),(3,4),(4,3),(5,2),(6,1):6/36=1/6. On three positions from1 with two independent left/right steps, LR/RL survive and LL/RR exit, so2/4=1/2. Dropping failed moves from the denominator would compute a different conditional process. Zero choices in a zero-step event yield one empty outcome; probabilities reduce exactly by gcd.

## 30. Games

For1/5/2, either endpoint gives current-player advantage−2 against an optimal opponent; tie-left order0/1/2 yields first3 versus second5. Child advantage must be subtracted because ownership alternates. With removals1/3, winning states0..5 areF/T/F/T/F/T. Pile4 can only move to winning3/1, so loses; pile5 can move1 to losing4. Misère play changes the terminal condition and requires a new recurrence interpretation.

## 31. Optimization

Dice predecessor window at total t is[t−sides,t−1]. Incrementing t shifts it right: add the new upper term/remove the old lower term. Exact BigInteger addition/subtraction preserves the direct face sum. Rolling storage requires all discarded states be dead; binary bundles preserve allowed counts; tails need a domination proof. None of these principles licenses a Monge/Knuth optimization without its conditions.

## 32. Shared graph DP

Root3/children2/4 independent set chooses children6; unit vertex cover chooses root1. Rerooting a3-node path gives root0 sum3, child1 sum3+3−2·2=2, child2 sum2+3−2·1=3. DAG0→1=4,1→2=−2 gives0/4/2. Arbitrary original cycles can be handled by an expanded edge-budget layer only with a precisely bounded-walk recurrence; negative-cycle flags invalidate unqualified finite shortest-walk claims.

## 33. Bitmask TSP

Start(mask001,last0,cost0), add1→(011,1,4), add2→(111,2,7), close2→0cost2 for total9. Mask alone cannot distinguish endpoints with different future/closing edges. Missing2→0 makes this route a Hamiltonian path rather than an accepted tour. Empty/singleton shared API conventions are zero-edge cases; exponential state growth and Java shift width impose separate domain limits.
