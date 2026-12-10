# Chapter 26 — Revision and Cheat Sheets

> All14 revision topics have dedicated references, concrete examples, source links and separate retrieval exercises/answers. New generation-time testing was waived; learner checklist boxes remain unchecked.

## Learning outcomes

By the end of this chapter, explain when its structures and patterns apply, derive correctness from an invariant or recurrence, implement the core operations in Java 17, dry-run normal and boundary inputs, compare brute-force and optimized approaches, and justify time, auxiliary-space and recursion-stack costs.

## Complete minimum topic inventory

- [ ] Algorithm cheat sheets.
- [ ] Java Collections cheat sheets.
- [ ] Complexity comparison tables.
- [ ] Pattern identification tables.
- [ ] Graph algorithm selection guides.
- [ ] DP state identification guides.
- [ ] Binary search templates.
- [ ] Sliding window templates.
- [ ] Tree traversal templates.
- [ ] Backtracking templates.
- [ ] Trie templates.
- [ ] Interview last-minute revision notes.
- [ ] Common mistakes catalogue.
- [ ] Important LeetCode problem collections.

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

## Revision references

1. [Algorithm cheat sheets](01-algorithm-cheats/README.md)
2. [Java Collections reference](02-java-collections/README.md)
3. [Complexity comparisons and quantifiers](03-complexity-tables/README.md)
4. [Pattern identification guide](04-pattern-table/README.md)
5. [Graph algorithm selection](05-graph-selection/README.md)
6. [DP state identification](06-dp-states/README.md)
7. [Binary search template and proof](07-binary-search/README.md)
8. [Sliding window templates and applicability](08-sliding-window/README.md)
9. [Tree traversal templates](09-tree-traversals/README.md)
10. [Backtracking template and ownership](10-backtracking/README.md)
11. [Trie template and word/prefix distinction](11-trie-template/README.md)
12. [Last-minute interview revision](12-last-minute/README.md)
13. [Common mistakes catalogue](13-mistakes/README.md)
14. [Important problem collections and revision queues](14-problem-collections/README.md)

[Java templates](examples/RevisionTemplates.java) · [Exercises](EXERCISES.md) · [Answers](SOLUTIONS.md)

<!-- generated-chapter-index -->

## Complete subtopic index

- [Algorithm cheat sheets](01-algorithm-cheats/README.md)
- [Java Collections reference](02-java-collections/README.md)
- [Complexity comparisons and quantifiers](03-complexity-tables/README.md)
- [Pattern identification guide](04-pattern-table/README.md)
- [Graph algorithm selection](05-graph-selection/README.md)
- [DP state identification](06-dp-states/README.md)
- [Binary search template and proof](07-binary-search/README.md)
- [Sliding window templates and applicability](08-sliding-window/README.md)
- [Tree traversal templates](09-tree-traversals/README.md)
- [Backtracking template and ownership](10-backtracking/README.md)
- [Trie template and word/prefix distinction](11-trie-template/README.md)
- [Last-minute interview revision](12-last-minute/README.md)
- [Common mistakes catalogue](13-mistakes/README.md)
- [Important problem collections and revision queues](14-problem-collections/README.md)

## References and evidence

Original explanations and Java implementations accompany the [attributed research references](../REFERENCES.md) and [dated source receipts](../research/source-checks.json). External metadata/access is not verified by local code or index generation. New code after the user’s testing waiver is unexecuted. [Exercises](EXERCISES.md) · [Separate answers](SOLUTIONS.md) · [Practice hints](../PRACTICE_HINTS.md).
