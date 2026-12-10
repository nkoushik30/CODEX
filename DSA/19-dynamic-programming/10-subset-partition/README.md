# Subset feasibility and equal partition with indexed occurrences

## A — Purpose and contract

subsetSum accepts nonnegative int occurrences and a nonnegative target. Each input index is usable at most once; duplicate values remain separate items. Returns feasibility, not a count/witness. equalPartition asks whether all occurrences can be split into two groups of equal sum, including empty groups; empty input succeeds. The target table has an explicit resource cap, distinct from a false mathematical answer.

## B — State and correctness

After processing i items, reachable[s] means some subset of exactly those available indices sums to s. Each next item can be excluded or included once. Descending s keeps reachable[s−value] from the previous item frontier, preventing reuse of the same occurrence. Zero values preserve feasibility without changing sums. Equal partition requires total even, then a subset of total/2; its complement automatically has the other half because all values are included in the total.

## C — State diagram

```text
values[2,3,7], target5
start {0}; after2 {0,2}; after3 {0,2,3,5}
7 cannot fit a state≤5; target reachable
```

## D — Algorithm steps

Validate nonnegative values/target and supported table size. Seed reachable0=true. For each occurrence scan target down to its value and OR the include state. Equal partition sums in checked long, rejects odd totals immediately, validates half-table size, then invokes subset feasibility.

## E — Executable Java

[DpSubsetCoins.java](../examples/DpSubsetCoins.java), [DpSubsetChecks.java](../tests/DpSubsetChecks.java). All numeric tables explicitly cap target/capacity at1,000,000; larger needed tables throw instead of claiming infeasibility. This cap bounds one dimension, not total work or JVM safety. Inputs unchanged.

## F — Normal and boundary dry runs

Subset normal displayed values reach5 using2+3. Boundary target0 is true even for empty input; [0,0] does not create a new positive sum. Negative values reject because the bounded nonnegative sum state is not designed for them.

Partition normal[1,5,11,5] total22 finds half11 (one occurrence11 versus1+5+5). Boundary[1,2] total3 is false before allocation; empty total0 is true. TwoMAX values have a mathematically feasible partition but exceed the supported half-table cap and throw, not false.

## G — Approaches

All2^n index masks are an independent feasibility oracle. Full item×sum tables make inclusion/exclusion visible; one-row descending updates retain the same semantics. Ascending updates would solve a reuse-enabled problem instead. Signed subset sums require a different range/map representation and are outside this API.

## H — Complexity

O(nT) primitive work/O(T) booleans plus O(n) validation. equalPartition additionally sums in O(n); T=total/2. This is pseudopolynomial in numeric target, not its input bit length. No recursion or returned witness. A practical cap does not make an n×T worst-case workload small.

## I — Recognition

Choose/skip each occurrence under a sum constraint suggests0/1 DP. If the task asks counts, replace OR with exact addition and reason about duplicates/zeros; if reuse is allowed, change transition order or item state.

## J — Mistakes and failures

Do not deduplicate occurrences, iterate sums upward, let total overflow int, label a resource failure unsatisfiable, or initialize positive sums true. A valid zero is not an uncomputed marker.

## K — Practice

LC416 Partition Equal Subset Sum, reported Medium,40 minutes. Official metadata/access unknown; Not Started. Local subset task uses the same core with an arbitrary supported target.

## L — Worked reasoning

A single value2,target4 must be false. Upward updates would set reachable2 from0 and then reachable4 from the just-updated2, incorrectly reusing the same item. This counterexample proves why storage order encodes the occurrence constraint.

## M — Exercises

10. Trace[2],target4 in both update directions and prove complement equivalence. [Answers](../SOLUTIONS.md#10-subset-partition).

## N — Interview checks

Why empty partition succeeds? Two empty groups have equal sum0 under this contract. Does a zero item double feasibility? No, feasibility is boolean; counting has different behavior. Why use long total? Many valid int occurrences can sum beyond int.

## O — Revision and references

Original Java/proofs and independent mask/route/count-vector tests. Pinned CP-Algorithms knapsack was retrieved/read on2026-12-10; [receipts](../../research/source-checks.json) and [notes](../../REFERENCES.md). Official practice metadata/access remains unverified; learner items Not Started.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [416. Partition Equal Subset Sum](https://leetcode.com/problems/partition-equal-subset-sum/) | Medium | Array, Dynamic Programming, Knapsack, 0-1 Knapsack | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#416) | Not Started |
| [121. Best Time to Buy and Sell Stock](https://leetcode.com/problems/best-time-to-buy-and-sell-stock/) | Easy | Array, Dynamic Programming | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#121) | Not Started |
| [70. Climbing Stairs](https://leetcode.com/problems/climbing-stairs/) | Easy | Memoization, Math, Dynamic Programming | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#70) | Not Started |

[Previous lesson](../09-triangle-falling/README.md) · [Next lesson](../11-target-sign-counts/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
