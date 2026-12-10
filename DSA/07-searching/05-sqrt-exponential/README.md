# Integer square roots and exponential search bracketing

## A — Purpose and contract

Integer floor sqrt returns largest r with r²≤n for nonnegative long n; negative rejects. Multiplying candidate² can overflow, so compare candidate≤n/candidate. Exponential search finds a sorted-array bracket by capped doubling before a lower-bound search. It is a finite random-access-array API, not a claim of reading an unbounded stream safely.

## B — Invariant and correctness

Square feasibility is monotone true→false for r≥0. Maintain inclusive low/high containing the last feasible r, upper-middle so low=middle progresses. While low<high, middle≥1, so division never divides by0. Bound high≤3037000499=floor sqrt(Long.MAX_VALUE), and0≤n smaller cases narrow naturally. Exponential bounds grow while their values<target; every skipped prior bound is strictly below target, so a first occurrence remains in the final bracket. Capping doubling prevents index overflow; lower_bound then finds the first match or proves absent.

## C — Model

```text
sqrt8: candidates0..8 -> reject4 -> accept2 -> reject3 ->2
exponential indices1,2,4,8,... (cap at n), then binary within bracket
```

## D — Steps

Sqrt validate n≥0, choose high=min(n,3037000499), use upper middle and division. Exponential handles empty, doubles until bound out of range/value≥target, sets a safe capped half-open bracket, lower-bounds there and checks equality. Do not read at a capped index n or compute n+1 blindly.

## E — Complete Java

[SearchExtensions.java](../examples/SearchExtensions.java): floorSqrt,exponentialFirst. [SearchChecks.java](../tests/SearchChecks.java) verifies sqrt via independent BigInteger squares and first exponential matches via scans, across duplicates/missing/extreme values. All arrays remain unchanged.

## F — Normal and boundary dry runs

Sqrt normal8: low0/high8, mid4 gives4>8/4=2→high3;mid2≤8/2=4→low2;mid3>8/3=2→high2;return2. Tricky n0 skips loop/returns0, n1 returns1, MAX_LONG returns3037000499; independent BigInteger verifies r²≤n<(r+1)². Negative rejects.

Exponential normal[1,2,2,5,9],target2: bound1 already value2; bracket[0,2), mids1 then0, first index1. Tricky target10: bounds1→2→4→5(cap); bracket[2,5) ends at5 and equality check reports−1. Empty−1; singleton present0. Duplicates cannot hide an earlier answer because every expanded bound was strictly below target.

## G — Approaches

Sqrt linear increment O(sqrt n) is too slow for large n; floating sqrt then correction can work but needs exact boundary checks. Division-based binary search avoids floating rounding and square overflow. Ordinary full-array binary is simpler when length known; exponential bracketing is helpful when the target lies near the front or an accessor's useful range is not yet known. A true unbounded accessor needs an explicit out-of-range protocol.

## H — Complexity

Sqrt O(log n) word steps, capped by about32 iterations here, O(1) space. Exponential O(log(p+2)) comparisons when the first target position p exists, O(log(n+1)) worst-case absent, O(1) space. Random access is assumed; a linked-list accessor would change access costs. Sqrt output fits long and division guard handles every valid n.

## I — Recognition

Monotone numeric feasibility suggests safe predicate search; unknown useful sorted range suggests exponential bracketing. “Square root” must specify floor/exact/real approximation and numeric domain.

## J — Common mistakes

Do not square a long candidate unchecked, divide by0 at lower midpoint0, use floating equality as exact integer proof, double an int bound past its capacity, or dereference n. A finite-array method is not automatically safe for a stream/accessor with exceptions.

## K — Practice

[69. Sqrt(x)](https://leetcode.com/problems/sqrtx/) (reported Easy), [367. Valid Perfect Square](https://leetcode.com/problems/valid-perfect-square/) (Easy), [704. Binary Search](https://leetcode.com/problems/binary-search/) (Easy). Official metadata/access unverified. Must Do69, Recommended367/704 alternate;20–25 minutes; Not Started. Original exponential-bracket exercises directly test the technique.

## L — Worked task

Local69 summary8 returns2 because4≤8<9. For2147395599, r46339 satisfies r²≤n and46340²=2147395600 is one too high. The general long implementation handles larger domains; judge69 adapter takes int input/output and preserves the exact floor contract.

## M — Exercises

1. Validate random nonnegative long roots with BigInteger square inequalities, including0/1/MAX.
2. Compare exponential first search with scans for all positions/duplicates/missing cases and explain its finite-access contract. [Answers](../SOLUTIONS.md).

## N — Interview checks

Why division? Equivalent positive comparison without multiplication overflow. Why upper middle? Last feasible retains low. Why capped doubling? Bounds are indices, not unlimited integers. Why strict<target expansion? Preserves the first equal position inside the bracket.

## O — Revision and references

Trace both boundary methods and account for access cost. CP binary-search reference retrieved2026-12-09; [receipt](../../research/source-checks.json). Integer safety/proofs/code are original.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Solutions](../SOLUTIONS.md) · [Handbook](../../README.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [69. Sqrt(x)](https://leetcode.com/problems/sqrtx/) | Easy | Math, Binary Search, Newton's Method | Recommended | 25 min | [Three prompts](../../PRACTICE_HINTS.md#69) | Not Started |
| [367. Valid Perfect Square](https://leetcode.com/problems/valid-perfect-square/) | Easy | Math, Binary Search | Recommended | 25 min | [Three prompts](../../PRACTICE_HINTS.md#367) | Not Started |
| [704. Binary Search](https://leetcode.com/problems/binary-search/) | Easy | Array, Binary Search | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#704) | Not Started |

[Previous lesson](../04-answer-greedy/README.md) · [Next lesson](../06-matrix-search/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
