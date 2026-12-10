# Patricia crit-bit integer sets

## A — Purpose and contract

PatriciaSet stores distinct32-bit keys, not occurrence counts. Leaves store complete keys; each internal branch stores only a discriminating bit with nonempty0/1 children. Bits strictly decrease down any path. Empty set has no maximum XOR. XOR ordering is unsigned, matching the binary-trie lesson.

## B — State and correctness

Search follows tested key bits to one leaf and compares the full key, because skipped bits were not explicitly checked. For a new key, find its highest differing bit against that leaf. Insert a branch above the first lower discriminating bit, preserving decreasing order and separating the new leaf from the existing subtree. Removing a leaf replaces its parent by its sibling; that parent no longer distinguishes two nonempty groups. At each variable bit, opposite branch maximizes XOR; skipped higher bits are common within that subtree.

## C — State diagram

```text
keys3(00011),10(01010),25(11001)
root discriminates bit4 (25 versus3/10)
lower branch discriminates bit3 (3 versus10)
query5 chooses25, XOR28
```

## D — Algorithm steps

Locate candidate leaf; reject duplicates before mutation. Compute differing=31−numberOfLeadingZeros(key xor leafKey), find insertion parent by bit order, add leaf+branch. Deletion tracks parent/grandparent directions and splices the sibling. maxXor follows opposite branch until a leaf and converts the final int XOR to unsigned long.

## E — Executable Java

[BinaryTries.java](../examples/BinaryTries.java), PatriciaSet. Complete generated source; no tests executed after the waiver.

## F — Normal and boundary dry runs

Normal add3/10/25 yields the displayed discriminators; maxXor5 chooses25→28. Remove10 collapses its now-one-sided parent, retaining3/25. Boundary duplicate3 returnsfalse without growing size; removing an absent key returnsfalse; singleton query returns that key’s XOR; empty returnsabsence.

## G — Approaches

A fixed-depth binary trie spends up to32nodes per key path and naturally stores counts/range versions. Crit-bit compression uses one leaf per distinct key and one internal branch per extra leaf. It is a set here; adding frequency/persistence requires additional bookkeeping rather than assuming the other API’s semantics.

## H — Complexity

At most32 discriminating branches on any path, so operationsO(32); memoryO(distinctKeys) nodes, specifically K leaves/K−1 internal branches for nonempty proper binary structure. Java object/reference costs remain platform-dependent. No recursive crit-bit methods.

## I — Recognition

If a binary prefix tree has many unary bit paths, retain only branching bit positions and complete leaf keys. Full-key leaf comparison is essential when not all bits were traversed.

## J — Mistakes and failures

Do not call numberOfLeadingZeros on xor0 without first handling duplicates, allow branch bits to increase downward, forget grandparent direction during deletion, choose signed XOR order or claim this set preserves duplicate multiplicities.

## K — Practice

Original crit-bit add/remove/query tasks. Compare shape/space with fixed binary multiset and persistent range versions, but keep their contracts separate.

## L — Worked reasoning

3 xor10=9 has highest set bit3, so that branch separates them. Adding25 differs from their subtree at bit4, placing a new root above bit3. Lower skipped positions do not require individual nodes.

## M — Exercises

7. Draw insertion at a new higher bit and sibling-splice deletion. [Answers](../SOLUTIONS.md#7-patricia).

## N — Interview checks

Why store the whole key in a leaf? Compressed paths omit bits, so traversal alone does not prove equality. Can a branch lose one child and remain valid? This implementation collapses it immediately.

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

[Previous lesson](../06-radix-compression/README.md) · [Next lesson](../08-aho-corasick/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
