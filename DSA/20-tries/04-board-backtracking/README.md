# Word Search II: shared prefix pruning with path-local visits

## A — Purpose and contract

TrieBoardSearch accepts a rectangular lowercase ASCII board and nonempty lowercase dictionary words. It finds each distinct word once using four-neighbor paths without cell reuse. Board remains unchanged; the local trie is discarded after each call. Duplicate dictionary entries collapse. Explicit positive visit/nonnegative result budgets throw rather than return partial lists.

## B — State and correctness

Each stack frame holds a board position and the trie node for the path’s exact character prefix. A missing child proves no dictionary word extends that path. Path-local used prevents revisits; unmarking on pop lets other paths reuse the cell. Reaching a terminal emits that word; clearing only its local terminal avoids duplicate outputs without deleting longer-word branches. Every valid dictionary path has all its prefixes in the trie, so pruning removes no valid word.

## C — State diagram

```text
o a a n
e t a e     oath: (0,0)→(0,1)→(1,1)→(2,1)
i h k r     eat: (1,3)→(1,2)→(1,1)
i f l v
```

## D — Algorithm steps

Validate all board/dictionary symbols, build a local26-child trie, try every matching start and explore D/L/R/U with explicit frames. Count each frame entry, check output budget before emission, and unmark used on normal pops. Resource exceptions return no partial result; all mutable search state is local and source board is readonly.

## E — Executable Java

[TrieBoardSearch.java](../examples/TrieBoardSearch.java). This is newly generated, unexecuted source; it uses an explicit stack rather than input-depth JVM recursion.

## F — Normal and boundary dry runs

Normal displayed board withoath/pea/eat/rain finds oath/eat (their output order follows traversal). Pea/rain have no legal path. Boundary one-cella and words a/a returnsa once; aa cannot reuse the cell. Empty board returns[]. Empty dictionary word/invalid alphabet rejects. A zero result budget throws when a first actual word is found.

## G — Approaches

Separate DFS per word repeats many shared prefixes; trie pruning shares that prefix filter. It does not remove worst-case exponential simple-path exploration. Aho–Corasick scans a linear text, so it cannot replace board/path-state search without a different model.

## H — Complexity

Dictionary build O(total word units). For N cells and maximum relevant lengthL, coarseO(N·4^min(L,N)+output) search, O(N+trieSize) input-independent workspace plus path stack≤N. Terminal clearing avoids duplicate emissions but this version does not fully prune exhausted trie branches. Budget limits are explicit, not a runtime benchmark.

## I — Recognition

Grid backtracking plus a set of prefix-related targets suggests a trie. Permanent global visited is suitable for connectivity but wrong for a path-reuse restriction that resets between candidates.

## J — Mistakes and failures

Do not overwrite board cells with a sentinel that may collide with valid input, keep marks across unrelated paths, delete an entire prefix when one word is found, return duplicate dictionary words or label a resource interruption “no words.”

## K — Practice

LC212 Word Search II, reported Hard,60minutes; Not Started, official metadata/access unknown. Generic method and standalone practice wrapper preserve the readonly board contract.

## L — Worked reasoning

Oath ends at h but its earlier prefix oat may also be a word; emitting oat must not prevent following h. Clearing node.word only changes duplicate reporting, not child transitions.

## M — Exercises

4. Trace both paths and a failed aa singleton. [Answers](../SOLUTIONS.md#4-board-words).

## N — Interview checks

Why used is path-local? A cell can belong to different candidate paths. Why no partial list on a budget error? The all-words contract has not been fulfilled.

## O — Revision and references

Original implementations/proofs and manually derived traces. Further execution/testing was explicitly waived on2026-12-10. [Historical research receipts](../../research/source-checks.json) are not a claim of new source/online verification. See [validation policy](../../VALIDATION_REPORT.md); all learner practice statuses remain Not Started.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [212. Word Search II](https://leetcode.com/problems/word-search-ii/) | Hard | Trie, Array, String, Backtracking, Matrix | Must Do | 65 min | [Three prompts](../../PRACTICE_HINTS.md#212) | Not Started |
| [208. Implement Trie (Prefix Tree)](https://leetcode.com/problems/implement-trie-prefix-tree/) | Medium | Design, Trie, Hash Table, String | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#208) | Not Started |
| [211. Design Add and Search Words Data Structure](https://leetcode.com/problems/design-add-and-search-words-data-structure/) | Medium | Depth-First Search, Design, Trie, String | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#211) | Not Started |

[Previous lesson](../03-prefix-word-dp/README.md) · [Next lesson](../05-binary-xor-ranges/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
