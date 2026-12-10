# Triangle and falling-path DP with distinct dependency frontiers

## A — Purpose and contract

triangle requires row r to contain r+1 long values, starts at the top, and moves to same/next column in the next row. falling accepts a rectangular long matrix, starts anywhere in the top row, moves down-left/down/down-right and finishes anywhere in the bottom. Both return exact minimum including visited values, preserve inputs, and return absence for no cells. Signed values are allowed.

## B — State and correctness

Triangle bottom-up T(r,c)=value(r,c)+min(T(r+1,c),T(r+1,c+1)), with bottom row as base. In-place left-to-right is safe: best[c] and best[c+1] still refer to the old lower row when c is processed.

Falling top-down F(r,c)=value(r,c)+min(previous row at c−1,c,c+1 that exist), seeded by every top-row value. A fresh current row is necessary; updating one shared row left-to-right could reuse a current-row neighbor and permit an illegal horizontal dependency. Taking min of all final-row states allows any ending column.

## C — State diagram

```text
triangle: 2 /3 4 /6 5 7 /4 1 8 3 →minimum11
falling:  2 1 3 /6 5 4 /7 8 9 →minimum13
frontier shapes differ: triangle lower c,c+1; falling prior c-1,c,c+1
```

## D — Algorithm steps

Validate every row before computation. Triangle copies the bottom values to BigInteger, shrinks conceptually upward and returns best0. Falling initializes the top row, allocates one new row per step, checks boundary neighbors, replaces previous only after the whole row, then scans final minimum.

## E — Executable Java

[DpGrids.java](../examples/DpGrids.java), [DpGridChecks.java](../tests/DpGridChecks.java). Tests enumerate every legal small route recursively and compare signed costs, using different traversal direction for triangle than the core.

## F — Normal and boundary dry runs

Triangle normal bottom[4,1,8,3]→row2[7,6,10]→row1[9,10]→top11. Boundary single[−2] returns−2; malformed second row length1 rejects before work. Empty triangle absent.

Falling normal top[2,1,3]→row1[7,6,5]→row2[13,13,14], minimum13. Boundary one column[MIN]/[MIN] returns exact2·MIN=−18446744073709551616; one row returns its minimum. Zero-column matrix has no path and returns absence.

## G — Approaches

Exhaustive route trees are exponential in rows but useful for tiny validation. Dense tables use O(total cells) values; correct frontier compression keeps O(width). Triangle and falling are both layered DAGs but require different boundaries, start sets, transition sets and safe update orders.

## H — Complexity

Triangle O(total triangle cells) BigInteger operations/O(number rows) values. Falling O(rows·cols) operations/O(cols) values, with transient previous+current rows. Path costs need O(64+log(rows+1)) bits. No recursive core frames; the test-only route oracle uses recursion on small cases.

## I — Recognition

Layered choices with only next/previous-row dependence suggest DP. Identify whether start/end positions are fixed or any column. A triangle is not a ragged rectangle accidentally tolerated; its varying row lengths are the required shape.

## J — Mistakes and failures

Do not use zero for missing negative-cost neighbors, allow wraparound column indices, carry a stale old row minimum, initialize only one top cell for falling, or use triangle's in-place direction for a recurrence requiring both prior-row neighbors.

## K — Practice

LC120 Triangle and931 Minimum Falling Path Sum, reported Medium;35/40 minutes. Not Started, official metadata/access unverified.931 metadata was read from a pinned secondary header on2026-12-10, not verified officially. Both adapters use checked exact→int results.

## L — Worked reasoning

Triangle at row1,c0 compares lower7/6, chooses6 and adds3=9, then top2+min9/10=11. Falling at row2,c0 compares prior7/6, chooses6 and adds7=13. These examples make the different neighbor sets visible.

## M — Exercises

9. Reproduce both frontiers and explain safe versus unsafe in-place updates. [Answers](../SOLUTIONS.md#9-triangle-and-falling).

## N — Interview checks

Why fresh falling rows? Both left and right prior-row values must stay intact. Why triangle left-to-right? The only larger-index dependency has not been overwritten. Are negative values a reason to skip cells? No, a legal full path is required.

## O — Revision and references

Original proofs, examples and Java17. Pinned CP-Algorithms introduction to DP and knapsack were retrieved/read on2026-12-10; [receipts](../../research/source-checks.json) and [notes](../../REFERENCES.md) distinguish actual retrieval from unavailable official metadata. No online submission claimed.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [120. Triangle](https://leetcode.com/problems/triangle/) | Medium | Array, Dynamic Programming | Recommended | 40 min | [Three prompts](../../PRACTICE_HINTS.md#120) | Not Started |
| [931. Minimum Falling Path Sum](https://leetcode.com/problems/minimum-falling-path-sum/) | Medium | Array, Dynamic Programming, Matrix | Recommended | 40 min | [Three prompts](../../PRACTICE_HINTS.md#931) | Not Started |
| [121. Best Time to Buy and Sell Stock](https://leetcode.com/problems/best-time-to-buy-and-sell-stock/) | Easy | Array, Dynamic Programming | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#121) | Not Started |

[Previous lesson](../08-grid-minimum-cost/README.md) · [Next lesson](../10-subset-partition/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
