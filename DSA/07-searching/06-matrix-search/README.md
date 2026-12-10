# Matrix search contracts: global order versus row/column order

## A — Purpose and contract

A matrix is not automatically one sorted array. Global row-major order requires each row sorted and each row's first value after the previous row's last; flattening then supports binary search. Row-and-column order only requires each row/column nondecreasing and supports staircase elimination. Both use trusted order and validate rectangular shape in the shared canonical methods. Input is unchanged; empty shapes returnfalse.

## B — Invariant and correctness

For row-major binary, index mid maps to row=mid/columns,col=mid%columns. The global order makes value comparisons eliminate a whole flattened prefix/suffix exactly like1D lower bounds. For staircase from top-right, if value>target discard its column because all values below are≥it; if value<target discard its row because all values to its left are≤it. Each discarded region is impossible and one dimension decreases. These proofs require different order promises.

## C — Model

```text
row/column only: [1,4]
                 [2,5]   flatten1,4,2,5 is NOT sorted
search3 via top-right:4>3 -> left1<3 -> down2<3 -> out
```

## D — Steps

Choose the ordering contract before algorithm. Row-major search uses long flattened bounds to avoid rows*columns int overflow and converts indices only after division/modulo. Staircase uses row0/last-column and moves left/down. Do not infer global row order from row/column monotonicity.

## E — Complete Java

Canonical [ArrayFamilies.java](../../01-arrays/examples/ArrayFamilies.java): searchRowMajor and searchRowsAndColumns. [Dedicated matrix A–O instruction](../../01-arrays/09-matrices/README.md), [independent matrix checks](../../01-arrays/tests/ArrayFamiliesChecks.java), [adapters74/240](../../01-arrays/leetcode-solutions/README.md). The root verifier compiles/runs the shared sources; no new inconsistent copy is required.

## F — Normal and boundary dry runs

Row-major normal[[1,3,5],[7,9,11]],target9: flattened interval[0,6),mid3 value7<9→low4;mid5 value11≥9→high5;mid4 value9≥9→high4; equality at4 givestrue. Boundary empty matrix/zero columns returnsfalse before division; a missing target8 reaches insertion4/value9 and returnsfalse.

Staircase normal[[1,4],[2,5]],target2: top-right4>2→left1;1<2→down2,found. Tricky target3:4>3→left1<3→down2<3→past last row,false. Flattening would violate its sortedness premise on this same valid row/column matrix. Ragged/null rows reject under shape validation.

## G — Approaches

Brute scan O(rows*cols) needs no order. Binary-search each row O(rows log cols) works when only rows sorted. Global flatten gives logarithmic comparisons under stronger order; staircase O(rows+cols) uses row/column order. Validate which promise is actually supplied rather than selecting a faster-looking bound.

## H — Complexity

Canonical rectangularity validation costs O(rows) before search. Thus total row-major O(rows+log(rows*cols+1)) time/O(1) workspace, staircase O(rows+cols), and neither claims shape validation is free. Matrix access is O(1). Long flattened count fits for int-indexed dimensions, while memory allocation is the caller's responsibility.

## I — Recognition

“First element of each row greater than last of previous” implies flattenable order. “Rows and columns sorted” implies staircase but can overlap row ranges. Only “each row sorted” permits row-wise binary without column elimination.

## J — Common mistakes

Do not multiply dimensions in int, divide by zero columns, call a ragged array rectangular, skip the final equality check, or flatten a row/column-only matrix. Precondition validation and comparison complexity must both be reported.

## K — Practice

[74. Search a 2D Matrix](https://leetcode.com/problems/search-a-2d-matrix/) (reported Medium), [240. Search a 2D Matrix II](https://leetcode.com/problems/search-a-2d-matrix-ii/) (Medium). Official metadata/access unverified. Must Do both;30/35 minutes; Not Started. Their names do not imply identical sorting contracts.

## L — Worked task

Local240 matrix[[1,4],[2,5]],target2 is valid despite4>2 across the row boundary. Staircase finds2 after discarding column1 then row0. A row-major binary method on flatten1,4,2,5 has no valid elimination proof and may miss it. This counterexample distinguishes74 from240 concretely.

## M — Exercises

1. Compare both canonical searches with brute cells on matrices satisfying their own promises, including empty/ragged cases.
2. Produce a valid row/column matrix that cannot be flattened and explain each staircase movement. [Answers](../SOLUTIONS.md).

## N — Interview checks

Why long count? Dimension product can exceed int. Why shape-validation cost? The source checks every row. Why staircase sound? A corner comparison bounds a whole row or column. Are equal values allowed? Nondecreasing order permits duplicates.

## O — Revision and references

Read the exact order promise and draw the eliminated region. Full canonical source/traces/references are in [matrix lessons](../../01-arrays/09-matrices/README.md); [research limits](../../REFERENCES.md).

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Solutions](../SOLUTIONS.md) · [Handbook](../../README.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [704. Binary Search](https://leetcode.com/problems/binary-search/) | Easy | Array, Binary Search | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#704) | Not Started |
| [33. Search in Rotated Sorted Array](https://leetcode.com/problems/search-in-rotated-sorted-array/) | Medium | Array, Binary Search | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#33) | Not Started |
| [153. Find Minimum in Rotated Sorted Array](https://leetcode.com/problems/find-minimum-in-rotated-sorted-array/) | Medium | Array, Binary Search | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#153) | Not Started |

[Previous lesson](../05-sqrt-exponential/README.md) · [Next lesson](../../08-sorting/01-elementary-shell/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
