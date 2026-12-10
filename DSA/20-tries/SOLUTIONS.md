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

## 2. Map dictionary

cat twice/cap once yields prefixca3,wordcat2,distinct suggestionscap/cat. Deleting onecat leaves counts2/1 without removing sharedca. Empty word lives at root; code-point maps reject unpaired surrogates and do not normalize visually equivalent spellings. Sparse maps avoid26/Unicode-wide empty slots but add map/bucket/boxing overhead; exact bytes are JVM-dependent.

## 3. Prefix DP

Valid-prefix apple requiresa/ap/app/appl/apple; removingap invalidates it despite the whole word remaining. Longest common prefix stops at a branch or a terminal (a shorter complete word). Leetcode withleet/code reaches parent4=0,parent8=4 and reconstructs backward then reverses. Empty text has one empty segmentation; stored empty words never create zero-progress transitions.

## 4. Board words

Oath uses(0,0),(0,1),(1,1),(2,1);eat uses(1,3),(1,2),(1,1). Shared cells are legal across separate candidate paths, not twice inside one. A one-cella cannot spellaa. Clearing a terminal after first output deduplicates reports but keeps children for longer words; the source board remains unchanged. Budgets throw without returning an incomplete answer list.

## 5. Binary XOR

5xor25=28. Index range[1,3) in3/10/5/25 includes10/5 only; xor7 values13/2 so answer13. For1/4/2/7, all six pair XORs5/3/6/6/3/5 lie in2..6. Query preceding indices before insertion counts pairs once. Unsigned−1xor0 is4294967295, and high+1 must be long2^32. Persistent branch-count differences, not mere branch existence, enforce subarray membership.

## 6. Radix

car/cat shareca; suffixesr/t split. Cart extends terminalcar. Removingcar clears its marker and merges its nonterminalr→t labelrt, preservingcart/cat. Prefixca can finish inside a compressed edge while exactcontainsca isfalse. Merge only through a nonterminal single-child node; terminal boundaries preserve shorter dictionary words. String copies mean mutation cost includes label length, not only the inserted word length.

## 7. Patricia

3xor10=9 has highest bit3, creating that discriminator.25 differs at bit4 and becomes separated by a new root above bit3. Query5 prefers25 and gives28. Deleting10 replaces its parent by sibling3, retaining higher root discrimination. Search must compare complete leaf keys because skipped bits were not individually traversed. Duplicates do not increase set size.

## 8. Aho

In ushers, she1 matches[1,4), suffixhe0 matches[2,4), hers2 matches[2,6);his is absent. Fail points to the longest proper trie-prefix suffix; output links skip nonterminal failure states. Patterns a/a againstaa yield four ID-specific events. Root/empty dictionary fallbacks stay at0. Empty patterns reject rather than silently introduce every-boundary matches. Compiled transitions are reused by each search without mutation.
