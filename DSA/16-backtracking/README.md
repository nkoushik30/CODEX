# Chapter16 — Backtracking

All21 minimum topics now have base lessons and executable implementations. Final per-topic depth, reference and practice audits remain open; learner checkboxes remain unmarked.

## Lessons

1. [Search states, choose/explore/unchoose and safe pruning](01-state-undo-pruning/README.md)
2. [Positional and unique subsets and permutations](02-subsets-permutations/README.md)
3. [Combinations, positive sum variants and cardinality bounds](03-combinations-sums/README.md)
4. [N-Queens placement and count-only search](04-n-queens/README.md)
5. [Sudoku as a constraint satisfaction problem with MRV](05-sudoku-csp/README.md)
6. [Simple maze routes and word search with path-local visits](06-maze-word-search/README.md)
7. [Palindrome partitions and balanced parentheses](07-string-constructions/README.md)
8. [Graph coloring, Hamiltonian paths and exact branch and bound](08-graph-constraints-bound/README.md)

## Search lifecycle

```mermaid
flowchart TD
  A[Enter partial state] --> B{Complete?}
  B -->|yes| C[Snapshot answer or update incumbent]
  B -->|no| D{Necessary constraints and bound permit work?}
  D -->|no| E[Return]
  D -->|yes| F[Choose next candidate]
  F --> G[Explore recursively]
  G --> H[Unchoose in finally]
  H --> I{More candidates?}
  I -->|yes| F
  I -->|no| E
```

## Runnable material and contracts

[Generators](examples/BacktrackingGenerators.java), [grid constraints](examples/GridConstraints.java), [graph constraints](examples/GraphConstraints.java); compile the three together with Java17. Outputs are snapshots; source arrays/grids stay unchanged except Sudoku, whose true result commits a solution and whose false/limit exits restore input. Search-limit failures propagate. Count-only queens avoids board output. Full commands and evidence are in the [validation report](../VALIDATION_REPORT.md).

## Complete minimum topic inventory


- [ ] Decision trees.
- [ ] State-space trees.
- [ ] Choose, explore and unchoose.
- [ ] Pruning.
- [ ] Subsets.
- [ ] Subsets with duplicates.
- [ ] Permutations.
- [ ] Unique permutations.
- [ ] Combinations.
- [ ] Combination Sum variations.
- [ ] N-Queens.
- [ ] Sudoku solver.
- [ ] Rat in a maze.
- [ ] Word search.
- [ ] Palindrome partitioning.
- [ ] Generate parentheses.
- [ ] Graph coloring.
- [ ] Hamiltonian path.
- [ ] Branch and bound.
- [ ] Constraint satisfaction.
- [ ] Backtracking optimization.


## Practice and references

[Exercises](EXERCISES.md) · [Worked answers](SOLUTIONS.md) · [Problems](PROBLEMS.md) · [Cheat sheet](CHEAT_SHEET.md) · [Revision](REVISION.md) · [14 standalone judge adapters](leetcode-solutions/README.md).

The independent test models use masks, index permutations, frequency vectors, cut masks, full color assignments and vertex permutations. Tests establish local behavior, not online acceptance. [Actual reference receipts](../research/source-checks.json) and [research policy](../REFERENCES.md) distinguish retrieved sources from unavailable official metadata. Original proofs and traces appear in every lesson.

[Main handbook](../README.md) · [Previous: heaps](../15-heaps/README.md) · [Next: greedy](../17-greedy/README.md)

<!-- generated-chapter-index -->

## Complete subtopic index

- [Search states, choose/explore/unchoose and safe pruning](01-state-undo-pruning/README.md)
- [Positional and unique subsets and permutations](02-subsets-permutations/README.md)
- [Combinations, positive sum variants and cardinality bounds](03-combinations-sums/README.md)
- [N-Queens placement and count-only search](04-n-queens/README.md)
- [Sudoku as a constraint satisfaction problem with MRV](05-sudoku-csp/README.md)
- [Simple maze routes and word search with path-local visits](06-maze-word-search/README.md)
- [Palindrome partitions and balanced parentheses](07-string-constructions/README.md)
- [Graph coloring, Hamiltonian paths and exact branch and bound](08-graph-constraints-bound/README.md)

## References and evidence

Original explanations and Java implementations accompany the [attributed research references](../REFERENCES.md) and [dated source receipts](../research/source-checks.json). External metadata/access is not verified by local code or index generation. New code after the user’s testing waiver is unexecuted. [Exercises](EXERCISES.md) · [Separate answers](SOLUTIONS.md) · [Practice hints](../PRACTICE_HINTS.md).
