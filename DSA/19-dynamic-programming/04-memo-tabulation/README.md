# Fibonacci: literal recursion, top-down memoization and bottom-up tables

## A — Purpose and contract

All Fibonacci APIs return exact BigInteger F(n), F0=0,F1=1. Negative n rejects. Literal recursion has a teaching cap35, recursive memo cap512; these protect examples from unbounded exponential work/depth but are not universal JVM guarantees. Table/rolling require nonnegative n and remain subject to real memory/time limits. Memo storage is per call, not a global cache.

## B — State and correctness

For n≥2, every Fibonacci result is F(n−1)+F(n−2); strong induction from F0/F1 proves the value. Literal recursion expands both dependencies repeatedly. Memoization computes each key once, using null as uncomputed and allowing cached zero. Tabulation fills increasing n because both dependencies have smaller indices.

## C — State diagram

```text
n:      0 1 2 3 4 5 6
F(n):   0 1 1 2 3 5 8
memo asks downward, stores on return
textbook table fills left→right
```

## D — Algorithm steps

Recursive: reject outside0..35, return base or two child sums. Memo: allocate n+1 null slots, return cached value if present, otherwise compute/store. Table: allocate with Math.addExact(n,1), seed0/1, fill indices2..n. All use immutable exact arithmetic. Inspect the complete source rather than assuming primitive int formulas remain exact at large n.

## E — Executable Java

[DpBasics.java](../examples/DpBasics.java), [DpBasicChecks.java](../tests/DpBasicChecks.java). methods fibonacciRecursive, fibonacciMemo, fibonacciTable. Independent tests count tilings by binomial combinations instead of evaluating the same recurrence, compare0..300, and exercise memo512 boundary.

## F — Normal and boundary dry runs

Literal normal F5 expands F4+F3=3+2=5, recomputing F3/F2. Boundary F0 returns0 without child calls;36 rejects at the teaching limit.

Memo normal F5 descends through F1/F0, stores F2=1,F3=2,F4=3,F5=5 and reuses cached dependencies. Boundary n0 caches a legitimate0;512 computes exactly,513 rejects.

Table normal n5 builds[0,1,1,2,3,5], returning5. Boundary n0 allocates one slot[0] and never accesses slot1. nMAX cannot allocate n+1 and fails checked length arithmetic instead of wrapping.

## G — Approaches

Exponential recursion is useful only for tiny demonstrations/oracles. Top-down memo computes only requested dependency states but uses call frames. Bottom-up order removes recursive frames and is often easier to bound. For Fibonacci all prefix states are needed either way, so memo does not save state count versus a table.

## H — Complexity

Literal O(2^n) additions as a safe bound; memo/table O(n) additions. F(n) has Θ(n) bits, so growing-number additions give O(n²) bit work for memo/table, not constant-cost arithmetic. Memo/table retain O(n) values totaling O(n²) bits; recursive memo has O(n) frames. Literal recursion also has O(n) frames and a conservative O(n²) live operand-bit bound. Caps are part of these example contracts.

## I — Recognition

A one-index recurrence with repeated smaller dependencies is a natural first DP. Decide whether the required output is one value or an entire table before keeping all intermediate states.

## J — Mistakes and failures

Do not overflow int/long silently, allocate negative n+1 after overflow, skip the n0 table case, treat cached0 as absent, or present language recursion as safe for arbitrary n. Exact arithmetic eliminates numeric wrap, not resource exhaustion.

## K — Practice

LC509 Fibonacci Number, reported Easy;20 minutes, Not Started, official metadata/access unverified. Judge wrapper checks BigInteger→int conversion; its constraints fit. Use n100 locally to see why the core is wider than the judge interface.

## L — Worked reasoning

F100=354224848179261915075 exceeds long. A recurrence can be mathematically correct and still implemented incorrectly with fixed-width addition. BigInteger keeps correctness; the complexity report must then count the growing bit length.

## M — Exercises

4. Trace cache hits for F6, compare state count with call count, and explain zero caching and512 cap. [Answers](../SOLUTIONS.md#4-fibonacci-methods).

## N — Interview checks

Memoization versus memorization? A cache keyed by state. Is O(n) arithmetic operations the full bit complexity? No. Does a valid cached zero need a separate sentinel? Null distinguishes it here.

## O — Revision and references

Original proofs, examples and Java17. Pinned CP-Algorithms introduction to DP and knapsack were retrieved/read on2026-12-10; [receipts](../../research/source-checks.json) and [notes](../../REFERENCES.md) distinguish actual retrieval from unavailable official metadata. No online submission claimed.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [509. Fibonacci Number](https://leetcode.com/problems/fibonacci-number/) | Easy | Recursion, Memoization, Math, Dynamic Programming | Recommended | 25 min | [Three prompts](../../PRACTICE_HINTS.md#509) | Not Started |
| [121. Best Time to Buy and Sell Stock](https://leetcode.com/problems/best-time-to-buy-and-sell-stock/) | Easy | Array, Dynamic Programming | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#121) | Not Started |
| [70. Climbing Stairs](https://leetcode.com/problems/climbing-stairs/) | Easy | Memoization, Math, Dynamic Programming | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#70) | Not Started |

[Previous lesson](../03-state-models/README.md) · [Next lesson](../05-rolling-stairs/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
