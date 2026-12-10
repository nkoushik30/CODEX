# Offline last-occurrence queries versus Mo ordering

## A — Purpose and contract

Given a fixed immutable array and all half-open range queries, return distinct counts in original query order. Sort queries by right endpoint. Also compare the canonical [Mo implementation](../../23-advanced-data-structures/examples/RangeStructures.java), which reorders both endpoints.

## B — Invariant and correctness

After processing prefix [0,r), exactly one Fenwick mark exists per distinct value, at its last occurrence before r. A value occurs in [l,r) iff that marked position is≥l. Therefore the range sum of marks equals the number of distinct values in the query. Sorting by r allows adding each array element once; storing original IDs reverses only the processing permutation.

## C — State diagram

```text
prefix r -> last occurrence marks -> sum marks in [l,r)
```

## D — Algorithm steps

Sort query IDs by r. Advance a prefix cursor: remove the previous mark of the current value, add the new mark and update the last-position map. Answer prefix(r)−prefix(l). Empty queries need no special value semantics.

## E — Java implementation

[Complete Java implementation](../examples/OfflineRandomAlgorithms.java). New sources are generated without compilation/execution; canonical sources retain their historical status. Read declared dependencies and domains before adapting interfaces.

## F — Two normal and boundary traces

[1,2,1,3] at r3 has marks at1 and2; [0,3) counts2. At r4 mark3 joins, so [1,4) counts3. Boundary: [2,2) is0 even if many marks exist elsewhere. Repeated [7,7,7] gives1 for every nonempty range. Empty input supports only empty queries.

## G — Baseline and optimized approaches

Per-query set scans are simple but cost total query lengths. Last-occurrence Fenwick gives logarithmic queries after sorting, while Mo supports a wider class of reversible window statistics at square-root movement cost. A statistic must fit the chosen sweep invariant.

## H — Complexity

O(q log q+(n+q)log n) time, O(n+q) storage under expected HashMap lookup. Each position triggers at most one removal and one insertion.

## I — Recognition

Known query lists, immutable data and a monotone processing dimension suggest offline scheduling. Query answers may be reordered internally while preserving the external order.

## J — Mistakes and failures

Do not leave marks at every duplicate occurrence. Do not answer a query before advancing to its right endpoint or emit answers in sorted processing order. Online updates invalidate this static sweep.

## K — Practice

Original distinct-query exercises compare Mo and the last-occurrence sweep. LC315 is related offline ordering practice with a different invariant. Metadata/access unverified; Not Started.

## L — Worked reasoning

After processing prefix [0,r), exactly one Fenwick mark exists per distinct value, at its last occurrence before r. A value occurs in [l,r) iff that marked position is≥l. Therefore the range sum of marks equals the number of distinct values in the query. Sorting by r allows adding each array element once; storing original IDs reverses only the processing permutation.

[1,2,1,3] at r3 has marks at1 and2; [0,3) counts2. At r4 mark3 joins, so [1,4) counts3. 

## M — Exercises

4. Work both ordinary examples, then a boundary variant. State the numeric/domain hypotheses and compare the baseline. Use [separate exercises](../EXERCISES.md) before [answers](../SOLUTIONS.md#4-offline-queries).

## N — Interview checks

Why is only the last occurrence sufficient? For a fixed right endpoint, existence in [l,r) depends solely on whether the latest occurrence is still inside the range.

## O — Revision and references

Review on days 1,3,7,14,30. Original derivation/manual traces. Metadata/access remain unverified. No new execution checks were run. [Validation policy](../../VALIDATION_REPORT.md).

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

This topic uses the original chapter exercises rather than assigning unrelated judge problems. Use [mixed collections](../../collections/MIXED.md) for transfer practice and [separate hints](../../PRACTICE_HINTS.md) after identifying the relevant pattern.

[Previous lesson](../03-monotonic-optimization/README.md) · [Next lesson](../05-tree-indexing/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
