# Chapter 07 — Searching

Six A–O lessons cover the20 required topics with Java17 implementations, search invariants, paired normal/boundary traces, exercises/answers and eleven isolated judge adapters. Shared canonical matrix searches retain their existing detailed instruction/tests. These are base lessons pending final audit, not a claim that every handbook requirement is complete.

| Lesson | Scope | Java |
|---|---|---|
| [1. Bounds/invariants](01-bounds-invariants/README.md) | Linear, iterative/recursive first, lower/upper, first/last/insertion | [SearchAlgorithms](examples/SearchAlgorithms.java), [SearchExtensions](examples/SearchExtensions.java) |
| [2. Rotated arrays](02-rotated-arrays/README.md) | Distinct index, duplicate ambiguity, OptionalInt minimum | [SearchExtensions](examples/SearchExtensions.java) |
| [3. Peaks/ternary](03-peaks-ternary/README.md) | Weak local peaks versus strict-unimodal global maxima | [SearchExtensions](examples/SearchExtensions.java) |
| [4. Answer/greedy](04-answer-greedy/README.md) | Pure monotone predicates, first/last feasibility, shipping/placement | [Both sources](examples/SearchExtensions.java) |
| [5. Sqrt/exponential](05-sqrt-exponential/README.md) | Division-safe long sqrt, capped finite-array bracketing | [SearchExtensions](examples/SearchExtensions.java) |
| [6. Matrices](06-matrix-search/README.md) | Global row-major versus row/column staircase contracts | [ArrayFamilies](../01-arrays/examples/ArrayFamilies.java) |

```mermaid
flowchart TD
    A[Prove order or predicate structure] --> B{Desired boundary}
    B --> C[First true: lower middle]
    B --> D[Last true: upper middle]
    A --> E[Rotated: identify sorted half or ambiguity]
    A --> F[Peak or unimodal objective: state output strength]
```

All arguments are non-null/unmodified. Sorted/rotated/unimodal order is trusted rather than hidden O(n) validation. Generic predicate intervals are inclusive nonnegative longs and callbacks must be pure/monotone. weakPeakIndex returns a local nonstrict peak; adjacent-unequal judge inputs make it strict. Ternary requires strict monotone shoulders with an optional maximum plateau. Duplicate rotated searches may take linear worst-case time. Canonical matrix methods separately validate every row's shape, and their total costs include that scan.

From repository root:

```sh
mkdir -p /tmp/dsa-search-build
javac --release 17 -Xlint:all -Werror -d /tmp/dsa-search-build DSA/07-searching/examples/*.java DSA/07-searching/tests/*.java
java -cp /tmp/dsa-search-build SearchChecks
java -cp /tmp/dsa-search-build AnswerSearchChecks
```

The [full validator](../scripts/README.md) also runs shared matrix suites and isolates [eleven judge adapters](leetcode-solutions/README.md). Oracles scan all sorted/rotated results, check BigInteger square inequalities, enumerate shipping partitions/placement subsets, and construct valid ternary mountains. Tests outside a trusted ordering premise do not establish algorithm correctness for that unsupported domain.

[Exercises](EXERCISES.md) · [Separate answers](SOLUTIONS.md) · [Problems](PROBLEMS.md) · [Cheat sheet](CHEAT_SHEET.md) · [Revision](REVISION.md).

References retrieved2026-12-09: pinned CP binary-search and ternary-search sources, with exact [receipts](../research/source-checks.json); related matrix/Java source references remain in canonical lessons. Code/explanations/traces/diagrams are original. Official metadata/current access/online acceptance remain unverified; [research limits](../REFERENCES.md). Legacy mergeSort remains in SearchAlgorithms for existing examples/tests and is not counted as searching-topic completion.

[Previous: prefix/range](../06-prefix-range/README.md) · [Handbook](../README.md) · [Next: sorting](../08-sorting/README.md)

<!-- generated-chapter-index -->

## Complete subtopic index

- [Linear/iterative/recursive search and boundary invariants](01-bounds-invariants/README.md)
- [Rotated arrays, duplicate ambiguity and minimum search](02-rotated-arrays/README.md)
- [Local peaks, ternary global search and unimodality conditions](03-peaks-ternary/README.md)
- [Binary search on answers, minimum/maximum feasibility and greedy checks](04-answer-greedy/README.md)
- [Integer square roots and exponential search bracketing](05-sqrt-exponential/README.md)
- [Matrix search contracts: global order versus row/column order](06-matrix-search/README.md)

## References and evidence

Original explanations and Java implementations accompany the [attributed research references](../REFERENCES.md) and [dated source receipts](../research/source-checks.json). External metadata/access is not verified by local code or index generation. New code after the user’s testing waiver is unexecuted. [Exercises](EXERCISES.md) · [Separate answers](SOLUTIONS.md) · [Practice hints](../PRACTICE_HINTS.md).
