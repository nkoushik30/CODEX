# Aho–Corasick failure transitions and suffix outputs

## A — Purpose and contract

AhoCorasick compiles nonempty lowercase ASCII patterns into an immutable automaton, preserving duplicate pattern IDs. search scans lowercase text and returns all overlapping(patternId,from,toExclusive) matches. Empty dictionary/text is supported, empty patterns reject. A nonnegative match limit throws on further output instead of silently truncating.

## B — State and correctness

A trie state describes the longest processed-text suffix that is also a pattern prefix. Failure links point to the longest proper such suffix; BFS computes them after their shorter dependencies. A missing transition reuses the failure-state transition, making each text unit one automaton step. Direct outputs identify patterns ending at the state; output links follow failure ancestors with actual terminals, so every suffix pattern ending here is reported. No valid match is skipped, and pattern IDs distinguish duplicates.

## C — State diagram

```text
patterns he(0),she(1),hers(2),his(3)
text ushers
she [1,4),he [2,4),hers [2,6)
state she has suffix/output link to he
```

## D — Algorithm steps

Build26-way trie states, assign terminal IDs, initialize root fallbacks, BFS failures and terminal-output links, fill every missing transition. Search advances state per unit and follows output links for emissions. Keep per-call results local; compiled transitions are not modified by a search.

## E — Executable Java

[AhoCorasick.java](../examples/AhoCorasick.java). This stores suffix output LINKS rather than copying every failure ancestor’s output list into each state. New execution/testing is skipped.

## F — Normal and boundary dry runs

Normal ushers emits she/ he at end4 and hers at end6, with the shown half-open coordinates; his is absent. Boundary patterns a/a and textaa produce four ID-specific matches (two at each position). Empty dictionary produces none; empty pattern rejects; a zero match limit throws only if a real match needs emission.

## G — Approaches

Scan each pattern separately or use a fresh trie walk at each text start as slower baselines. Failure transitions share suffix work across all starts/patterns. KMP is a related single-pattern failure idea. This algorithm handles linear text; board simple-path matching remains trie backtracking, not this automaton alone.

## H — Complexity

With fixed alphabet26 and S trie states, constructionO(26S+totalPatternLength), storageO(26S+patternIDs). SearchO(textLength+matches), plus output storage. Terminal output-link hops are charged to reported terminal groups; avoiding copied output lists prevents suffix-heavy quadratic inherited-list storage. Exact constants depend on object/array layout.

## I — Recognition

Many fixed patterns against a long stream with overlapping suffixes suggest a failure automaton. Compile once, scan many texts. Specify whether duplicates/overlaps/empty patterns count before implementing outputs.

## J — Mistakes and failures

Do not reset to root after every mismatch, forget suffix outputs, copy output lists without accounting for their growth, suppress overlapping matches, treat duplicate IDs as one pattern unintentionally or allow empty patterns without defining every-boundary matches.

## K — Practice

Original multi-pattern log/keyword scanning exercises. Standard book Aho–Corasick material is further reading; no unrecorded source retrieval or invented exact LeetCode adapter is claimed.

## L — Worked reasoning

At the final e of she, state she reports its own pattern1, then its output link reports he0, both ending at4. Continuing r/s follows the suffix-compatible hers path and reports pattern2 at6; no rescanning prior text is needed.

## M — Exercises

8. Trace state/failure/output differences and duplicate-ID boundaries. [Answers](../SOLUTIONS.md#8-aho).

## N — Interview checks

Why BFS? Failure targets are shorter-prefix states whose transitions are already known. Why a separate output link? Failures may be nonterminal; jump between reporting states.

## O — Revision and references

Original implementations/proofs and manually derived traces. Further execution/testing was explicitly waived on2026-12-10. [Historical research receipts](../../research/source-checks.json) are not a claim of new source/online verification. See [validation policy](../../VALIDATION_REPORT.md); all learner practice statuses remain Not Started.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [208. Implement Trie (Prefix Tree)](https://leetcode.com/problems/implement-trie-prefix-tree/) | Medium | Design, Trie, Hash Table, String | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#208) | Not Started |
| [211. Design Add and Search Words Data Structure](https://leetcode.com/problems/design-add-and-search-words-data-structure/) | Medium | Depth-First Search, Design, Trie, String | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#211) | Not Started |
| [212. Word Search II](https://leetcode.com/problems/word-search-ii/) | Hard | Trie, Array, String, Backtracking, Matrix | Must Do | 65 min | [Three prompts](../../PRACTICE_HINTS.md#212) | Not Started |

[Previous lesson](../07-patricia-critbits/README.md) · [Next lesson](../../21-bit-manipulation/01-java-word-model/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
