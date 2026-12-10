# Divisible knapsack with exact density comparisons

## A — Purpose and contract

Each item has positive long weight and nonnegative long value; capacity is nonnegative long. Items are divisible. `maximize` returns consumed weight for each chosen input occurrence and an exact reduced rational total. Original item order is unchanged. IDs are labels; input indices distinguish duplicate IDs. Zero-value items are omitted because unused capacity is allowed.

## B — Invariant and proof

Sort by decreasing value/weight. Suppose an optimum takes some lower-density weight while higher-density weight remains available. Transfer δ weight from the lower to the higher item; capacity is unchanged and value cannot decrease. Repeat until the greedy prefix agrees with an optimum. The residual capacity then has the same problem form. At most one chosen item is partial.

Compare a/b against c/d with exact cross products ad and cb in BigInteger, avoiding rounded double densities and overflowing long multiplication.

## C — Model

```text
capacity50
(10,60) density6: take10
(20,100) density5: take20
(30,120) density4: take20/30
value60+100+80=240
```

## D — Steps

Sort indexed copies by exact density, tie by original position. Take min(remaining,item.weight) units, add `weightTaken*value/weight` to a reduced Rational, and subtract consumed capacity. Stop at zero remaining or zero density. No floating-point conversion is needed at any stage.

## E — Java implementation

[FractionalKnapsack.java](../examples/FractionalKnapsack.java) implements `Item`, `Rational`, `Take`, `Plan` and `maximize`. [GreedyExactChecks](../tests/GreedyExactChecks.java) enumerates every linear-program vertex on small instances: fully chosen subsets plus at most one partial item, comparing exact rationals.

## F — Normal and edge dry runs

Normal weights10,20,30/values60,100,120/capacity50 produces takes10,20,20 and value240/1. Edge one item(weight3,value2),capacity1 produces weightTaken1, exact value2/3. Capacity0 or no positive-value items returns0/1 and no takes. Zero weight is rejected, avoiding undefined density.

## G — Approach comparison

An arbitrary-order fill can consume capacity on low density. Enumerating LP vertices is an independent exponential optimum oracle. Sorting is optimal for divisible items by the exchange proof.0/1 knapsack forbids fractional transfers and defeats that proof; the160 versus220 counterexample is in lesson01.

## H — Complexity

O(n log n) comparisons plus O(n) rational additions and O(n) copied/output storage. Cross products are at most126-bit for long inputs, but rational accumulation can have larger intermediate operands. There is at most one fractional item, so reduced totals have bounded denominator from that item; report BigInteger arithmetic rather than pretending machine-word operations are universally constant. No recursion.

## I — Pattern recognition

“May take any fraction” changes the feasible set. The chosen fraction is consumedWeight/itemWeight, not consumedValue/itemValue. Exact ratios matter when densities are extremely close and integer cross products exceed long.

## J — Mistakes

Do not apply the rule to indivisible items, accept zero weights without a separate free-item policy, sort with integer division, compare ratios with subtraction, or truncate the final rational. The API's integral capacity/weights allow an optimal partial consumed weight to be an integer even though its fraction of an item is rational.

## K — Practice

Local exercise: implement an approximate display conversion only at the UI boundary, leaving exact optimization intact. Contrast with a0/1 knapsack DP in Chapter19. No LeetCode number is invented for this local fractional specification. Not Started.

## L — Worked problem

Take two items with equal valueMAX and weightsMAX andMAX−1. The latter has slightly greater density and must be ordered first. Taking capacity1 yields MAX/(MAX−1). Double division may round both densities to the same value; exact cross multiplication resolves the order.

## M — Exercises

1. Compute the normal value without floating point.
2. Explain the one-partial-item LP vertex oracle.
3. Produce a0/1 failure for density order. [Answers](../SOLUTIONS.md#3-fractional-knapsack).

## N — Interview questions

Why may an optimal solution be rearranged into density order? Equal-capacity transfers never lower value. Why ignore zero-value items? Filling capacity is optional. Is every returned take a whole item? No; its weight may be smaller than the item's weight.

## O — Revision and references

Original proof and implementation; [recorded source receipts](../../research/source-checks.json) distinguish retrieved references from unavailable official metadata. Local tests are not online submissions. The correctness argument explicitly depends on divisible nonnegative-value items.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [45. Jump Game II](https://leetcode.com/problems/jump-game-ii/) | Medium | Greedy, Array, Dynamic Programming | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#45) | Not Started |
| [55. Jump Game](https://leetcode.com/problems/jump-game/) | Medium | Greedy, Array, Dynamic Programming | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#55) | Not Started |
| [134. Gas Station](https://leetcode.com/problems/gas-station/) | Medium | Greedy, Array | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#134) | Not Started |

[Previous lesson](../02-interval-resources/README.md) · [Next lesson](../04-deadline-jobs/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
