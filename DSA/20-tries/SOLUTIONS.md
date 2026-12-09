# Trie exercise solutions

Attempt [the counting-trie exercises](01-counting-trie/README.md#m--exercises) first. The complete executable answers are `autocomplete` and `matches` in [CountingTrie.java](examples/CountingTrie.java). They share the existing private node structure, avoiding a duplicate implementation. [TrieExtensionsChecks.java](tests/TrieExtensionsChecks.java) compares them with independent sorted-word and pattern-scan oracles.

## 1. Distinct lexicographic autocomplete

Locate the prefix node. If absent or limit=0, return empty. Walk children in a–z order, appending a character to one shared StringBuilder before descent and removing it afterward. Emit the current word before descending if ending>0; shorter exact prefixes sort before their extensions. Emit once regardless of duplicate count: suggestions are distinct words, not occurrences. Stop as soon as result size reaches limit; reject negative limits.

For car,cap,cat,cat with prefix ca and limit2: at ca, no word ends. Visit child p first→cap, emit it; child r next→car, emit it; limit reached, do not explore t. Return `[cap,car]`. Empty prefix begins at root; if empty word exists it is the first suggestion. A missing prefix returns `[]`.

Correctness follows from preorder emission in lexicographic child order; the shared buffer contains exactly the current root-to-node word. Backtracking restores it after each child. Cost is O(P+26K+outputCharacters) for prefix length P and K visited trie nodes, with early limit termination. Workspace is O(P+H) for builder/recursion depth to the deepest visited word (not counting retained output). Long words can exceed Java call-stack capacity; this recursive educational implementation does not promise arbitrary-depth safety.

## 2. Single-character wildcard search

Define match(node,index) to mean that some stored word below node matches pattern[index..] exactly. At pattern end, return node.ending>0; path existence alone is insufficient. A literal follows its one edge. Dot tries each non-null child at index+1 and returns true on the first matching branch. Every call advances index, so termination follows from finite pattern length; the case split exactly enumerates all matching character choices.

For pattern c.t after inserting cat, follow c, branch at dot, find a, then follow t and require a terminal ending. For c..s, reaching three existing letters is insufficient because a fourth must match s; return false. Empty pattern matches only when empty word was inserted. Dot never matches zero or multiple characters. Star and full regex syntax are rejected.

Time is proportional to explored trie states plus fixed 26-way scans at wildcard nodes. A coarse worst-case bound is O(26^L) for L wildcard positions/levels, capped by the actual stored structure; it is not O(L) unconditionally. Recursion uses O(L) stack. Literal-only paths are O(L), including validation.

## Checks

Tests compare 500 generated prefix/limit queries against a TreeSet lexicographic oracle, and 500 generated dot patterns against scanning every stored word. Exact cap/car ordering, duplicate suppression, empty word and invalid syntax are checked separately. No online judge submission is claimed.
