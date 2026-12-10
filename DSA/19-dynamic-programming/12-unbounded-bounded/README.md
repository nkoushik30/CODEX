# Unbounded and bounded knapsack with exact profits

## A — Purpose and contract

Positive int weights, signed long values and supported nonnegative capacity. Used weight may be≤capacity and empty selection is allowed, so negative/zero-value items can be skipped. unbounded permits unlimited copies; bounded requires nonnegative indexed counts. Both return exact BigInteger maximum profit, not a packed witness. They differ from mandatory exact-fill rod revenue.

## B — State and correctness

Unbounded transition best[c]=max(best[c],best[c−w]+v) uses ascending c so the predecessor may already include this item, allowing another copy. Base all0 means any unused capacity is legal.

For bounded counts q, split into bundles1,2,4,... plus the remaining count. These bundle sizes can express every quantity0..q: each new bundle is at most one plus the total previously representable range. Treat each bundle as one0/1 item with weight q′w and value q′v, scanning c descending so the bundle cannot be reused. A bundle heavier than capacity cannot be part of any feasible pack and is safely skipped.

## C — State diagram

```text
weights[2,3],values[4,5],capacity7
unlimited: 2+2+3 weight7,value13
counts[1,2]: 3+3 weight6,value10
count13 bundles [1,2,4,6] cover quantities0..13
```

## D — Algorithm steps

Validate lengths/weights/counts/capacity before updates. Fill exact profit cells with0. Unbounded: each positive-value type scans capacities upward. Bounded: compute bundle size/product in long, skip overweight bundles, multiply value in BigInteger and scan downward. Large counts do not allocate one object per copy.

## E — Executable Java

[DpSubsetCoins.java](../examples/DpSubsetCoins.java), [DpSubsetChecks.java](../tests/DpSubsetChecks.java). All numeric tables explicitly cap target/capacity at1,000,000; larger needed tables throw instead of claiming infeasibility. This cap bounds one dimension, not total work or JVM safety. Inputs unchanged. Existing [0/1 lesson](../02-zero-one-knapsack/README.md) gives the no-reuse baseline; new tests enumerate feasible count vectors directly.

## F — Normal and boundary dry runs

Unbounded normal displayed instance returns13. Boundary one weight1/valueMAX with capacity4 returns exact4·MAX; negative-only values return0 because selecting nothing is allowed.

Bounded normal counts[1,2] return10, not unlimited13. Boundary count0 contributes nothing; countMAX at weight1/value2,capacity100 returns200 without expanding billions of copies. Capacity0 returns0; negative count or zero weight rejects.

## G — Approaches

A naive bounded recurrence tries every allowed copy count at each state. Binary grouping reduces item multiplicity to O(log(q+1))0/1 bundles. An advanced monotone-queue optimization can improve some bounded cases, but is not claimed implemented here. Fractional greedy is a different feasible set and cannot replace integer knapsack.

## H — Complexity

Unbounded O(nC) exact operations/O(C) values. Bounded O(C·sum log(count_i+1)) operations plus validation/bundle checks, O(C) values. Positive weights bound selected copies by C, so profits need O(64+log(C+1)) bits even with large original counts. This is pseudopolynomial numeric capacity work; cap does not meter wall time. No recursion.

## I — Recognition

Distinguish once, at most q copies, and unlimited copies before choosing update order. Ask whether empty selection/unused capacity is allowed; exact fill changes initialization and negative-value behavior.

## J — Mistakes and failures

Do not use ascending order for0/1 bundles, expand every copy unnecessarily, overflow bundle weight/value products, allow zero weights, or initialize exact-fill states to0. Root item counts remain distinct even if weights/values coincide, but the objective is value rather than number of packs.

## K — Practice

Local tasks compare0/1, bounded and unlimited for the same instance and enumerate all small count vectors. All Not Started. No unrelated LeetCode problem is presented as an exact generic-knapsack adapter.

## L — Worked reasoning

For count13, early bundles1/2/4 represent0..7. Adding6 extends the range to0..13 because shifted6..13 overlaps the old0..7. Repeating a bundle would exceed the intended multiplicity, hence descending0/1 updates are essential.

## M — Exercises

12. Prove bundle coverage, trace the two normal optima and contrast all-negative exact fill. [Answers](../SOLUTIONS.md#12-knapsack-variants).

## N — Interview checks

Why ascending permits reuse? best[c−w] may include the current type. Why skip nonpositive values? Empty/unused capacity is allowed here. Does countMAX force huge memory? No, only logarithmic bundles.

## O — Revision and references

Original Java/proofs and independent mask/route/count-vector tests. Pinned CP-Algorithms knapsack was retrieved/read on2026-12-10; [receipts](../../research/source-checks.json) and [notes](../../REFERENCES.md). Official practice metadata/access remains unverified; learner items Not Started.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [121. Best Time to Buy and Sell Stock](https://leetcode.com/problems/best-time-to-buy-and-sell-stock/) | Easy | Array, Dynamic Programming | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#121) | Not Started |
| [70. Climbing Stairs](https://leetcode.com/problems/climbing-stairs/) | Easy | Memoization, Math, Dynamic Programming | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#70) | Not Started |
| [53. Maximum Subarray](https://leetcode.com/problems/maximum-subarray/) | Medium | Array, Divide and Conquer, Dynamic Programming | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#53) | Not Started |

[Previous lesson](../11-target-sign-counts/README.md) · [Next lesson](../13-coin-variants/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
