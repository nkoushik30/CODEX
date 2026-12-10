# 0/1 knapsack: capacity is part of the state

## A — Concept overview

Each item has a positive integer weight and an integer profit. Choose each item at most once, total weight at most C, maximizing total profit. Empty selection is allowed, so negative profits need not be taken. This models a single budget and indivisible choices. Fractional knapsack is different: items can be split, permitting a ratio-based greedy proof. For 0/1 choices, density sorting is not generally optimal.

For weights `[10,20,30]`, profits `[60,100,120]`, capacity 50, density-greedy takes weights 10+20 for profit 160; the true optimum takes 20+30 for 220. Prerequisites are array indexing, recursion, capacity constraints and maximum over feasible alternatives.

## B — State, recurrence and correctness

Define F(i,c) as maximum profit obtainable using only items i..n−1 with remaining capacity c. Skip gives F(i+1,c). If weights[i]≤c, take gives profits[i]+F(i+1,c−weights[i]). Pick the maximum of legal alternatives. F(n,c)=0. Because weights are strictly positive, capacity zero permits no further takes; the implementation still computes its zero-valued state naturally.

Every valid selection either contains item i or does not. Removing i from a selection that contains it leaves a legal suffix solution within c−weights[i]. The induction hypothesis makes each suffix value optimal, proving the transition. Advancing i in both branches prevents reusing the same item and guarantees termination.

## C — State graph

```mermaid
graph TD
  a["F(i,c)"] -->|skip| b["F(i+1,c)"]
  a -->|take if it fits| d["profit i + F(i+1,c-weight i)"]
  b --> e["suffix states"]
  d --> e
```

The two-dimensional state is necessary: the same suffix with different remaining capacity may have a different optimum.

## D — Four algorithms

Recursive code evaluates the recurrence literally. Memoization caches by both i and c; since the empty subset gives at least zero, −1 is a safe uncomputed marker even when profits can be negative. Tabulation computes rows from i=n−1 down to zero, each from the next row. One-row optimization processes items in the same order and capacities **descending**, ensuring dp[c−weight] still refers to the prior item set.

## E — Runnable Java

[DpPatterns.java](../examples/DpPatterns.java) contains `knapsackRecursive`, `knapsackMemoized`, `knapsackTable`, and `knapsackOneRow`. It validates matching lengths, positive weights and nonnegative capacity. Fixed-width long sums use checked addition; allocation must fit the actual Java heap and array bounds. This pseudopolynomial algorithm is unsuitable for extremely large numeric C, even with small n. Run the [verification script](../../scripts/verify.sh).

## F — Two dry runs

### Weights `[2,3,4]`, profits `[4,5,7]`, C=5

Columns are available capacities 0..5. Rows correspond to items still available.

| Processed suffix | c=0 | c=1 | c=2 | c=3 | c=4 | c=5 |
|---|---:|---:|---:|---:|---:|---:|
| No items | 0 | 0 | 0 | 0 | 0 | 0 |
| Item 2: w4,p7 | 0 | 0 | 0 | 0 | 7 | 7 |
| Items 1..2: w3,p5 added | 0 | 0 | 0 | 5 | 7 | 7 |
| Items 0..2: w2,p4 added | 0 | 0 | 4 | 5 | 7 | 9 |

At final c=5, taking item 0 adds 4 to previous-row c=3 profit 5; answer 9. At c=4, keeping item 2 profit 7 beats taking item 0 alone profit 4.

### One item w=2,p=3,C=4

Descending updates c=4 first reads old dp[2]=0 and sets dp[4]=3; c=3 becomes3; c=2 becomes3. Answer3, using the item once. If capacities were ascending, c=2 becomes3 first, then c=4 reads that new3 and becomes6, illegally reusing the same item. This exact case is regression-tested. Empty items or zero capacity yield zero.

## G — Optimization rationale

Exhaustive subsets give an independent O(n2^n) baseline and a useful small-input oracle. Literal recursion is O(2^n), O(n) call stack. Memoization shares n(C+1) states, each with at most two transitions. Tabulation removes recursive stack costs and predictable iteration helps trace state. One-row DP reduces storage because each row needs only the previous row; descending c preserves that row's not-yet-overwritten smaller capacities. Ascending c is valid for some unbounded-knapsack recurrences, not this 0/1 recurrence.

## H — Complexity

Memoization and tabulation cost O(n(C+1)) time and O(n(C+1)) storage; memoization also has O(n) call stack. One-row costs O(n(C+1)) time and O(C+1) auxiliary memory with no recursion. Initialization is included. These bounds are pseudopolynomial: C is a numeric value encoded in O(log C) bits. If C is huge, consider value-based DP, meet-in-the-middle for small n, or a problem-specific approach rather than allocating a giant table.

## I — Recognition

Look for indivisible, nonreusable choices under an integer budget. Subset sum is a boolean feasibility version; equal partition introduces a target half-sum; counting subsets changes the combination operator and zero-item handling. Unbounded knapsack permits repeats, so its dependency/update order differs. Multiple resource budgets require extra state dimensions or another algorithm.

## J — Mistakes

Capacity-only memoization loses which items remain. Advancing i only after skip makes take reusable. Ascending capacities corrupt 0/1 semantics as shown in F. Using 0 for uncomputed conflicts with legitimate zero values; −1 is safe here because empty selection is allowed, but not for every DP. Zero/negative weights are rejected by this implementation; do not silently assume their semantics. int profits may sum above int range.

## K — Directly related practice candidates

All title/ID/difficulty/tag/access fields remain **officially unverified**. The reported labels below come from the pinned secondary metadata in [problems.json](../../problems.json), not a current official-page check. Access/premium status is unknown; if a page is unavailable, use the original local exercises while checking a free alternative. Rows explicitly identify adaptations/prerequisites rather than claiming one unchanged algorithm solves every task.

| Problem ID and title | Reported difficulty* | Pattern / adaptation | Priority | Suggested time | Status |
|---|---|---|---|---|---|
| [416. Partition Equal Subset Sum](https://leetcode.com/problems/partition-equal-subset-sum/) | Medium | Boolean subset capacity | Must Do | 35 min | Not Started |
| [494. Target Sum](https://leetcode.com/problems/target-sum/) | Medium | Counting/sign reduction with altered semantics | Must Do | 35 min | Not Started |
| [322. Coin Change](https://leetcode.com/problems/coin-change/) | Medium | Unbounded variant: update order differs | Must Do | 35 min | Not Started |

Attempt problems independently before reading [the separate chapter solutions](../SOLUTIONS.md). Official numeric constraints and judge acceptance are not claimed.
## L — Worked representative task

Maximize profit for the three items in F. Subset enumeration considers none, singles, pairs and all three; only pair weights 2+3 fits with profit 9, while 2+4 and 3+4 exceed C=5. The DP reaches the same optimum without enumerating every subset. Run `knapsackOneRow` for value only, or use the full table if chosen indices are required. The implementation does not mutate input arrays. The independent test oracle enumerates masks and sums weights/profits without using the production recurrence.

## M — Exercises

1. Return chosen item indices and verify total weight≤C and total profit equals the computed optimum. Sample selection `[0,1]`; empty input `[]`.
2. Implement a boolean subset-sum decision method for nonnegative weights. Test `[2,3,4]` target5 true, target1 false, target0 true; explain descending iteration and zero values.

[Separate answers](../SOLUTIONS.md) include runnable item reconstruction and boolean subset-sum methods with independent generated checks. Related-practice editorial expansion and official metadata checks remain open.

## N — Interview questions

**Why two state dimensions?** Suffix and remaining budget independently influence future choices. **What does 0/1 mean?** Each index may be chosen zero or one time, even if values repeat. **Can ratio greedy solve it?** The density counterexample in A disproves it. **How reconstruct?** Keep rows and compare a state's skip value; taking changes both i and c. **Follow-up:** explain value-based DP when profits are bounded and C is huge.

## O — Revision

Define F(i,c), start with empty-selection base zero, branch skip/take-if-fit, advance the item on both paths, and use descending capacities when compressing. Five checks: state both coordinates, prove the split, derive pseudopolynomial cost, trace the reuse counterexample, reconstruct an optimal subset from a table.

References: [CP-Algorithms knapsack overview](https://cp-algorithms.com/dynamic_programming/knapsack.html) is a further research target, not yet retrieved in this batch; [research status](../../REFERENCES.md).

[Previous: House Robber](../01-house-robber/README.md) · [Chapter home](../README.md) · [Main handbook](../../README.md) · [Next: problem collection](../PROBLEMS.md) · [Practice](../PROBLEMS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [121. Best Time to Buy and Sell Stock](https://leetcode.com/problems/best-time-to-buy-and-sell-stock/) | Easy | Array, Dynamic Programming | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#121) | Not Started |
| [70. Climbing Stairs](https://leetcode.com/problems/climbing-stairs/) | Easy | Memoization, Math, Dynamic Programming | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#70) | Not Started |
| [53. Maximum Subarray](https://leetcode.com/problems/maximum-subarray/) | Medium | Array, Divide and Conquer, Dynamic Programming | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#53) | Not Started |

[Previous lesson](../01-house-robber/README.md) · [Next lesson](../03-state-models/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
