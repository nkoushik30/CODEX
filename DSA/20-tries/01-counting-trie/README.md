# Counting trie: exact words, prefixes and deletion

## A — Concept overview

A trie stores one character per edge along a root-to-node path. Common prefixes share nodes, so words `cat` and `cap` share `c→a` and then diverge. A prefix path is not necessarily a complete word: `ca` exists as a path after inserting `cat`, but `contains("ca")` must still be false unless `ca` itself was inserted.

This lesson treats the dictionary as a multiset: inserting `cat` twice creates two word occurrences, and `deleteOne` removes one. It supports the empty string at the root. The alphabet is exactly lowercase ASCII a–z; invalid strings are rejected before insertion mutates the structure. For arbitrary Unicode, an array of 26 children is wrong; use code-point-aware edges and a defined normalization policy.

Use a trie for prefix counts, dictionary lookup, autocomplete foundations and character-by-character pruning. For only exact-key lookup, a hash map can be simpler and use less node overhead. A full trie is not automatically compact: each node here stores 26 references even if it has a single child.

## B — Invariants and correctness

At each node, `passing` is the number of inserted occurrences whose words have that node's prefix, and `ending` is the number whose words terminate exactly there. Therefore `passing = ending + sum(child.passing)`; root.passing counts every occurrence, including empty strings. Every reachable node other than root has positive passing count after deletion pruning.

Insertion increments passing at root and along the word, then ending at its terminal. Every matching prefix gained exactly one occurrence, proving the invariant. Exact lookup reads ending; prefix count reads passing. Deletion first verifies an existing terminal occurrence without modifying counters. It then decrements terminal ending and every path passing count. If a child's passing becomes zero, no word uses its branch, so unlinking it is safe. Shared prefixes remain because their passing is still positive.

Validate the entire string before insertion: otherwise a word such as `abZ` could create/increment `a→b` before failing at Z, corrupting counts. The tests verify that invalid insertion leaves total count unchanged.

## C — Structure after inserting `cat`, `cap`, `cat`

```mermaid
graph TD
  root["root: pass 3, end 0"] -->|c| c["c: pass 3, end 0"]
  c -->|a| a["ca: pass 3, end 0"]
  a -->|t| t["cat: pass 2, end 2"]
  a -->|p| p["cap: pass 1, end 1"]
```

The shared prefix `ca` has three occurrences, but zero word endings. Duplicate insertion changes counters, not the number of nodes.

## D — Operations

**Insert:** validate; increment root passing with checked addition; follow each child edge, creating a missing node; increment its passing; increment terminal ending.

**Search:** validate and follow edges; missing edge means zero exact/prefix count. On success, wordCount returns ending and prefixCount returns passing. `contains` tests wordCount>0. This implementation's `startsWith` tests whether at least one stored occurrence matches the prefix: for an empty dictionary it returns false even for empty prefix. A different API may define empty-prefix path existence as always true; specify that contract.

**Delete:** collect the root-to-terminal node path. If an edge or word ending is missing, return false without modification. Otherwise decrement counters, then walk backward unlinking zero-pass children until reaching a branch still used by another word. Return true.

## E — Java implementation

[CountingTrie.java](../examples/CountingTrie.java) is a standalone Java 17 class implementing insert, contains, startsWith, wordCount, prefixCount and deleteOne. Array edges use `char-'a'` only after validation. Public counters are longs; root overflow is checked before any counter is incremented. Child counts cannot exceed root count. The structure is mutable and not thread-safe; concurrent readers/writers require coordination.

Run `bash DSA/scripts/verify.sh` from the repository root. [CountingTrieChecks.java](../tests/CountingTrieChecks.java) compares counts/deletions with a HashMap multiset across 3,000 generated operations, including empty strings and duplicate words.

## F — Two dry runs with exact mutations

### Shared-prefix insertion

| Operation | Newly allocated edges | root.pass | c.pass | ca.pass | cat.pass / end | cap.pass / end | Query result |
|---|---|---:|---:|---:|---|---|---|
| Empty trie | none | 0 | absent | absent | absent | absent | prefixCount(ca)=0 |
| insert cat | root→c, c→a, a→t | 1 | 1 | 1 | 1 / 1 | absent | contains(ca)=false |
| insert cap | a→p only | 2 | 2 | 2 | 1 / 1 | 1 / 1 | prefixCount(ca)=2 |
| insert cat | none | 3 | 3 | 3 | 2 / 2 | 1 / 1 | wordCount(cat)=2 |

### Deletion, failed word and branch pruning

Continue from the above state.

| Operation | Counter changes | Pruned edges | Result |
|---|---|---|---|
| deleteOne car | r is absent; no counter changes | none | false; total stays3 |
| deleteOne cat | root,c,ca:3→2; cat pass/end:2→1 | none | true; cat remains |
| deleteOne cat | root,c,ca:2→1; cat pass/end:1→0 | unlink a→t | true; cap remains |
| deleteOne cap | root,c,ca,p pass decrement to0; p ending→0 | unlink a→p, c→a, root→c | true; total0 |
| insert empty string | root.pass:0→1; root.end:0→1 | none | wordCount("")=1 |
| deleteOne empty string | root.pass/end:1→0; no child path | none | true; empty again |

Empty strings terminate at root; they do not allocate a special character node.

## G — Alternatives and optimization

A list of M strings can answer prefix-count queries by comparing every stored word, taking O(M·P) character work for prefix length P (bounded by actual word lengths). A HashMap handles exact counts well but still needs a scan for arbitrary prefix counts unless an additional prefix index is maintained. The trie reduces a prefix query to O(P), at the cost of per-node storage and potentially poor locality. Map-backed children avoid 26 slots at sparse nodes but add hashing/allocation overhead. Radix compression merges single-child paths and needs substring/edge-splitting logic; that is a separate later lesson.

## H — Complexity

For word length L: validation plus insertion/search is Θ(L+1); delete also visits the path backward and is Θ(L+1). The +1 includes root-only empty-string operations. Lookup/insertion use O(1) transient workspace besides any newly allocated nodes, while this deletion implementation stores O(L) path references. U distinct nonempty prefixes require U+1 nodes; fixed alphabet storage is O(26(U+1)), commonly written O(U). Duplicate words consume counters but create no extra nodes. There is no recursion-stack cost.

## I — Recognition

Frequent prefix queries, progressive character exploration and dictionary pruning suggest a trie. Exact lookup alone suggests a hash map. Long mostly unshared words may produce many trie nodes; a compressed trie or sorted-key prefix range can be better. A binary trie for maximum XOR uses bits rather than character prefixes and requires a separate greedy proof.

## J — Common mistakes

A path-existence test is insufficient for exact word search. A boolean terminal flag loses multiplicity. Decrementing before confirming terminal existence corrupts counts on failed deletion. Pruning a branch after deleting one duplicate loses remaining copies. Invalid alphabet indexing can produce negative/out-of-range indices or partial mutation. Empty string behavior and empty dictionary prefix semantics need explicit contracts.

## K — Directly related practice candidates

All title/ID/difficulty/tag/access fields remain **officially unverified**. The reported labels below come from the pinned secondary metadata in [problems.json](../../problems.json), not a current official-page check. Access/premium status is unknown; if a page is unavailable, use the original local exercises while checking a free alternative. Rows explicitly identify adaptations/prerequisites rather than claiming one unchanged algorithm solves every task.

| Problem ID and title | Reported difficulty* | Pattern / adaptation | Priority | Suggested time | Status |
|---|---|---|---|---|---|
| [208. Implement Trie (Prefix Tree)](https://leetcode.com/problems/implement-trie-prefix-tree/) | Medium | Exact/prefix lookup | Must Do | 35 min | Not Started |
| [211. Design Add and Search Words Data Structure](https://leetcode.com/problems/design-add-and-search-words-data-structure/) | Medium | Dot wildcard branching | Must Do | 35 min | Not Started |
| [212. Word Search II](https://leetcode.com/problems/word-search-ii/) | Hard | Trie plus board backtracking | Must Do | 55 min | Not Started |
| [1268. Search Suggestions System](https://leetcode.com/problems/search-suggestions-system/) | Medium | Lexicographic prefix suggestions | Recommended | 35 min | Not Started |

Attempt problems independently before reading [the separate chapter solutions](../SOLUTIONS.md). Official numeric constraints and judge acceptance are not claimed.
## L — Worked local problem

Maintain a word multiset supporting total occurrences with prefix `ca`, and delete one exact word without deleting unrelated shared branches. Insert cat,cap,cat; answer prefixCount(ca)=3 and wordCount(cat)=2. Delete cat once; answers become2 and1. The detailed mutation tables in F are the complete trace. The invariant in B proves correctness, including duplicates and empty strings. The standalone main prints 3,2,1 for the three requested queries. No judge acceptance is claimed.

## M — Exercises

1. Implement lexicographic autocomplete with a result limit. After inserting car,cap,cat,cat, prefix ca with limit2 returns `[cap,car]` if output is distinct words; define whether repeated occurrences should duplicate suggestions.
2. Add wildcard lookup where `.` matches one lowercase character. Test `c.t` true after inserting cat, `c..s` false, and empty pattern against an empty-string insertion. Explain the exponential branching bound in wildcard count.

[Separate extension answers](../SOLUTIONS.md) now include runnable autocomplete and single-character wildcard lookup with independent query-oracle tests. Practice-mapping refinement and official metadata verification still remain open.

## N — Interview questions

**Why two counters?** Ending distinguishes exact words; passing aggregates prefixes and includes descendants. **When can a node be removed?** When no stored occurrence passes through it. **Why validate first?** To avoid partial updates on invalid input. **What if words contain emoji?** Define code points, normalization and the child-key representation rather than using a 26-character array. **Follow-up:** memory limits may motivate map-backed children or path compression.

## O — Revision

Remember `passing=ending+sum(children.passing)`, duplicates as multiplicities, safe failed deletion and zero-pass pruning. Five checks: trace cat/cap, explain empty string at root, show why ca is not a word, reject invalid insertion atomically, derive storage in distinct prefixes rather than only word count.

References: [Princeton trie materials](https://algs4.cs.princeton.edu/52trie/) are an additional research target; direct page retrieval is not yet verified. [Research status](../../REFERENCES.md).

[Previous: chapter overview](../README.md) · [Chapter home](../README.md) · [Main handbook](../../README.md) · [Next: chapter practice](../PROBLEMS.md) · [Practice](../PROBLEMS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [208. Implement Trie (Prefix Tree)](https://leetcode.com/problems/implement-trie-prefix-tree/) | Medium | Design, Trie, Hash Table, String | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#208) | Not Started |
| [211. Design Add and Search Words Data Structure](https://leetcode.com/problems/design-add-and-search-words-data-structure/) | Medium | Depth-First Search, Design, Trie, String | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#211) | Not Started |
| [212. Word Search II](https://leetcode.com/problems/word-search-ii/) | Hard | Trie, Array, String, Backtracking, Matrix | Must Do | 65 min | [Three prompts](../../PRACTICE_HINTS.md#212) | Not Started |

[Previous lesson](../../19-dynamic-programming/33-bitmask-tsp/README.md) · [Next lesson](../02-map-dictionary-memory/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
