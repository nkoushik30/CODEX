# Sudoku as a constraint satisfaction problem with MRV

## A — Purpose and contract

A constraint satisfaction problem assigns values from domains to variables while respecting relations. Here each empty Sudoku cell is a variable, digits1..9 its domain, and row/column/3×3-box uniqueness its constraints. `sudoku` requires a9×9 char board of dots/digits. Invalid givens are rejected before edits. True keeps a solved board; false or configured-limit exceptions restore the exact original board. It returns the first solution, not uniqueness information.

## B — Invariant and correctness

Masks record precisely the digits currently placed. Available bits are `~(row|column|box)&511`. Minimum remaining values (MRV) selects the unassigned cell with the fewest legal digits. A zero domain proves contradiction immediately. The scan must inspect all remaining cells even after finding a singleton, because another cell may already have zero choices.

Trying every available digit for the selected variable is complete regardless of variable order. Setting all three masks and the board preserves consistency. A `solved` flag commits successful assignments; otherwise `finally` clears the cell and masks. Swapped empty-cell positions are restored on every exit.

## C — State model

```text
cell (r,c) → rowMask[r], columnMask[c], boxMask[3*(r/3)+c/3]
allowed = 9-bit complement of their union
MRV chooses a cell; low set bit tries smallest digit first
```

## D — Algorithm steps

Validate all givens and build masks/empty positions. At each recursion scan remaining empty positions, reject any zero domain, and choose the earliest minimum in current position order. Swap it to the frontier. Try low set bits, recurse, return immediately on success. On failure/exception undo edits; always restore the position swap.

## E — Executable Java

[GridConstraints.java](../examples/GridConstraints.java) public and recursive `sudoku`; [tests](../tests/GridConstraintChecks.java) include an independent row-major solver,100 partially erased solved boards, a valid-but-unsatisfiable puzzle and exact rollback checks. Shared limits guard recursive entries and emitted witness.

## F — Two matched dry runs

Normal puzzle (dots are empty):

```text
53..7....
6..195...
.98....6.
8...6...3
4..8.3..1
7...2...6
.6....28.
...419..5
....8..79
```
Instrumented execution selects zero-based(4,4)=5, then(4,1)=2, then(4,7)=9. The completed rows are534678912 /672195348 /198342567 /859761423 /426853791 /713924856 /961537284 /287419635 /345286179.

Boundary: that solved board has zero empty variables, enters the terminal state, returns true and stays identical. For an unsatisfiable trace, set the original puzzle's(0,2) to1: initial givens do not conflict, but search returns false and every original dot/given is restored. With a one-entry visited cap the unfinished original puzzle throws and also restores exactly.

## G — Baseline and improvements

Row-major DFS is a simple baseline and independent oracle. MRV chooses the most constrained variable to expose contradictions earlier. Bit masks accelerate constraint checks. Forward checking maintains neighbor domains incrementally; it may reduce rescans but needs a reversible update trail. Neither MRV nor masks make worst-case constraint search polynomial.

## H — Complexity

With B blanks, a coarse bound is O(B·9^B) because each node rescans up to B cells and branches at most9. Sudoku here has a fixed9×9 board; this bound describes search growth in B, not a generalized arbitrary-box implementation. Masks/empty positions and recursion use O(B+81) auxiliary storage. No solution list is retained.

## I — Recognition

MRV applies when several unassigned variables have different remaining domain sizes. Constraint propagation deduces forced/rejected values; backtracking explores alternatives. A singleton is useful but does not by itself prove that other domains remain nonempty.

## J — Failures and edge cases

Conflicting givens are malformed input, while a consistent yet impossible puzzle returns false. Do not erase givens, return a partly solved board on false, or treat a search limit as unsatisfiable. Solving one completion does not establish exactly one completion. Recursion safety still depends on the actual JVM and resource settings.

## K — Practice

LC37 Sudoku Solver, reported Hard,60 minutes; Not Started and official metadata unverified. The judge's void wrapper expects a solvable puzzle; it throws if the core reports unsatisfiable, preserving the core's restoration behavior.

## L — Worked reasoning

Why does rollback need `solved`? An unconditional clear in finally would erase a successful solution while returning true. Why restore the empty-position swap on success? It is temporary ordering metadata, not part of the returned board. Both aspects are separately observable in code review.

## M — Exercises

1. Describe a zero-domain contradiction without duplicate givens.
2. Add a two-solution detector conceptually, preserving input on every return.
3. Explain why stopping MRV at the first singleton is a weaker prune. [Answers](../SOLUTIONS.md#5-sudoku).

## N — Interview questions

Is MRV a correctness requirement? No, any unassigned variable works if all its legal values are explored; it is an ordering heuristic. Is the zero-domain prune sound? Yes, that variable cannot be assigned under the current prefix.

## O — Revision and references

Original explanations, proofs and local implementations. [Reference receipts](../../research/source-checks.json) record actual retrievals; the Java collection contracts used by the code are shared references. No online acceptance or official LeetCode metadata verification is claimed. The first three cell choices above were captured by instrumenting the local implementation; they are not a promised trace for a different MRV tie rule.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [37. Sudoku Solver](https://leetcode.com/problems/sudoku-solver/) | Hard | Array, Hash Table, Backtracking, Matrix, Algorithm X, Dancing Links | Must Do | 65 min | [Three prompts](../../PRACTICE_HINTS.md#37) | Not Started |
| [22. Generate Parentheses](https://leetcode.com/problems/generate-parentheses/) | Medium | String, Dynamic Programming, Backtracking, Parentheses | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#22) | Not Started |
| [46. Permutations](https://leetcode.com/problems/permutations/) | Medium | Array, Backtracking | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#46) | Not Started |

[Previous lesson](../04-n-queens/README.md) · [Next lesson](../06-maze-word-search/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
