# Simple maze routes and word search with path-local visits

## A — Purpose and contract

`mazePaths` enumerates all simple four-neighbor routes from top-left to bottom-right in a rectangular0/1 maze, where1 is open. Choices are D,L,R,U in that order. `wordExists` finds one four-neighbor spelling of a raw UTF-16 string without reusing a cell. Both leave input unchanged and use separate visited matrices. These are path search tasks; maze routes are not guaranteed shortest.

## B — Invariant and correctness

At each frame visited marks exactly the ancestor cells, and the path spells exactly the chosen moves/characters. Rejecting an already visited cell enforces simplicity while unmarking on return permits a different route to reuse it. All legal neighbor continuations are tried, establishing completeness. Maze emission at the destination snapshots the route. Word success after the final matched unit returns immediately, with ancestor marks restored by finally.

## C — State model

```text
maze        word board
1 1         A B
1 1         C D
routes DR,RD; ABD follows right,down
```
A global visited matrix that is never cleared would suppress valid routes reached through later prefixes.

## D — Algorithm steps

Validate rectangular shape (and binary maze contents). Reject blocked/missing maze endpoints. On entry mark the current nonterminal cell, iterate bounded unvisited matching/open neighbors, recurse, then unmark. Word search tries every matching start with the same per-call guard. Empty word is true even on an empty board; if the word has more units than cells it is impossible.

## E — Executable Java

[GridConstraints.java](../examples/GridConstraints.java) methods `mazePaths` and `wordExists`; [GridConstraintChecks](../tests/GridConstraintChecks.java) enumerates all512 binary3×3 mazes using an independent graph path oracle and compares random-board word queries against independently generated walk-word sets.

## F — Two matched dry runs

Maze normal open2×2: start(0,0),D→(1,0),R→goal emitsDR; unwind, thenR→(0,1),D→goal emitsRD. Boundary open1×1 emits the empty route `""`; blocked1×1 emits no route, not an empty-route answer.

Word normal board A B / C D, targetABD: matchA at(0,0), neighborB at(0,1), thenD at(1,1), returntrue and restore marks. Boundary board[A],targetAA returnsfalse because there are too few cells; empty target returns true. Board[NUL,#] matches the two-unit NUL+# query, because no character is repurposed as a visited sentinel.

## G — Baseline and improvements

A brute walk generator can produce paths first and check repeats afterward. Backtracking rejects repeats immediately. BFS would find a minimum-hop maze route but would not by itself enumerate all simple routes. Trie-based multiword search shares prefixes across many target words; that is a separate extension in the trie chapter.

## H — Complexity

For N cells, simple paths have depth≤N-1 moves and a coarse O(4^N·N) enumeration/output bound; visited storage and frames are O(N), output additional. Input validation costs O(N). For word length L>0, O(N·4^L+N+L) is a safe bound, with O(N+L) visited/frames; boundary rejection can be cheaper. Word branching after the first step is at most3 but the loose bound remains valid. UTF-16 length is the measured L.

## I — Recognition

“May revisit across different candidate paths, but not within one” requires path-local marks. “Visit each reachable cell once” in flood fill requires a different, global mark lifetime. Similar code shapes can have different invariants.

## J — Failures and edge cases

Do not mutate a board cell to a magic character unless the input domain excludes it and restoration is guaranteed. This implementation avoids that collision entirely. Do not conflate no routes with one empty route, accept diagonal moves, or reuse a cell for two target positions. A surrogate pair occupies two raw char units here.

## K — Practice

LC79 Word Search, reported Medium,40 minutes; Not Started, official metadata unverified. For the local maze task, implement both all-routes DFS and shortest-route BFS and compare their contracts before comparing outputs.

## L — Worked reasoning

Why not mark the terminal maze cell? The method emits and returns immediately, so no descendant can revisit it. Why is a failed start allowed to try a later start? Finally has removed all marks from the failed path, while the shared guard still counts total search effort.

## M — Exercises

1. Trace maze `[[1,0],[1,1]]`.
2. Give a board where the same cell participates in two different valid routes.
3. State how code-point matching would change the representation. [Answers](../SOLUTIONS.md#6-grid-search).

## N — Interview questions

Does DFS first success mean shortest? No. Can a cell be reused after backtracking? Yes, by a different prefix. Why share a guard across word-search starts? Limits apply to the whole request, not individually to each start.

## O — Revision and references

Original explanations, proofs and local implementations. [Reference receipts](../../research/source-checks.json) record actual retrievals; the Java collection contracts used by the code are shared references. No online acceptance or official LeetCode metadata verification is claimed. Input immutability and arbitrary char values are executable regression cases.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [79. Word Search](https://leetcode.com/problems/word-search/) | Medium | Depth-First Search, Array, String, Backtracking, Matrix | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#79) | Not Started |
| [22. Generate Parentheses](https://leetcode.com/problems/generate-parentheses/) | Medium | String, Dynamic Programming, Backtracking, Parentheses | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#22) | Not Started |
| [46. Permutations](https://leetcode.com/problems/permutations/) | Medium | Array, Backtracking | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#46) | Not Started |

[Previous lesson](../05-sudoku-csp/README.md) · [Next lesson](../07-string-constructions/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
