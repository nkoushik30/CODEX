# Interval DP and matrix-chain multiplication

## A — Purpose and contract

Given positive long dimensions d, matrix Ai has d[i−1]×d[i]. Choose a full parenthesization preserving matrix order, minimizing scalar multiplications. matrixChain returns exact BigInteger cost and a parenthesization. Zero matrices (dimension list length0/1) have cost0/empty text; one matrix costs0. Teaching cap160 matrices. Inputs unchanged.

## B — State and correctness

M(i,j) is minimum multiplication cost of matrices i..j. A final split k multiplies the optimally formed left and right products, costing d[i]·d[k+1]·d[j+1] plus M(i,k)+M(k+1,j). Every full parenthesization has one final split, and replacing a subproduct by a cheaper parenthesization preserves its resulting dimensions. Therefore taking the minimum over all k is complete and optimal. M(i,i)=0; shorter intervals precede longer ones.

## C — State diagram

```text
40×20,20×30,30×10,10×30
((A1 × (A2 × A3)) × A4)
cost6000+8000+12000=26000
```

## D — Algorithm steps

Validate dimensions/cap, seed singleton0, scan interval length2..n and every split. Store the minimizing split on strict improvement. Reconstruct with an explicit stack of interval/text tasks, so even printing avoids recursive JVM depth.

## E — Executable Java

[DpIntervals.java](../examples/DpIntervals.java) contains the complete Java17 implementations and mains. New material is generated under the testing waiver; traces below are worked derivations, not new execution claims.

## F — Normal and boundary dry runs

Normal d[40,20,30,10,30] yields26000 with the displayed grouping: A2A3 is20×10, A1 times it40×10, then A4. Boundary d[10,20] is one matrix, cost0/textA1; empty dimension list has no matrices. A zero/negative dimension rejects. Three MAX dimensions for two matrices require exactMAX³, exceeding long.

## G — Approaches

Enumerate Catalan-many parenthesizations as a mathematical baseline; memoized intervals share them. Bottom-up intervals have O(n²) states. Greedy smallest immediate product can choose an incompatible global grouping and lacks the final-split proof.

## H — Complexity

O(n³) exact arithmetic operations/O(n²) costs/splits, plus parent text O(n log n) characters for matrix labels. Products of long dimensions need up to189bits before summing; report BigInteger bit cost separately. Explicit output stack O(n), no recursive core frames.

## I — Recognition

Contiguous ordered items whose final combination splits an interval suggest interval DP. Identify the shape of a combined result (here its endpoint dimensions); internal order can be forgotten once its minimum cost is known.

## J — Mistakes and failures

Do not reorder matrices, multiply dimensions in long before widening, charge a cost for one untouched matrix, use an interval before its subintervals, or mistake scalar-operation counts for multiplication of actual matrix entries.

## K — Practice

Local worked task: compare both groupings of10×30,30×5,5×60. No unrelated LeetCode ID is invented. Revisit [0/1 DP states](../02-zero-one-knapsack/README.md) to contrast prefix and interval state meanings.

## L — Worked reasoning

For the three matrices, (A1A2)A3 costs10·30·5+10·5·60=4500; A1(A2A3) costs30·5·60+10·30·60=27000. Same final10×60 matrix shape, different operation cost.

## M — Exercises

25. Derive recurrence/base/order and manually compare the4500/27000 alternatives. [Answers](../SOLUTIONS.md#25-matrix-chain).

## N — Interview checks

Why can a better subproduct replace the old one? Its dimensions and matrix value are unchanged. Why n³? Quadratically many intervals each scan linearly many split points.

## O — Revision and references

Original derivations and manually worked traces. Further execution/testing was explicitly skipped at the user’s request on2026-12-10. Historical checks of reused examples remain historical, not a claim about newly generated code. See [validation policy](../../VALIDATION_REPORT.md), [actual research receipts](../../research/source-checks.json) and [references](../../REFERENCES.md).

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [121. Best Time to Buy and Sell Stock](https://leetcode.com/problems/best-time-to-buy-and-sell-stock/) | Easy | Array, Dynamic Programming | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#121) | Not Started |
| [70. Climbing Stairs](https://leetcode.com/problems/climbing-stairs/) | Easy | Memoization, Math, Dynamic Programming | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#70) | Not Started |
| [53. Maximum Subarray](https://leetcode.com/problems/maximum-subarray/) | Medium | Array, Divide and Conquer, Dynamic Programming | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#53) | Not Started |

[Previous lesson](../23-stock-transaction-limits/README.md) · [Next lesson](../26-burst-balloons/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
