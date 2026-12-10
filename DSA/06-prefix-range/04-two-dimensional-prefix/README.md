# Two-dimensional prefix sums and rectangle cancellation

## A — Purpose and contract

A static matrix index answers rectangle sums after one preprocessing pass. Use P[r][c] for the sum of source rows[0,r),columns[0,c). Rectangles are half-open[top,bottom)×[left,right), including valid empty rectangles. Shared ArrayFamilies.prefix2D/rectangleSum is the canonical implementation, with rectangularity validation and checked long arithmetic; this lesson supplies range-focused instruction rather than an inconsistent duplicate.

## B — Invariant and correctness

For each source cell a[r][c], P[r+1][c+1]=a[r][c]+P[r][c+1]+P[r+1][c]−P[r][c]. Top/left regions overlap in P[r][c], so subtract once. A query is P[bottom][right]−P[top][right]−P[bottom][left]+P[top][left]. The first two removals each remove the top-left overlap, so add it once. Empty margins initialize to0. Induction over rows/columns proves preprocessing; inclusion/exclusion proves each query.

## C — Model

```text
whole prefix(bottom,right)
remove top strip(top,right) and left strip(bottom,left)
add overlapping top-left(top,left)
remaining = requested rectangle
```

## D — Steps

Validate a rectangular matrix; allocate a zero border; fill row-major using the recurrence. Validate query bounds, then use four boundary values. Current canonical checked arithmetic rejects unrepresentable required values/intermediates; a BigInteger implementation is the extension when broader exact ranges are needed. Shared judge304 converts inclusive endpoints to half-open.

## E — Complete Java

[ArrayFamilies.java](../../01-arrays/examples/ArrayFamilies.java), prefix2D/rectangleSum, and [dedicated matrix lesson](../../01-arrays/09-matrices/README.md). [ArrayFamiliesChecks.java](../../01-arrays/tests/ArrayFamiliesChecks.java) independently scans generated rectangle cells. The root validator compiles/runs shared sources; this chapter's own DifferenceUpdates.Grid tests the related inverse-update construction.

## F — Normal and boundary dry runs

Normal matrix[[1,2],[3,4]] gives P=[[0,0,0],[0,1,3],[0,4,10]]. Whole rectangle gives10. Bottom-right[1,2)×[1,2) gives10−3−4+1=4. Tricky matrix[[−2,3],[5,−1]] gives P=[[0,0,0],[0,−2,1],[0,3,5]]; last column[0,2)×[1,2) gives5−0−3+0=2. Empty-height or empty-width rectangle cancels to0. Ragged input and invalid endpoints reject under the canonical contract.

## G — Approaches

Direct each rectangle scan O(area) is simple for few queries. Per-row prefixes reduce each query to O(height). Full2D prefix gives O(1) word queries with O(rows*cols) preprocessing/storage. Rectangle updates are the [difference-grid](../03-difference-updates/README.md) problem; dynamic interleaved rectangle queries need structures such as2D Fenwick variants.

## H — Complexity

O(rows*cols) preprocessing/storage, O(1) checked long operations per query. This word model requires representable index/arithmetic intermediates; no arbitrary-precision constant-time claim. Output is scalar. The shared zero-row representation has no observable column cells; validation and boundary behavior are documented by its source/tests.

## I — Recognition

Many static rectangular sums suggest2D prefix. A one-dimensional flattening does not make an arbitrary rectangle contiguous unless rows/coordinates are accounted for. Both dimensions contribute query boundaries.

## J — Common mistakes

Do not mix inclusive source indices with prefix boundaries, miss the plus-overlap term, assume ragged rows form a rectangle, or confuse static range sums with rectangle updates. Large matrices can require checked overflow even when typical judge int matrices fit.

## K — Practice

[304. Range Sum Query 2D - Immutable](https://leetcode.com/problems/range-sum-query-2d-immutable/) (reported Medium), [1314. Matrix Block Sum](https://leetcode.com/problems/matrix-block-sum/) (Medium), [1292. Maximum Side Length of a Square with Sum Less than or Equal to Threshold](https://leetcode.com/problems/maximum-side-length-of-a-square-with-sum-less-than-or-equal-to-threshold/) (Medium). Official metadata/access unverified. Must Do304, Recommended1314/1292;35/35/45 minutes; Not Started.1292's side-length monotonicity needs nonnegative cells.

## L — Worked task

For local304-style matrix[[1,2],[3,4]], inclusive sumRegion(1,1,1,1) converts to rows[1,2),cols[1,2) and returns4. [NumMatrix adapter](../../01-arrays/leetcode-solutions/304/NumMatrix.java) supplies the conventional class/interface and checked int narrowing; a missing plus-overlap would return3 instead.

## M — Exercises

1. Draw the four terms and test every rectangle of small signed matrices by direct cell summation.
2. Translate inclusive endpoints, then test empty rectangles and ragged rejection; distinguish prefix sums from difference updates. [Answers](../SOLUTIONS.md).

## N — Interview checks

Why zero border? Avoids special top/left cases. Why four terms? Two dimensions of inclusion/exclusion. Can negative cells work? Yes for sums; they may invalidate a separate size-threshold binary-search predicate. Why no cheap updates? Changing one source cell changes many stored prefixes.

## O — Revision and references

Reproduce the recurrence and query from regions, not memorized signs. Full source/normal-edge tables and references are in [matrix instruction](../../01-arrays/09-matrices/README.md); [research limits](../../REFERENCES.md).

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Solutions](../SOLUTIONS.md) · [Handbook](../../README.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [1314. Matrix Block Sum](https://leetcode.com/problems/matrix-block-sum/) | Medium | Array, Matrix, Prefix Sum | Recommended | 40 min | [Three prompts](../../PRACTICE_HINTS.md#1314) | Not Started |
| [1292. Maximum Side Length of a Square with Sum Less than or Equal to Threshold](https://leetcode.com/problems/maximum-side-length-of-a-square-with-sum-less-than-or-equal-to-threshold/) | Medium | Array, Binary Search, Matrix, Prefix Sum | Recommended | 40 min | [Three prompts](../../PRACTICE_HINTS.md#1292) | Not Started |
| [238. Product of Array Except Self](https://leetcode.com/problems/product-of-array-except-self/) | Medium | Array, Prefix Sum | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#238) | Not Started |

[Previous lesson](../03-difference-updates/README.md) · [Next lesson](../05-search-hashing/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
