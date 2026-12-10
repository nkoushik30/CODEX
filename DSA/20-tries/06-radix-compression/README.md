# Compressed tries and radix-tree insertion/deletion

## A — Purpose and contract

RadixDictionary is a distinct-word set over raw UTF-16 units. An edge stores a nonempty string label, compressing a maximal unbranched path; terminal markers may end an internal node. Empty word lives at the root. hasPrefix means at least one stored word extends that prefix, so an empty dictionary hasPrefix(empty)=false.

## B — State and correctness

Outgoing labels at a node have distinct first units. Insertion compares a matching edge label until either full consumption or a mismatch. A split node preserves the common label prefix, with old/new suffix branches and a terminal if the new word ends at the split. Thus every stored word still has exactly one path. Deletion unmarks an exact terminal, removes empty children and merges a nonterminal one-child node with its edge, restoring compression without losing words.

## C — State diagram

```text
car,cart,cat: root --ca--> branch
branch --r--> terminal(car) --t--> cart
       --t--> cat
deletecar: merge r+t labelrt, while cat stays
```

## D — Algorithm steps

Walk full edge labels for contains; a query ending inside a label is not a word. Prefix lookup may finish inside an edge and succeed. On deletion remember parent/key steps, confirm terminal before edits, then compress backward. Keep root distinct so its empty-word membership is well-defined.

## E — Executable Java

[RadixDictionary.java](../examples/RadixDictionary.java). Raw-unit labels can internally split a surrogate pair; use a scalar-aware representation if that is not the desired contract. No further execution checks were run.

## F — Normal and boundary dry runs

Normal insertcar/cart/cat yields the displayed split; prefixca succeeds but containsca isfalse. Deletecar retainscart/cat and merges its nonterminalr→t chain. Boundary inserting duplicatecar returnsfalse; empty word is independent root membership. Queryprefixcar can end inside compressed labelcart and succeed while containscar remainsfalse.

## G — Approaches

An ordinary trie spends one edge/node per unit, making operations simple. Radix compression reduces path/node count but adds string-label matching/splitting/merging. A compact immutable byte pool/offset representation can reduce label-copy costs, but this implementation uses ordinary immutable Java Strings.

## H — Complexity

Read lookup comparesO(queryLength) units. Mutation also copies split/merged labels; inserting a short prefix into a very long edge can copy that long label, and repeated backward concatenation can exceed a naiveO(newWordLength) claim. Retained label units are bounded by shared dictionary content; object counts depend on branching/terminals rather than every unit.

## I — Recognition

Long shared prefixes with few branch points suggest radix compression. Compression is a representation optimization, not a change to word/prefix membership semantics.

## J — Mistakes and failures

Do not treat partial-edge completion as an exact word, allow empty edge labels, merge through a terminal that marks a shorter stored word, remove a shared child, or claim substring labels are zero-copy on modern Java.

## K — Practice

Original radix dictionary exercises; ordinary trie208 is related but does not require compression. No unrelated judge number is invented for this implementation.

## L — Worked reasoning

When addingcat aftercar, sharedca becomes the root label, suffixr preservescar and suffixt adds cat. Addingcart extends the terminalcar node, proving why a terminal may also have outgoing edges.

## M — Exercises

6. Draw all splits/merges and contrast contains versus hasPrefix inside an edge. [Answers](../SOLUTIONS.md#6-radix).

## N — Interview checks

Can a terminal have one child without being merged? Yes, it preserves a stored shorter word. Are radix and compressed trie separate unrelated ideas? They are common names for this family; precise alphabet/label contracts matter.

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

[Previous lesson](../05-binary-xor-ranges/README.md) · [Next lesson](../07-patricia-critbits/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
