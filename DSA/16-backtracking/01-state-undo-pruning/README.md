# Search states, choose/explore/unchoose and safe pruning

## A — Purpose and contract

Backtracking walks a decision tree whose nodes are partial answers. A state-space tree may contain different histories leading to equivalent future work; ordinary backtracking does not automatically merge those states. Distinguish enumeration (all answers), decision (one witness), counting, and optimization (a proven best answer). Their stopping rules differ.

All chapter APIs require non-null inputs. Explicit shape/domain validation rejects invalid values. Limits are immutable and reusable; counters belong to each search. Exhaustion throws instead of silently returning partial answers.

## B — Invariant and correctness

At entry, the current path describes exactly the choices made by ancestor frames. Choosing changes local state; exploring considers all legal continuations; unchoosing restores the entry state before a sibling runs. Copy a completed answer before undoing its mutable buffer. A `finally` block restores state even when a configured limit throws.

Completeness follows by induction: every valid answer has a legal first choice and then a valid suffix represented by the corresponding child. Soundness follows from testing constraints before extending and checking the terminal condition. A prune is correct only if no valid required answer can remain below that node.

## C — State model

```text
subsets of positional [a,b], exclude first
                  [] at 0
          exclude /       \ include a
             [] at 1      [a] at 1
          /       \      /       \
         []       [b]   [a]     [a,b]
```
The path is a working buffer; each leaf stores a snapshot. Tree nodes are recursive calls, not necessarily allocated Java objects.

## D — Algorithm steps

1. Define the state, next choices and terminal condition.
2. Check feasibility before recursion where possible.
3. Choose, recurse inside `try`, undo in `finally`.
4. Emit immutable snapshots or return a separate witness.
5. Add ordering and admissible bounds only after the exhaustive version is understood.
6. Compare against a structurally different small-input oracle.

## E — Executable Java

[BacktrackingGenerators.java](../examples/BacktrackingGenerators.java) implements the shared `Limits`/`Guard`. Compile all three example files together because grid and graph examples use this helper:

```bash
javac --release 17 -d /tmp/backtracking DSA/16-backtracking/examples/*.java
java -cp /tmp/backtracking BacktrackingGenerators
```
`visited` counts recursive entries; `depth` bounds the algorithm's stated depth; `results` counts emitted answers/witnesses. `standard()` uses 1,000,000 entries, 100,000 results and depth 128. These are educational resource caps, not judge constraints.

## F — Two matched dry runs

Normal: positional subsets `[1,2]` enter depths 0→1→2 and emit `[]`; choose 2 emits `[2]`; undo 2, return, choose 1; emit `[1]`, then `[1,2]`. The final local path is empty and input unchanged.

Boundary: with `results=1`, the first empty subset can be stored internally, but the second emission throws. The method returns no list. With `visited=1`, the root succeeds and the next recursive entry throws. Restoring state still runs while the exception unwinds.

## G — Baseline and improvements

Brute force constructs every candidate and validates only complete answers. Backtracking rejects invalid prefixes earlier. Memoization is useful only when the state key determines the entire remaining problem and cached values match the task: caching a boolean cannot enumerate all witnesses. Variable ordering and choice ordering change exploration order; pruning changes which subtrees are visited and needs a proof.

## H — Complexity

If a search visits V states, does at most W work per state and emits total output length L, a useful accounting is O(VW+L), plus preprocessing. Binary depth-n trees have O(2^n) nodes; permutation trees have O(n!) leaves. Depth bounds recursive frames, not total visits. Guards do not meter sorting, DP preprocessing, object bytes or wall time. Large custom limits can still exhaust JVM stack or heap.

## I — Recognition

Use backtracking when an answer is built through discrete choices and invalid prefixes can be recognized. Use BFS for shortest unweighted paths; finding the first DFS route does not prove minimum length. Use branch and bound for exact optimization only with a valid bound and complete remaining search.

## J — Failures and edge cases

Do not retain the mutable path directly, forget undo on early success/exception, use a global visited set for path-local constraints, or treat the first feasible answer as optimal. Count-only N-Queens deliberately does not use a materialized-result cap. A limit exception means the computation is unfinished, not unsatisfiable.

## K — Practice

Start with local subsets, then LC78/90, permutations46/47, combinations77. Problem metadata is secondary and unverified; learner status remains Not Started. See each specific lesson for its practice variant.

## L — Worked reasoning

Why can positive-sum search stop when the next sorted value exceeds the remaining target? Every later value is at least as large and all values are positive, so no later choice can fit. Why can a duplicate be skipped only at the same depth? Equal choices there create the same remaining value problem; equal occurrences at deeper positions may be needed together.

## M — Exercises

1. Specify what must be undone for a path, used array and Sudoku masks.
2. Design a test that distinguishes a configured limit from a genuine empty answer.
3. Explain when memoizing by depth alone is unsound. [Answers](../SOLUTIONS.md#1-state-and-resources).

## N — Interview questions

What proves termination? A decreasing remaining length/target or increasing number of assigned objects with a finite bound. What proves safe pruning? A contradiction with necessary constraints, or an admissible optimization bound. Why use `finally`? All exits must preserve sibling state.

## O — Revision and references

Original explanations, proofs and local implementations. [Reference receipts](../../research/source-checks.json) record actual retrievals; the Java collection contracts used by the code are shared references. No online acceptance or official LeetCode metadata verification is claimed. Review the state tuple, terminal predicate, restore operation and resource semantics before optimizing.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [22. Generate Parentheses](https://leetcode.com/problems/generate-parentheses/) | Medium | String, Dynamic Programming, Backtracking, Parentheses | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#22) | Not Started |
| [46. Permutations](https://leetcode.com/problems/permutations/) | Medium | Array, Backtracking | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#46) | Not Started |
| [78. Subsets](https://leetcode.com/problems/subsets/) | Medium | Bit Manipulation, Array, Backtracking | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#78) | Not Started |

[Previous lesson](../../15-heaps/06-scheduling-greedy-lazy/README.md) · [Next lesson](../02-subsets-permutations/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
