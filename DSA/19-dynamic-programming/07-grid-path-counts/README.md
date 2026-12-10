# Two-dimensional grid states and obstacle path counts

## A — Purpose and contract

uniquePaths(rows,cols) counts top-left→bottom-right routes using only right/down moves, with exact BigInteger output and nonnegative dimensions. A zero dimension means no source/goal and count0. obstaclePaths takes a rectangular boolean grid, true blocked, and counts the same routes without mutation. A blocked start/goal has0 routes; open1×1 has one empty-move route.

## B — State and correctness

P(r,c) equals counts from above plus left because every nonstart route has exactly one of those last moves. These classes are disjoint, so addition does not double count. Open start has1; blocked cells have0; outside cells contribute0. Row order is topological. In a rolling row before updating c, ways[c] is above and ways[c−1] is the already-updated left count.

## C — State diagram

```text
3×3 with center blocked
counts 1 1 1
       1 0 1
       1 1 2
```
This is a2D conceptual state even though storage uses one row.

## D — Algorithm steps

Validate shape/dimensions. For unobstructed positive dimensions seed a row of1s, then add left values in later rows. With obstacles seed ways[0]=1 and other0, scan each cell: blocked resets ways[c]=0, otherwise c>0 adds left. Reset before addition so a blocked cell never leaks an old above count.

## E — Executable Java

[DpGrids.java](../examples/DpGrids.java), [DpGridChecks.java](../tests/DpGridChecks.java).

## F — Normal and boundary dry runs

Unique normal3×7 hasC(8,2)=28 routes; first row all1, second accumulates1..7, third1,3,6,10,15,21,28. Boundary1×1 returns1;0×7 returns0.

Obstacle normal displayed3×3 returns2 (all way around either side). Boundary blocked1×1 returns0; open1×1 returns1. If a whole intermediate row is blocked, its rolling counts all reset0 and no later route can revive without a source.

## G — Approaches

Literal path enumeration explores every route and is an independent small oracle. Without obstacles, binomial coefficients count interleavings directly. DP handles arbitrary obstacle patterns where the closed form no longer applies. A full2D table is easiest to inspect; one row keeps exactly the live dependency frontier.

## H — Complexity

O(rows·cols) additions and O(cols) retained BigInteger values. Counts can need Θ(rows+cols) bits, so a safe bit-work bound is O(rows·cols·(rows+cols)); payload O(cols·(rows+cols)) bits. Obstacle validation also scans input. Input/output count objects and row references should not be confused with a constant-byte claim. No recursion.

## I — Recognition

Count routes in an acyclic grid with monotone movement. If up/left movement is permitted with revisits, cycles invalidate this recurrence; decide whether the task is shortest paths, simple path enumeration or unrestricted walk counting instead.

## J — Mistakes and failures

Do not seed every obstacle row with1, overwrite above before using it, conflate0 routes with one empty-move route, assume int counts fit, or use Manhattan distance as a count. true means blocked here, unlike some graph examples whose1 means walkable.

## K — Practice

LC62 Unique Paths and63 Unique Paths II, reported Medium;30/35 minutes, Not Started.63 wrapper validates int0/1 and converts1 to blocked; both check exact count→int judge boundaries. Official metadata/access unknown.

## L — Worked reasoning

Every route on3×7 contains2 down and6 right moves. Choosing which2 of8 positions are down gives28, independently confirming DP. Obstacles remove some sequences based on intermediate positions, not merely final move counts.

## M — Exercises

7. Trace the center-blocked table and a blocked start. Explain conceptual2D state versus physical one-row storage. [Answers](../SOLUTIONS.md#7-grid-counts).

## N — Interview checks

Why add rather than min? The objective is number of disjoint route classes. Why left-to-right? Left must mean current row, above previous row. Does obstacle-free1×1 need a move? No, it still has one valid route.

## O — Revision and references

Original proofs, examples and Java17. Pinned CP-Algorithms introduction to DP and knapsack were retrieved/read on2026-12-10; [receipts](../../research/source-checks.json) and [notes](../../REFERENCES.md) distinguish actual retrieval from unavailable official metadata. No online submission claimed.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [62. Unique Paths](https://leetcode.com/problems/unique-paths/) | Medium | Math, Dynamic Programming, Combinatorics | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#62) | Not Started |
| [63. Unique Paths II](https://leetcode.com/problems/unique-paths-ii/) | Medium | Array, Dynamic Programming, Matrix | Recommended | 40 min | [Three prompts](../../PRACTICE_HINTS.md#63) | Not Started |
| [121. Best Time to Buy and Sell Stock](https://leetcode.com/problems/best-time-to-buy-and-sell-stock/) | Easy | Array, Dynamic Programming | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#121) | Not Started |

[Previous lesson](../06-frog-states/README.md) · [Next lesson](../08-grid-minimum-cost/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
