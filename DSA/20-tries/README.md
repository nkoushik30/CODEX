# Chapter 20 — Tries

> Instruction for every minimum topic is linked below. Learner checklist boxes remain unchecked. See the coverage matrix for historical versus skipped execution evidence.

## Learning outcomes

By the end of this chapter, explain when its structures and patterns apply, derive correctness from an invariant or recurrence, implement the core operations in Java 17, dry-run normal and boundary inputs, compare brute-force and optimized approaches, and justify time, auxiliary-space and recursion-stack costs.

## Complete minimum topic inventory

- [ ] Prefix trees.
- [ ] Trie node structure.
- [ ] Array-based trie.
- [ ] HashMap-based trie.
- [ ] Word insertion.
- [ ] Word searching.
- [ ] Prefix searching.
- [ ] Word deletion.
- [ ] Prefix counting.
- [ ] Word frequency.
- [ ] Autocomplete.
- [ ] Dictionary implementation.
- [ ] Wildcard word search.
- [ ] Word Search II.
- [ ] Longest word with valid prefixes.
- [ ] Longest common prefix.
- [ ] Binary trie.
- [ ] Maximum XOR of two numbers.
- [ ] XOR range queries.
- [ ] Compressed trie.
- [ ] Radix tree.
- [ ] Patricia trie.
- [ ] Aho–Corasick algorithm.
- [ ] Trie combined with backtracking.
- [ ] Trie combined with dynamic programming.
- [ ] Trie versus HashMap.
- [ ] Trie memory optimization.

## Lesson workflow

1. **Model the problem.** Record input size, constraints, required output, mutation rules and edge behavior. Write a small example and draw its state.
2. **Establish a baseline.** Describe a direct solution first; identify the operation that dominates its cost.
3. **Choose an invariant.** State what must remain true before/after each loop, recursion step or data-structure operation. Prove termination and correctness.
4. **Implement and trace.** The `examples/` directory contains standalone Java 17 programs. Match every dry-run table to executable behavior.
5. **Validate.** Cover empty/singleton/duplicate/extreme cases and compare optimized code with a brute-force oracle on generated small inputs when practical.
6. **Practice and review.** Use [chapter problems](PROBLEMS.md), separate [worked solutions](SOLUTIONS.md), [cheat sheet](CHEAT_SHEET.md) and [revision prompts](REVISION.md).

## Correctness and complexity checklist

For each algorithm, state assumptions and a loop/recursion invariant; explain why every valid candidate is considered and why no invalid candidate is returned. Derive the runtime from loop counts or recurrence. Separate auxiliary storage from output storage and count recursive frames. Use `long` when intermediate integer operations can exceed the 32-bit range; do not compare integers by subtraction in a comparator.

## Practice and navigation

- [Problems](PROBLEMS.md) · [Solutions](SOLUTIONS.md) · [Cheat sheet](CHEAT_SHEET.md) · [Revision](REVISION.md)
- [Chapter home](README.md) · [Main handbook](../README.md)

## Detailed implementation lesson

- [Counting trie: exact words, prefixes, duplicates and safe deletion](01-counting-trie/README.md)

The [original Java implementation](examples/CountingTrie.java) is compared with a multiset oracle over 3,000 generated operations. New compressed/binary/Aho and map/backtracking/DP lessons are linked below; their execution checks were waived.

## Complete trie instruction

1. [Original counting trie](01-counting-trie/README.md)
2. [Map dictionaries, Unicode and memory](02-map-dictionary-memory/README.md)
3. [Valid/common prefixes and word DP](03-prefix-word-dp/README.md)
4. [Board backtracking](04-board-backtracking/README.md)
5. [Binary XOR and persistent ranges](05-binary-xor-ranges/README.md)
6. [Radix compression](06-radix-compression/README.md)
7. [Patricia crit-bits](07-patricia-critbits/README.md)
8. [Aho–Corasick](08-aho-corasick/README.md)

All27 minimum topics now have content. [MapTrie](examples/MapTrie.java), [TrieBoardSearch](examples/TrieBoardSearch.java), [BinaryTries](examples/BinaryTries.java), [RadixDictionary](examples/RadixDictionary.java), [AhoCorasick](examples/AhoCorasick.java) provide standalone mains. New implementations and manual traces were not executed at the user's request. Historical counting-trie evidence is retained without extending that claim. [Exercises](EXERCISES.md) · [Separate answers](SOLUTIONS.md) · [Practice interfaces](leetcode-solutions/README.md).

<!-- generated-chapter-index -->

## Complete subtopic index

- [Counting trie: exact words, prefixes and deletion](01-counting-trie/README.md)
- [HashMap trie dictionaries, Unicode and memory tradeoffs](02-map-dictionary-memory/README.md)
- [Valid-prefix words, common prefixes and trie-assisted word DP](03-prefix-word-dp/README.md)
- [Word Search II: shared prefix pruning with path-local visits](04-board-backtracking/README.md)
- [Binary tries, unsigned maximum XOR and persistent ranges](05-binary-xor-ranges/README.md)
- [Compressed tries and radix-tree insertion/deletion](06-radix-compression/README.md)
- [Patricia crit-bit integer sets](07-patricia-critbits/README.md)
- [Aho–Corasick failure transitions and suffix outputs](08-aho-corasick/README.md)

## References and evidence

Original explanations and Java implementations accompany the [attributed research references](../REFERENCES.md) and [dated source receipts](../research/source-checks.json). External metadata/access is not verified by local code or index generation. New code after the user’s testing waiver is unexecuted. [Exercises](EXERCISES.md) · [Separate answers](SOLUTIONS.md) · [Practice hints](../PRACTICE_HINTS.md).
