# Chapter17 — Greedy algorithms

Twenty minimum topics have base lessons below; final depth/reference/practice audits remain open. All learner checkboxes remain unmarked. Read the safe-choice proof before applying a rule to a changed problem.

## Lessons

1. [Greedy choices, optimal substructure and counterexamples](01-exchange-counterexamples/README.md)
2. [Activity selection, interval partitioning and train platforms](02-interval-resources/README.md)
3. [Divisible knapsack with exact density comparisons](03-fractional-knapsack/README.md)
4. [Unit-time profit scheduling with latest free slots](04-deadline-jobs/README.md)
5. [Reachability and minimum jumps as greedy frontier scans](05-jump-frontiers/README.md)
6. [Circular gas starts and two-direction candy constraints](06-gas-candy/README.md)
7. [Huffman prefix coding and optimal merge trees](07-huffman/README.md)
8. [Greedy feasibility inside monotone binary search](08-greedy-feasibility-search/README.md)

## Proof before commitment

```mermaid
flowchart LR
 A[Precise objective and constraints] --> B[Candidate local rule]
 B --> C[Search for counterexamples]
 C --> D[Exchange or stays-ahead proof]
 D --> E[Implement and compare with independent oracle]
```

## Java17 and ownership

[Path scans](examples/GreedyPaths.java), [scheduling](examples/GreedyScheduling.java), [exact fractional knapsack](examples/FractionalKnapsack.java), [Huffman model](examples/HuffmanCodec.java). All four files have executable mains; inputs are preserved. Compile examples and tests together with `javac --release 17 -d /tmp/greedy DSA/17-greedy/examples/*.java DSA/17-greedy/tests/*.java`. Shared shipping code lives in Chapter07; shared merge/heap scheduling in Chapter15.

Intervals are half-open unless platform touching-conflicts is explicitly true. Jobs take one slot. Knapsack is divisible. Huffman uses textual bits and a reusable in-memory model, not a binary file format. Numeric policies and returned ownership are documented in each lesson.

## Complete minimum topic inventory


- [ ] Greedy choice property.
- [ ] Optimal substructure.
- [ ] Exchange arguments.
- [ ] Greedy correctness proofs.
- [ ] Activity selection.
- [ ] Interval scheduling.
- [ ] Interval partitioning.
- [ ] Fractional knapsack.
- [ ] Job sequencing.
- [ ] Jump Game.
- [ ] Jump Game II.
- [ ] Gas station.
- [ ] Candy distribution.
- [ ] Huffman coding.
- [ ] Minimum number of platforms.
- [ ] Scheduling using heaps.
- [ ] Greedy with sorting.
- [ ] Greedy with binary search.
- [ ] Greedy versus dynamic programming.
- [ ] Counterexamples where greedy fails.


## Practice and references

[Exercises](EXERCISES.md) · [Worked answers](SOLUTIONS.md) · [Problems](PROBLEMS.md) · [Cheat sheet](CHEAT_SHEET.md) · [Revision](REVISION.md) · [Judge adapters](leetcode-solutions/README.md).

Princeton's pinned Huffman implementation was retrieved/read on2026-12-09; the handbook's arithmetic/framing/tie contracts differ as documented. Original interval/exchange proofs are supported by independent exhaustive small-input tests. [References](../REFERENCES.md) · [retrieval receipts](../research/source-checks.json) · [validation](../VALIDATION_REPORT.md). Metadata stays secondary/unverified.

[Previous: backtracking](../16-backtracking/README.md) · [Next: graphs](../18-graphs/README.md) · [Main handbook](../README.md)

<!-- generated-chapter-index -->

## Complete subtopic index

- [Greedy choices, optimal substructure and counterexamples](01-exchange-counterexamples/README.md)
- [Activity selection, interval partitioning and train platforms](02-interval-resources/README.md)
- [Divisible knapsack with exact density comparisons](03-fractional-knapsack/README.md)
- [Unit-time profit scheduling with latest free slots](04-deadline-jobs/README.md)
- [Reachability and minimum jumps as greedy frontier scans](05-jump-frontiers/README.md)
- [Circular gas starts and two-direction candy constraints](06-gas-candy/README.md)
- [Huffman prefix coding and optimal merge trees](07-huffman/README.md)
- [Greedy feasibility inside monotone binary search](08-greedy-feasibility-search/README.md)

## References and evidence

Original explanations and Java implementations accompany the [attributed research references](../REFERENCES.md) and [dated source receipts](../research/source-checks.json). External metadata/access is not verified by local code or index generation. New code after the user’s testing waiver is unexecuted. [Exercises](EXERCISES.md) · [Separate answers](SOLUTIONS.md) · [Practice hints](../PRACTICE_HINTS.md).
