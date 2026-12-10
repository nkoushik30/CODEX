# Target Sum as exact indexed subset counting

## A — Purpose and contract

Each nonnegative indexed value receives independently a plus or minus sign. targetSumWays returns exact BigInteger count for a signed long target; equal-valued indices and zero signs remain distinct choices. Empty input has one assignment for target0 and zero otherwise. The selected-subset table is subject to the explicit numeric cap.

## B — State and correctness

Let total S and minus-subset sum M. Signed total is(S−M)−M=S−2M, so M=(S−target)/2. If target lies outside[−S,S] or parity is odd there are no assignments. Otherwise sign assignments correspond bijectively to indexed minus subsets. Descending addition counts each occurrence once. For value0, ways[s]+=ways[s] correctly doubles every existing count because+0 and−0 are different indexed sign assignments.

## C — State diagram

```text
[1,1,1,1,1], target3: M=(5−3)/2=1
choose which of5 indices is negative →5 assignments
[0,0,1], target1: M0, each zero sign doubles →4
```

## D — Algorithm steps

Validate/sum values in checked long, apply range/parity tests before allocation, derive selected target with checked subtraction, enforce table cap, seed ways0=1 and other states0, then descend for every value using exact addition. Return the selected target count without changing source values.

## E — Executable Java

[DpSubsetCoins.java](../examples/DpSubsetCoins.java), [DpSubsetChecks.java](../tests/DpSubsetChecks.java). All numeric tables explicitly cap target/capacity at1,000,000; larger needed tables throw instead of claiming infeasibility. This cap bounds one dimension, not total work or JVM safety. Inputs unchanged.

## F — Normal and boundary dry runs

Normal five1s,target3 yields5: after each1 the count for sum1 is1,2,3,4,5. Boundary[0,0,1],target1 yields4 through successive doubles at sum0; empty,target0 gives1. A targetLong.MIN_VALUE is outside the supported input sum range and returns0 without unsafe abs/subtraction. A valid minus target needing a table above the cap throws.

## G — Approaches

Enumerating all2^n sign masks is a direct independent oracle. A sparse map from signed sums to counts avoids a dense target dimension in some cases but may still have exponentially many states. The reduction exploits nonnegative values; it is not silently extended to arbitrary signed items.

## H — Complexity

O(nT) BigInteger additions/O(T) values; counts≤2^n require O(n) bits, giving safe O(n²T) bit work and O(nT) payload bits. Range/parity impossibility can return after O(n) validation without a table. Java int-array totals fit long here; checked arithmetic states the policy explicitly.

## I — Recognition

A plus/minus assignment with nonnegative values can often be rewritten as a subset-count equation. Derive it algebraically before choosing a half-sum or parity test; copying the equal-partition condition would solve a different target problem.

## J — Mistakes and failures

Do not remove zeros/duplicates, use boolean OR, count value multisets instead of indexed assignments, apply abs toLong.MIN_VALUE, or turn an unsupported table into0. Exact count width may grow exponentially even when there is only one numeric sum state.

## K — Practice

LC494 Target Sum, reported Medium,45 minutes; Not Started, official metadata unverified. Wrapper checks BigInteger→int at judge boundary and tests zero multiplicities.

## L — Worked reasoning

With100 zeros and target0, every one of2^100 sign assignments is valid. The table has one cell whose exact count doubles100 times; this illustrates why state count and result bit width are separate complexity concerns.

## M — Exercises

11. Derive the bijection, trace zeros and explain impossible parity. [Answers](../SOLUTIONS.md#11-target-signs).

## N — Interview checks

Do two zero signs produce distinct assignments? Yes. Why descend for a zero? The cell doubles exactly once for that occurrence. Does a target outside total range need a large allocation? No.

## O — Revision and references

Original Java/proofs and independent mask/route/count-vector tests. Pinned CP-Algorithms knapsack was retrieved/read on2026-12-10; [receipts](../../research/source-checks.json) and [notes](../../REFERENCES.md). Official practice metadata/access remains unverified; learner items Not Started.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [494. Target Sum](https://leetcode.com/problems/target-sum/) | Medium | Array, Dynamic Programming, Backtracking, Knapsack, 0-1 Knapsack | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#494) | Not Started |
| [121. Best Time to Buy and Sell Stock](https://leetcode.com/problems/best-time-to-buy-and-sell-stock/) | Easy | Array, Dynamic Programming | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#121) | Not Started |
| [70. Climbing Stairs](https://leetcode.com/problems/climbing-stairs/) | Easy | Memoization, Math, Dynamic Programming | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#70) | Not Started |

[Previous lesson](../10-subset-partition/README.md) · [Next lesson](../12-unbounded-bounded/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
