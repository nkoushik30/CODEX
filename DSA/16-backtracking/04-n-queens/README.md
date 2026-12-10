# N-Queens placement and count-only search

## A — Purpose and contract

Place one queen per row of an n×n board so no two share a column or diagonal. `queens` returns all boards; `countQueens` returns a checked long count without materializing boards. n must be nonnegative. n0 has one empty placement. Both use visited/depth limits; count-only deliberately ignores the materialized-result cap.

## B — Invariant and correctness

At row r, rows0..r-1 have exactly one mutually nonattacking queen. Column c, diagonal r-c+n-1 and diagonal r+c identify the three forbidden sets. A free triple makes adding the queen safe. Every placement has exactly one row-by-row column sequence; trying all free columns is complete and duplicate-free. Restore the three flags after each branch.

## C — State model

```text
n4 solution positions [1,3,0,2]
.Q..
...Q
Q...
..Q.
columns = {1,3,0,2}, all diagonal indices distinct
```

## D — Algorithm steps

Check n and depth, compute 2n-1 in checked long arithmetic before converting to an array length. At each row scan columns in ascending order and test three flags. On completion construct rows only for enumeration; count-only returns1. Sum child counts with Math.addExact.

## E — Executable Java

[GridConstraints.java](../examples/GridConstraints.java) methods `queens` and `countQueens`; [GridConstraintChecks](../tests/GridConstraintChecks.java) compares every permutation of columns through n8 against pairwise diagonal validation. [51/52 adapters](../leetcode-solutions/README.md) separate boards from counts.

## F — Two matched dry runs

Normal n4: row0 column0 eventually exhausts; row0 column1→row1 column3→row2 column0→row3 column2 emits the displayed board. The next solution has positions `[2,0,3,1]`; total2. Count-only returns2 with no board allocations.

Boundary n0 immediately reaches row==n, emits an empty board and returns count1. n2 has no placement: row0 c0 forbids both row1 columns, and row0 c1 does likewise; both variants return empty/0. Count-only n4 with results0 still returns2; materializing n4 with results0 throws on first solution.

## G — Baseline and improvements

A brute n^n row-assignment search validates whole boards afterward. Restricting columns gives an n! permutation baseline. Column/diagonal flags reject invalid prefixes in constant time. Bit sets can further reduce constants for bounded n, but their shift-width/sign conventions need separate proof.

## H — Complexity

O(n·n!+S·n²) is a safe bound for this column-scanning enumeration, where S is the number of solutions. The factorial bound comes from distinct-column prefixes; pruning usually reduces work. Count-only omits S·n² output work. Both use O(n) masks/frames; enumeration additionally stores Θ(Sn²) characters. Long count overflow throws rather than wraps. Large arrays/stack may fail before mathematical limits.

## I — Recognition

Use one variable per row because the problem requires one queen per row. This removes row conflicts structurally and leaves column/diagonal constraints. More general placement tasks may need a different variable model.

## J — Failures and edge cases

Wrong diagonal offsets can create negative indices or collisions. Do not forget to clear masks after the first board. Symmetry reduction can halve work but requires handling the center column for odd n and preserving all requested boards; this implementation enumerates directly.

## K — Practice

LC51 N-Queens and52 N-Queens II, reported Hard. Allow45–60 minutes each; Not Started, official metadata unverified. Count variant must avoid storing all boards.

## L — Worked reasoning

For n4 placement `[1,3,0,2]`, down indices are2,1,5,4 and up indices1,4,2,5; all distinct. The arrays contain2n-1=7 entries, indices0..6. Checking only different columns would incorrectly accept diagonal attacks.

## M — Exercises

1. Explain the n0 convention.
2. Show why row0 c0 cannot extend to a n2 solution.
3. Compare output allocation of51 and52. [Answers](../SOLUTIONS.md#4-queens).

## N — Interview questions

Why factorial rather than polynomial worst case? Pruning does not remove the exponential family of possible partial placements in a general bound. Can the count result exceed int? Yes; the core uses checked long and judge52 checks its int conversion.

## O — Revision and references

Original explanations, proofs and local implementations. [Reference receipts](../../research/source-checks.json) record actual retrievals; the Java collection contracts used by the code are shared references. No online acceptance or official LeetCode metadata verification is claimed. Use the permutation oracle as independent evidence rather than comparing two copies of the mask algorithm.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [51. N-Queens](https://leetcode.com/problems/n-queens/) | Hard | Array, Backtracking, Algorithm X | Must Do | 65 min | [Three prompts](../../PRACTICE_HINTS.md#51) | Not Started |
| [52. N-Queens II](https://leetcode.com/problems/n-queens-ii/) | Hard | Backtracking, Algorithm X | Advanced | 65 min | [Three prompts](../../PRACTICE_HINTS.md#52) | Not Started |
| [22. Generate Parentheses](https://leetcode.com/problems/generate-parentheses/) | Medium | String, Dynamic Programming, Backtracking, Parentheses | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#22) | Not Started |

[Previous lesson](../03-combinations-sums/README.md) · [Next lesson](../05-sudoku-csp/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
