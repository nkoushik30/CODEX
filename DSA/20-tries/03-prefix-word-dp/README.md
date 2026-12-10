# Valid-prefix words, common prefixes and trie-assisted word DP

## A — Purpose and contract

longestWithAllPrefixes chooses a stored word whose every nonempty prefix is a stored word, longest first then code-point lexical order. No candidate returns empty string. longestCommonPrefix covers all stored occurrences; empty dictionary returns empty and a stored empty word forces empty. wordBreak returns one segmentation into nonempty stored words, or absence; empty text returns one empty segmentation.

## B — State and correctness

Valid-prefix traversal descends only through terminal children; every reached path therefore satisfies the prefix condition, while every valid word remains reachable. Ordered DFS and strict length improvements pick the earliest lexical tie.

Common-prefix traversal continues while there is exactly one child and no word ends at the current node; a branch or terminal proves no longer prefix is common to all words.

WordBreak reachable[i] means prefix0..i can be segmented. From each reachable start, traverse dictionary edges forward and mark every terminal endpoint. Increasing text endpoints give a DAG; parent endpoints reconstruct a complete segmentation. Ignore root’s empty terminal so no zero-length cycle is introduced.

## C — State diagram

```text
a,ap,app,appl,apple,apply →longest valid apple
leet|code covers leetcode
flower/flow/flight →common prefix fl
```

## D — Algorithm steps

Use the same map trie, explicit lexical stack for valid-prefix selection, single-chain scan for common prefix, and prefix reachability/parent DP for word break. Build code-point-to-original-char offsets so reconstructed String substrings retain original scalar boundaries.

## E — Executable Java

[MapTrie.java](../examples/MapTrie.java), methods longestWithAllPrefixes/longestCommonPrefix/wordBreak. The DP and dictionary engine are complete source, with manually worked traces.

## F — Normal and boundary dry runs

Valid-prefix normal a/ap/app/appl/apple/apply selectsapple at length5 beforeapply. Boundary removeap and neitherapple norapply remains valid, even though both complete words are stored. Common-prefix normal flower/flow/flight givesfl; empty word among them givesempty.

WordBreak normal dictionaryleet/code reaches0→4→8 and reconstructs[leet,code]. Boundary empty text returns[],even with no words; textx with empty dictionary is absent. Empty dictionary word is ignored for progress, so it cannot cause an infinite segmentation.

## G — Approaches

Checking every prefix independently repeats root walks; trie traversal shares them. A baseline word-break DP tries every dictionary word at every reachable position; trie edges stop a failed prefix early. This feasibility/witness method is not Word Break II’s enumeration of all segmentations, whose output can be exponential.

## H — Complexity

Prefix-valid/common traversal visits relevant nodes plus strings constructed. Word break worst-caseO(N·Lmax) map transitions andO(N) reach/parent/offset state beyond dictionary, with code-point N; without a useful maximum-length bound, O(N²). Hash transitions are expected. Witness output O(N). No recursive core frames.

## I — Recognition

Combine a prefix data structure with a DP over covered text positions when many candidate words share initial symbols. For longest-valid-prefix words, terminal markers—not mere edges—are the feasibility condition.

## J — Mistakes and failures

Do not consider a stored whole word valid if an intermediate prefix is absent, confuse common prefix with common substring, allow empty-word transitions, or claim one witness represents all valid segmentations.

## K — Practice

LC139 Word Break (Medium),1268 suggestions(Medium) and local valid-prefix task;40/40minutes.140 is a related enumeration extension, not silently implemented by the one-witness method. Metadata unverified.

## L — Worked reasoning

Attext start0, l/e/e/t reaches terminalleet and recordsparent4=0. At start4,c/o/d/e recordsparent8=4. Reconstruct backward from8, then reverse, rather than print parent endpoints as text.

## M — Exercises

3. Trace missingap, common-prefix stopping and leetcode parents. [Answers](../SOLUTIONS.md#3-prefix-dp).

## N — Interview checks

Why prefix edges are insufficient for valid words? Prefix existence and terminal membership differ. Can a successful segmentation contain a zero-length word? This API deliberately excludes it.

## O — Revision and references

Original implementations/proofs and manually derived traces. Further execution/testing was explicitly waived on2026-12-10. [Historical research receipts](../../research/source-checks.json) are not a claim of new source/online verification. See [validation policy](../../VALIDATION_REPORT.md); all learner practice statuses remain Not Started.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [139. Word Break](https://leetcode.com/problems/word-break/) | Medium | Trie, Memoization, Array, Hash Table, String, Dynamic Programming, Brute-Force Search | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#139) | Not Started |
| [208. Implement Trie (Prefix Tree)](https://leetcode.com/problems/implement-trie-prefix-tree/) | Medium | Design, Trie, Hash Table, String | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#208) | Not Started |
| [211. Design Add and Search Words Data Structure](https://leetcode.com/problems/design-add-and-search-words-data-structure/) | Medium | Depth-First Search, Design, Trie, String | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#211) | Not Started |

[Previous lesson](../02-map-dictionary-memory/README.md) · [Next lesson](../04-board-backtracking/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
