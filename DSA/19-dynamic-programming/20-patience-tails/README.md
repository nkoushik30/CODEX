# Minimal tails, binary search and real subsequence witnesses

## A — Purpose and contract

lisPatience/ldsPatience return a real strict monotone subsequence in O(n log n) time. LIS tail[p] is the smallest possible final value among all achieved length p+1 subsequences. LDS uses the largest possible final value under reversed comparisons. Tail values at different lengths are summary states and need not themselves occur in valid index order.

## B — State and correctness

For LIS, tails are strictly increasing. Binary search finds the first tail≥x; all shorter tails are<x, so x can extend the preceding length. Replacing that tail by a smaller x cannot harm any future extension, and extending beyond the current array proves one longer subsequence exists. No longer position is legal because its preceding tail is≥x. Equal x is ignored to retain an earlier equivalent endpoint. LDS uses the reversed inequality and analogous domination.

For reconstruction, parent[currentIndex] captures the actual tailIndex at the previous length before replacement. Those immutable predecessor indices refer to earlier input positions, so the final longest tail's parent chain is a genuine witness even when the summary tail values are not.

## C — State diagram

```text
10→[10],9→[9],2→[2],5→[2,5],3→[2,3]
7→[2,3,7],101→[2,3,7,101],18→[2,3,7,18]
input[2,3,1] final tails[1,3] is NOT an input-order subsequence
stored parents still reconstruct[2,3]
```

## D — Algorithm steps

Allocate tail values, endpoint indices and parents, track used length. Binary search within used positions only, using direct comparison for increasing/decreasing. Skip equal replacement; otherwise capture preceding endpoint as parent and replace/append. Reconstruct from tailIndex[used−1], not by returning the tail array.

## E — Executable Java

[DpSequences.java](../examples/DpSequences.java), [DpSequenceChecks.java](../tests/DpSequenceChecks.java). Source arrays remain unchanged; returned index/value lists are immutable. Quadratic/count routines explicitly cap n at5000; tails methods are subject to ordinary time/memory limits rather than that cap.

## F — Normal and boundary dry runs

LIS normal displayed8 values returns indices[2,4,5,7]/values[2,3,7,18], length4. Boundary[2,3,1] returns a valid[2,3] despite summary tails[1,3]; equal[2,2] length1, empty length0.

LDS normal[10,9,2,5,3,7,101,18] returns10,9,5,3 length4. Boundary[MIN,MAX] has decreasing length1; reversing comparisons does not overflow. A100,000-element increasing chain is tested with full witness validation; the quadratic teaching cap does not apply here.

## G — Approaches

Quadratic ending DP explicitly considers every predecessor; tail domination summarizes them for the unweighted length objective. A Fenwick/segment-tree query after coordinate compression is a more general alternative for weighted/count variants. Ordinary tails alone does not preserve the multiplicity distribution needed by exact LIS counting.

## H — Complexity

O(n log(n+1)) comparisons plus O(n) reconstruction, O(n) auxiliary arrays and O(n) witness. Empty input is constant. No numeric sentinels, hashing or recursion. Fixed-width comparisons are safe across the full int domain. Tail arrays record one representative per length, not all optimal subsequences.

## I — Recognition

A best-ending state can sometimes be replaced by a dominating boundary value. Prove “smaller tail is never worse for future extension” before binary-searching; the sorted-tail property is a consequence of the state meaning, not an assumption about input order.

## J — Mistakes and failures

Do not use first tail>x for strict LIS without additional duplicate logic, return summary tails as a witness, sort input, overwrite endpoint parents by position rather than input index, or infer weighted/count optima from the same one-tail summary.

## K — Practice

LC300 canonical adapter uses this tested witness engine and returns length; reported Medium,45 minutes, Not Started. Official metadata/access unknown. Reproduce quadratic and tails witnesses side by side rather than require them to be identical.

## L — Worked reasoning

At input1 after[2,3], replacing tail length1 from2 to1 improves future extension potential but its input position is after the length2 endpoint3. Thus the summaries[1,3] cannot be a witness, while the saved parent of3 still points to original2. This example separates optimization state from reconstruction history.

## M — Exercises

20. Trace all lower bounds, prove strict sorted tails and explain the[2,3,1] witness. [Answers](../SOLUTIONS.md#20-tails).

## N — Interview checks

What changes for nondecreasing subsequences? Equality must be permitted, usually using upper bound; that is a different contract. Does smaller tail mean lexicographically best witness? Not necessarily. Are tails a sorted copy of input? No.

## O — Revision and references

Original Java17/proofs and independent mask/action-tree oracles. Pinned CP LIS was retrieved/read on2026-12-10; [receipts](../../research/source-checks.json) and [reference notes](../../REFERENCES.md). Stock state derivations are original and use the already retrieved DP framework. Official practice metadata/access remains unverified; no online acceptance claimed.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [300. Longest Increasing Subsequence](https://leetcode.com/problems/longest-increasing-subsequence/) | Medium | Array, Binary Search, Dynamic Programming, Longest Increasing Subsequence | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#300) | Not Started |
| [121. Best Time to Buy and Sell Stock](https://leetcode.com/problems/best-time-to-buy-and-sell-stock/) | Easy | Array, Dynamic Programming | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#121) | Not Started |
| [70. Climbing Stairs](https://leetcode.com/problems/climbing-stairs/) | Easy | Memoization, Math, Dynamic Programming | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#70) | Not Started |

[Previous lesson](../19-monotone-subsequences/README.md) · [Next lesson](../22-stock-state-model/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
