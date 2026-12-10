# Digit DP: tight bounds, leading zeros and decimal state

## A — Purpose and contract

digitSumCount counts integers0..upper with a specified nonnegative decimal digit sum; negative upper means no integers. digitSumRange uses0≤lower≤upper. noEqualAdjacent counts canonical decimal numbers with no equal neighboring digits, including zero once. Exact BigInteger counts avoid an upper+1 long overflow at MAX. Source bounds are long, so at most19 digits.

## B — State and correctness

A padded fixed-width decimal representation is unique for every number in0..upper. tight indicates whether the processed prefix still equals the upper-bound prefix; a nontight prefix may choose0..9. For digit sum, accumulate sum and prune above wanted; leading zeros do not change it.

For adjacency, leading zeros must not create fake repeats. State(position,tight,started,last) keeps last=10 sentinel until a nonzero digit begins the canonical representation. Once started, an equal next digit rejects. The all-leading-zero path represents zero exactly once. Each legal number has one digit path, proving soundness/completeness.

## C — State diagram

```text
upper20,sum2 →2,11,20 (3numbers)
no equal adjacent in0..20 →all21numbers except11 →20
tight1 may loosen; tight0 never becomes tight1 again
```

## D — Algorithm steps

Initialize one tight empty prefix, roll exact count layers digit by digit, bound each choice by tight status and update flags. Sum accepted final states. Range counting subtracts counts through lower−1; at lower0 that helper sees−1 and returns0.

## E — Executable Java

[DpAdvanced.java](../examples/DpAdvanced.java) contains complete standalone Java17 methods/mains, generated without execution testing as requested.

## F — Normal and boundary dry runs

Normal countDigitSum(20,2)=3; range10..20,sum2 counts11/20=2. Boundary upper0,sum0 counts1; sum larger than9×digitCount gives0 without a large table. NoAdjacent normal0..20 returns20; boundary upper0 returns1, while padded00 never creates multiple copies of zero.

## G — Approaches

Brute enumerate every number for a small bound; a per-number digit check does not scale to longMAX. Digit DP replaces the numeric range by a short prefix-state graph. Removing tight counts all fixed-width strings rather than the bounded integer range.

## H — Complexity

For D≤19 and target S≤9D, digit sum uses O(D·S·10) additions/O(S) exact states per flag. Adjacency uses O(D·2·2·11·10) additions and constant flag-state count. Counts across all digit sums partition MAX+1=2^63 numbers, so total-count arithmetic must not overflow long.

## I — Recognition

Counting integers by digit properties under a huge bound suggests prefix digits/tight. Properties of canonical digits require started/leading-zero semantics. Carry only the property information needed by future choices.

## J — Mistakes and failures

Do not let loose prefixes become tight again, count leading zeros as canonical repeated digits, compute MAX+1 in long, subtract1 from an unchecked invalid lower bound, or conflate a negative upper helper with a negative valid integer domain.

## K — Practice

Local tasks: sum the digit-sum buckets conceptually and compare0..20 enumeration; no fabricated LeetCode number. Generalize to digit residues only after defining the additional state.

## L — Worked reasoning

Numbers2,11,20 all have sum2 and padded representations02,11,20 at width2. They are three distinct paths. For the adjacency property, padded02 is valid because the first0 is not yet a canonical digit, while canonical11 is invalid.

## M — Exercises

28. Trace tight/started transitions and prove the range subtraction. [Answers](../SOLUTIONS.md#28-digits).

## N — Interview checks

Why last10? It is outside real digits0..9 and denotes not started. Why is zero counted? The all-leading-zero path is deliberately accepted once.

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

[Previous lesson](../27-prefix-partition/README.md) · [Next lesson](../29-probability-dp/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
