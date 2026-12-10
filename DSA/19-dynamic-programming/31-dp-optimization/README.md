# DP optimization by live frontiers, dominance and transition windows

## A — Purpose and contract

An optimization must preserve a proved state meaning. This lesson combines implemented rolling dependencies, exact loop-direction rules, binary grouping, tail dominance and sliding-sum transitions. It does not claim that arbitrary recurrences admit divide-and-conquer/Knuth optimization without their structural hypotheses.

## B — State and correctness

Rolling removes states only after their last use. Descending0/1 updates preserve a prior-item predecessor; ascending unbounded updates intentionally reuse the current item. Binary bundles preserve every allowed multiplicity. LIS tails retain a boundary dominating all other endpoints for the same length.

For dice, the previous-row sum for total t is prev[t−1]+...+prev[t−sides]. Advancing t adds prev[t−1] and removes prev[t−sides−1], so one exact rolling sum replaces a face loop without changing the transition value. Out-of-range terms are0.

## C — State diagram

```text
dice previous row [1,0,0,...], sides6
window at t1 includes prev0; t7 removes prev0
each new total adds one term/removes one, instead of rescanning6
```

## D — Algorithm steps

Write the unoptimized recurrence first, identify the full dependency set, derive a domination/algebra invariant, preserve base/boundary semantics and report the new resource domain. fairDice and fairDiceWindow share event meaning but different transition work caps.

## E — Executable Java

[DpAdvanced.java](../examples/DpAdvanced.java) contains complete standalone Java17 methods/mains, generated without execution testing as requested. plus [knapsack variants](../12-unbounded-bounded/README.md), [tails](../20-patience-tails/README.md) and [rolling stairs](../05-rolling-stairs/README.md). No new execution is claimed.

## F — Normal and boundary dry runs

Normal2d6,sum7: direct face sum at second-die total7 is six1s, window sum also6, probability1/6. Boundary one-sided dice makes a width1 window: each total removes the immediately obsolete predecessor. At dice0 no transition runs. A50dice/100sides/total500 work estimate exceeds the direct2million cap but fits the window-domain cap; this is a resource-policy distinction, not a different probability.

## G — Approaches

Keep a clear baseline for mathematical comparison. Prefix sums can also answer each dice-range sum in constant work but store a prefix row; a rolling window uses two boundary adjustments. FFT, Monge optimizations and convex-hull methods require additional assumptions and are separate advanced topics.

## H — Complexity

Window dice O(DT) BigInteger work versus O(DT·min(sides,T)); both O(T) live states. Rolling reduces storage, not necessarily transition count. Binary grouping reduces multiplicity dependence to logarithmic bundles. Dominance changes the represented state frontier. Arithmetic bit costs remain after asymptotic operation savings.

## I — Recognition

Look for repeated sums over sliding ranges, bounded dependency lifetimes, interchangeable dominated states or repeated identical bounded items. Name which redundancy is removed; “optimize DP” alone is not an algorithm.

## J — Mistakes and failures

Do not overwrite still-live values, subtract a term outside the old window, apply a floating shortcut to exact counts, invoke monotonic-optimum theorems without proving them, or confuse a faster algorithm with an actually executed benchmark under this waiver.

## K — Practice

Local exercise: derive a window row by hand and compare with direct sums; revisit LIS/knapsack state proofs. All learner items Not Started. Newly generated code is intentionally unexecuted.

## L — Worked reasoning

For current total t, the legal predecessor interval is[t−sides,t−1]. At t+1 it becomes[t+1−sides,t]. Their overlap cancels, leaving add prev[t], remove prev[t−sides]. The implementation expresses the same identity while stepping into each t.

## M — Exercises

31. Prove each optimization’s invariant and identify whether time, space or both change. [Answers](../SOLUTIONS.md#31-optimization).

## N — Interview checks

Does O(1) transition work imply constant bit cost? No, exact counts grow. Are all optimizations compatible with witness reconstruction? Not automatically; retain/rederive parents as needed.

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

[Previous lesson](../30-game-dp/README.md) · [Next lesson](../32-tree-dag-reroot/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
