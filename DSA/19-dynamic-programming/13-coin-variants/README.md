# Minimum coins, unordered combinations and ordered sequences

## A — Purpose and contract

Positive denominations, unlimited use and a supported nonnegative amount. Repeated denomination entries are deduplicated because they name the same coin type. minimumCoins returns minimum count or absence; coinCombinations counts unordered value multisets; orderedCoinWays counts ordered sequences. All counts are exact BigInteger. Amount0 has minimum0 and one empty combination/sequence.

## B — State and correctness

Minimum state M[a]=min(M[a−coin]+1) over fitting denominations, base M0=0; unreachable sentinel amount+1 is strictly greater than any feasible minimum. Positive coins ensure smaller-amount dependencies.

Unordered count state after processing a denomination prefix counts combinations using that prefix. Coin-outer and amount-ascending updates allow another current coin without reordering previous types. Ordered amount-outer updates partition every sequence by its last coin and add all preceding sequence counts, so different orders are intentionally distinct.

## C — State diagram

```text
coins[1,2],amount3
unordered:111,12 →2
ordered:111,12,21 →3
coins[1,2,5],amount5 unordered4:11111,1112,122,5
```

## D — Algorithm steps

Validate amount/positive denominations, clone through distinct sorted stream. Minimum fills sentinel states and scans amounts upward, testing fitting coins. Combination counts seed ways0=1 then iterate coins outside/amounts inside. Ordered counts seed the same base but swap nesting to amounts outside/coins inside. Use exact addition for counts.

## E — Executable Java

[DpSubsetCoins.java](../examples/DpSubsetCoins.java), [DpSubsetChecks.java](../tests/DpSubsetChecks.java). All numeric tables explicitly cap target/capacity at1,000,000; larger needed tables throw instead of claiming infeasibility. This cap bounds one dimension, not total work or JVM safety. Inputs unchanged. Tests enumerate ordered route trees for minimum/ordered counts and independent denomination frequency vectors for unordered combinations.

## F — Normal and boundary dry runs

Minimum normal[1,2,5],11 returns3 (5+5+1). Boundary[2],3 returns absence;[]/0 returns0, and coin0 rejects even for amount0.

Unordered normal[1,2,5],5 returns4 as displayed. Boundary[1,1,2],3 deduplicates to2 combinations, not extra coin identities;[]/0 returns1.

Ordered normal[1,2],3 returns3; count at amounts0..3 is1,1,2,3. Boundary no denominations/positive amount returns0, while amount0 returns1. Duplicate denominations do not multiply sequence choices.

## G — Approaches

Greedy largest-first fails with[1,3,4],amount6:4+1+1 uses3 versus3+3 uses2. Brute route/frequency enumeration validates tiny optima/counts. DP shares amounts; the same-looking addition with different loop nesting answers a different counting question.

## H — Complexity

With m distinct coins and amount A, O(mA) transitions plus dedup/sort preprocessing. Minimum uses O(A) primitive storage. Counting has O(A) BigInteger values; ordered sequences have at most m^A possibilities, giving safe O(A log(m+1)) count bits and O(mA²log(m+1)) bit-work bound. Unordered counts are no greater for positive A. No recursion in core.

## I — Recognition

Ask whether order matters and whether duplicates mean separate identities or repeated denominations. A minimum, feasibility and count can use similar state graphs but require different combine operators/base cases.

## J — Mistakes and failures

Do not allow zero/negative denominations, count coin types twice due duplicate input values, return0 for an impossible minimum, use unordered loop order for permutations, or assume every coin system supports greedy. The output cap here is a numeric table limit, not silent count truncation.

## K — Practice

LC322 Coin Change,518 Coin Change II and377 Combination Sum IV, reported Medium;40/40/45 minutes, Not Started. The wrappers use checked exact→int conversions and keep each counting contract separate. Official metadata/access unverified.

## L — Worked reasoning

At amount3 for ordered[1,2], last1 contributes ways2=2 (11,2), last2 contributes ways1=1, total3. In coin-outer combinations,12 and21 are the same count vector, so only one is counted. The difference is semantic, not an optimization trick.

## M — Exercises

13. Trace all three variants, dedup[1,1,2] and explain the greedy counterexample. [Answers](../SOLUTIONS.md#13-coins).

## N — Interview checks

Why one empty way? It is the identity prefix from which nonempty sequences grow. Why sentinel A+1? Any feasible exact sum with positive coins uses≤A coins. Does dedup preserve indexed subset semantics? No; this coin API has denomination semantics.

## O — Revision and references

Original Java/proofs and independent mask/route/count-vector tests. Pinned CP-Algorithms knapsack was retrieved/read on2026-12-10; [receipts](../../research/source-checks.json) and [notes](../../REFERENCES.md). Official practice metadata/access remains unverified; learner items Not Started.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [322. Coin Change](https://leetcode.com/problems/coin-change/) | Medium | Breadth-First Search, Array, Dynamic Programming, Knapsack, Unbounded Knapsack | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#322) | Not Started |
| [518. Coin Change II](https://leetcode.com/problems/coin-change-ii/) | Medium | Array, Dynamic Programming, Knapsack, Unbounded Knapsack | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#518) | Not Started |
| [377. Combination Sum IV](https://leetcode.com/problems/combination-sum-iv/) | Medium | Array, Dynamic Programming | Recommended | 40 min | [Three prompts](../../PRACTICE_HINTS.md#377) | Not Started |

[Previous lesson](../12-unbounded-bounded/README.md) · [Next lesson](../14-rod-exact-fill/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
