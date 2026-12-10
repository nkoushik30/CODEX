# From repeated recursion to a complete DP state

## A — Purpose and contract

A DP state records exactly the information needed to determine a residual answer. Overlapping subproblems mean the same state appears through different histories; memoization can share its result. Optimal substructure means an optimal answer can be composed from optimal compatible residual answers. Counting recurrences need a partition of possibilities rather than an optimization argument. Define the value represented by each state before choosing storage.

## B — State and correctness

Fibonacci F(n) needs only n because all histories reaching that n ask the same question. Frog energy E(i) needs the current index and fixed heights; variable-length crossing requires(index,lastJump) because future legal moves depend on the last jump. Knapsack F(i,c) needs both item suffix and remaining capacity. Omitting information merges unequal residual problems and can produce a confidently wrong cache.

Correctness template: partition every valid solution by its last/next legal choice, prove each residual matches a state, combine by sum/min/max/OR as required, and establish base cases. A decreasing measure or topological order makes the dependency graph acyclic.

## C — State diagram

```text
F(5) → F(4),F(3)
F(4) → F(3),F(2)   repeated F(3) is one state
knapsack F(i,c) → skip F(i+1,c)
                 take profit[i]+F(i+1,c-weight[i])
```

## D — Algorithm steps

1. Write the state sentence, including output meaning and mutation contract.
2. List legal transitions and their combination operator.
3. State all terminal/base/unreachable cases separately.
4. Prove completeness and nonduplication (for counts).
5. Choose a dependency order and cache key.
6. Implement a baseline and compare tiny inputs with a different oracle.

## E — Executable Java

[DpBasics.java](../examples/DpBasics.java), [DpBasicChecks.java](../tests/DpBasicChecks.java). supplies literal recursion, memoization, tables and rolling states. Existing [House Robber](../01-house-robber/README.md) and [0/1 knapsack](../02-zero-one-knapsack/README.md) give full pick/not-pick implementations and reconstruction tests. All input arrays remain unchanged.

## F — Normal and boundary dry runs

Normal F(5): F4/F3 depend on F3/F2 and F2/F1; cache F0=0,F1=1, then F2=1,F3=2,F4=3,F5=5. Boundary F0 returns0, while zero-step stairs returns1 because there is one empty sequence. Equal numeric index0 does not imply equal meanings across different APIs.

Pick/not-pick normal weights[2,3],profits[4,5],capacity3 compares skip item0→5 with take item0→4, returns5. Boundary no items returns0 because empty selection is allowed; negative profits need not be taken. These traces use the already tested knapsack recurrence.

## G — Approaches

Brute recursion repeats work but exposes the recurrence. Memoization shares encountered states; tabulation visits a prescribed state domain. Greedy discards alternatives through a safe-choice theorem, while DP compares alternatives explicitly. Optimal substructure alone does not prove greedy choice.

## H — Complexity

Count states × transition work, then add preprocessing/output and arithmetic costs. F has n+1 states and two dependencies; knapsack has O(nC) states and O(1) fixed-width transitions. Capacity/target dependence is pseudopolynomial in numeric value, not polynomial in its bit encoding. Dense tables can waste space when only sparse states are reachable.

## I — Recognition

Different histories with the same residual decision problem suggest DP. A state key must determine all future legal moves and their objective contribution. “Recursion exists” alone is insufficient: cyclic dependencies may need graph algorithms, not naive memo recursion.

## J — Mistakes and failures

Do not use0 as uncomputed when0 is a valid answer, memoize only index for a capacity-dependent problem, choose min when counting alternatives, or count overlapping alternatives twice. Base cases are mathematical definitions, not convenient array initializers.

## K — Practice

Start with local F/stairs/frog and shared198/416 patterns. Metadata is secondary/unverified; all learner items Not Started. Each following lesson specifies exact problem variants and practice interfaces.

## L — Worked reasoning

Why knapsack needs capacity: with one remaining item(weight3,profit5), residual capacity2 yields0 while3 yields5. Same suffix index, different answer. Why crossing needs last jump: at the same stone, previous jump1 permits next1/2, whereas previous4 permits3/4/5.

## M — Exercises

3. Write states and base cases for F, stairs, frog energy and knapsack. Give one invalid cache key and a counterexample. [Answers](../SOLUTIONS.md#3-state-models).

## N — Interview checks

What proves transition completeness? Every solution falls into a listed legal choice class. What proves the cache valid? Equal keys imply identical residual problems. Can counting DP have no optimization objective? Yes.

## O — Revision and references

Original proofs, examples and Java17. Pinned CP-Algorithms introduction to DP and knapsack were retrieved/read on2026-12-10; [receipts](../../research/source-checks.json) and [notes](../../REFERENCES.md) distinguish actual retrieval from unavailable official metadata. No online submission claimed.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [121. Best Time to Buy and Sell Stock](https://leetcode.com/problems/best-time-to-buy-and-sell-stock/) | Easy | Array, Dynamic Programming | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#121) | Not Started |
| [70. Climbing Stairs](https://leetcode.com/problems/climbing-stairs/) | Easy | Memoization, Math, Dynamic Programming | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#70) | Not Started |
| [53. Maximum Subarray](https://leetcode.com/problems/maximum-subarray/) | Medium | Array, Divide and Conquer, Dynamic Programming | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#53) | Not Started |

[Previous lesson](../02-zero-one-knapsack/README.md) · [Next lesson](../04-memo-tabulation/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
