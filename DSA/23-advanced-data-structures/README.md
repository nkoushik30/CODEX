# Chapter 23 — Advanced Data Structures

> All 23 minimum topics now have dedicated instruction, Java source links and manual ordinary/boundary traces. New execution checks are waived. Learner checklist boxes remain unchecked.

## Learning outcomes

By the end of this chapter, explain when its structures and patterns apply, derive correctness from an invariant or recurrence, implement the core operations in Java 17, dry-run normal and boundary inputs, compare brute-force and optimized approaches, and justify time, auxiliary-space and recursion-stack costs.

## Complete minimum topic inventory

- [ ] Disjoint Set Union.
- [ ] Fenwick tree.
- [ ] Binary Indexed Tree.
- [ ] Segment tree.
- [ ] Range sum segment tree.
- [ ] Range minimum and maximum queries.
- [ ] Lazy propagation.
- [ ] Persistent segment tree.
- [ ] Sparse table.
- [ ] Square root decomposition.
- [ ] Mo's algorithm.
- [ ] Ordered sets.
- [ ] Multiset implementation in Java.
- [ ] Treaps.
- [ ] Interval trees.
- [ ] Suffix arrays.
- [ ] Suffix trees.
- [ ] Suffix automata.
- [ ] Bloom filters.
- [ ] Coordinate compression.
- [ ] Heavy-light decomposition.
- [ ] Centroid decomposition.
- [ ] Persistent data structures.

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

## Authored range structures

- [Fenwick tree / binary indexed tree](01-fenwick-bit/README.md)
- [Segment trees, sum/min/max and lazy addition](02-segment-lazy/README.md)
- [Persistent segment trees and immutable versions](03-persistent-sums/README.md)
- [Static sparse tables and idempotent range queries](04-sparse-table/README.md)
- [Square root decomposition](05-sqrt-decomposition/README.md)
- [Coordinate compression and Mo’s offline distinct queries](06-mo-compression/README.md)

[Complete Java source](examples/RangeStructures.java). New code is unexecuted. All minimum topics are now linked; learner boxes remain unchecked.

## Additional advanced structures

- [Disjoint sets: representatives and amortized cost](07-disjoint-sets/README.md)
- [Ordered sets, Java multisets and treaps](08-ordered-multiset-treap/README.md)
- [Augmented AVL interval trees](09-interval-tree/README.md)
- [Suffix arrays, doubling ranks and LCP](10-suffix-array/README.md)
- [Suffix trees through explicit compressed insertion](11-suffix-tree/README.md)
- [Suffix automata, clones and end-position classes](12-suffix-automaton/README.md)
- [Bloom filters and one-sided membership errors](13-bloom-filter/README.md)
- [Heavy-light decomposition for tree paths and subtrees](14-heavy-light/README.md)
- [Centroid decomposition and nearest activated vertices](15-centroid/README.md)

Suffix construction bounds are explicit: comparison-sort doubling is O(n log² n), and the educational compressed suffix tree uses quadratic suffix insertion, not Ukkonen. [Suffix source](examples/SuffixStructures.java) · [Ordered/Bloom source](examples/OrderedProbabilistic.java) · [Tree decompositions](examples/TreeDecompositions.java). TreeDecompositions.java depends on RangeStructures.java.

<!-- generated-chapter-index -->

## Complete subtopic index

- [Fenwick tree / binary indexed tree](01-fenwick-bit/README.md)
- [Segment trees, sum/min/max and lazy addition](02-segment-lazy/README.md)
- [Persistent segment trees and immutable versions](03-persistent-sums/README.md)
- [Static sparse tables and idempotent range queries](04-sparse-table/README.md)
- [Square root decomposition](05-sqrt-decomposition/README.md)
- [Coordinate compression and Mo’s offline distinct queries](06-mo-compression/README.md)
- [Disjoint sets: representatives and amortized cost](07-disjoint-sets/README.md)
- [Ordered sets, Java multisets and treaps](08-ordered-multiset-treap/README.md)
- [Augmented AVL interval trees](09-interval-tree/README.md)
- [Suffix arrays, doubling ranks and LCP](10-suffix-array/README.md)
- [Suffix trees through explicit compressed insertion](11-suffix-tree/README.md)
- [Suffix automata, clones and end-position classes](12-suffix-automaton/README.md)
- [Bloom filters and one-sided membership errors](13-bloom-filter/README.md)
- [Heavy-light decomposition for tree paths and subtrees](14-heavy-light/README.md)
- [Centroid decomposition and nearest activated vertices](15-centroid/README.md)

## References and evidence

Original explanations and Java implementations accompany the [attributed research references](../REFERENCES.md) and [dated source receipts](../research/source-checks.json). External metadata/access is not verified by local code or index generation. New code after the user’s testing waiver is unexecuted. [Exercises](EXERCISES.md) · [Separate answers](SOLUTIONS.md) · [Practice hints](../PRACTICE_HINTS.md).
