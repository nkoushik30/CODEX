# Signed grid minimum path sums with exact arithmetic

## A — Purpose and contract

minimumGrid takes a rectangular long grid, right/down moves, including both endpoint values. It returns Optional<BigInteger>, empty if there is no cell, otherwise an exact minimum cost. Negative values are allowed because movement is acyclic. Source arrays remain unchanged. There are no blocked cells in this API.

## B — State and correctness

For each nonstart cell every route arrives from above or left; minimum prefix cost plus this cell value gives the minimum over those legal alternatives. Row-major order finalizes both dependencies. Negative costs cause no cycles because r+c strictly increases. First row/column have only one predecessor, and the source cost is its own value, not0.

## C — State diagram

```text
values 1 3 1      best 1 4 5
       1 5 1           2 7 6
       4 2 1           6 8 7
minimum7 along top row then right column
```

## D — Algorithm steps

Validate rectangle, return absence for empty/zero-column. Maintain a BigInteger row. Source initializes its value; first row uses left, first column uses above, interiors use min(above,left)+value. No sentinel stands for unreachable because every nonempty right/down grid cell is reachable; optionality handles the empty-grid case.

## E — Executable Java

[DpGrids.java](../examples/DpGrids.java), [DpGridChecks.java](../tests/DpGridChecks.java).

## F — Normal and boundary dry runs

Normal displayed grid returns7 with the shown table. Boundary one cell−5 returns−5, not0 (empty path selection is not allowed here). A2×2 allMAX grid has exactly3 visited values, exact3·MAX=27670116110564327421. Empty grid returns absence, which differs from a valid zero-cost route.

## G — Approaches

Brute recursive path enumeration verifies small costs independently. Full tables aid tracing/reconstruction; one row computes value only. Dijkstra is unnecessary and invalid with general negatives, while DAG/topological relaxation is the graph interpretation of this same recurrence.

## H — Complexity

O(rows·cols) BigInteger comparisons/additions, O(cols) values. A path has rows+cols−1 long entries, so exact magnitude needs O(64+log(rows+cols+1)) bits; arithmetic costs follow that width. No recursive frames in the core. It returns a value only; a witness would need parent choices or recomputation.

## I — Recognition

Minimum cost on a right/down grid suggests2D DP. Sign alone does not forbid shortest-path DP; topology matters. Every nonempty input requires a full source→goal path, so returning0 for all-negative/empty-selection convenience would change the task.

## J — Mistakes and failures

Do not initialize every cell0 before a min, sum in long, use MAX as a valid-cost/unreachable collision, omit source value, or update current/previous row dependencies in the wrong order. Empty Optional is not a numeric infinity.

## K — Practice

LC64 Minimum Path Sum, reported Medium,35 minutes; Not Started, official metadata unverified. The judge wrapper converts int rows to long, preserves input, and checks exact int output. The core supports a wider signed domain than that practice problem.

## L — Worked reasoning

At bottom-right, min(above6,left8)+1=7. A locally small next cell is not automatically globally optimal; the DP compares complete optimal prefixes to each state, so every possible arrival route is represented.

## M — Exercises

8. Fill the table, explain−5 singleton behavior, and compare exact3MAX with fixed-width overflow. [Answers](../SOLUTIONS.md#8-grid-costs).

## N — Interview checks

Why allow negatives safely? No transition can return to a previous diagonal. Is value-only one-row DP enough to print a route? Not by itself. Why BigInteger if input entries fit long? Their sums may not.

## O — Revision and references

Original proofs, examples and Java17. Pinned CP-Algorithms introduction to DP and knapsack were retrieved/read on2026-12-10; [receipts](../../research/source-checks.json) and [notes](../../REFERENCES.md) distinguish actual retrieval from unavailable official metadata. No online submission claimed.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [64. Minimum Path Sum](https://leetcode.com/problems/minimum-path-sum/) | Medium | Array, Dynamic Programming, Matrix | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#64) | Not Started |
| [121. Best Time to Buy and Sell Stock](https://leetcode.com/problems/best-time-to-buy-and-sell-stock/) | Easy | Array, Dynamic Programming | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#121) | Not Started |
| [70. Climbing Stairs](https://leetcode.com/problems/climbing-stairs/) | Easy | Memoization, Math, Dynamic Programming | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#70) | Not Started |

[Previous lesson](../07-grid-path-counts/README.md) · [Next lesson](../09-triangle-falling/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
