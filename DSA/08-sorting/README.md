# Chapter 08 — Sorting

Eight A–O lessons cover the25 required topics: elementary/comparison/distribution sorts, partition contracts, stability/space/adaptation, pair counting, Java APIs, selection and shared cyclic placement. Sources target Java17 with paired normal/boundary traces, independent tests and separate exercise answers. These are base lessons pending final audit; no online acceptance is claimed.

| Route | Scope | Complete Java |
|---|---|---|
| [1. Elementary/Shell](01-elementary-shell/README.md) | Bubble, selection, insertion, halving gaps | [SortingAlgorithms](examples/SortingAlgorithms.java) |
| [2. Merge/stability](02-merge-stability/README.md) | Int/generic stable merge, buffers, ordered-halves adaptation | [SortingAlgorithms](examples/SortingAlgorithms.java) |
| [3. Quicksort/partitions](03-quick-partitions/README.md) | Lomuto, Hoare, equal bands, seeded random pivots, bounded stack | [PartitionSorts](examples/PartitionSorts.java) |
| [4. Heap](04-heap-sort/README.md) | Bottom-up heap and sorted suffix | [SortingAlgorithms](examples/SortingAlgorithms.java) |
| [5. Distribution](05-distribution-sorts/README.md) | Guarded counting, signed radix, bounded real buckets | [DistributionSorts](examples/DistributionSorts.java) |
| [6. Pair counts](06-order-pair-counts/README.md) | Inversions/reverse pairs, original-index preservation | [OrderPairCounts](examples/OrderPairCounts.java) |
| [7. Java/choice](07-java-selection/README.md) | Arrays/List/Collections, comparators, mutable/stable contracts | [JavaSortLab](examples/JavaSortLab.java) |
| [8. Cyclic](08-cyclic-patterns/README.md) | Restricted value→position mapping and duplicate failure policy | [ArrayFamilies](../01-arrays/examples/ArrayFamilies.java) |

```mermaid
flowchart TD
    A[Choose sort from requirements] --> B[Stability and identity]
    A --> C[Memory and worst-case work]
    A --> D[Key range and distribution]
    A --> E[Existing runs and comparator cost]
    B --> F[Verify both ordering and permutation]
```

All arrays non-null. Sorts mutate input except pair counts, which clone it. Input mutation is distinct from O(1) workspace. Generic stable merge uses a non-null consistent comparator. Counting has a caller-supplied range budget; buckets require finite0≤x<1 and positive bucket count, including Java signed-zero ordering. Random three-way quicksort has expected bounds under the pivot model and quadratic worst-case time; all quicksort variants recurse only into the smaller side to bound stack. Cyclic placement range-validates before swaps but duplicate detection can leave partial mutation; total workspace is O(1), with no invented membership prevalidation.

From repository root:

```sh
mkdir -p /tmp/dsa-sorting-build
javac --release 17 -Xlint:all -Werror -d /tmp/dsa-sorting-build DSA/08-sorting/examples/*.java DSA/08-sorting/tests/*.java
java -cp /tmp/dsa-sorting-build SortingChecks
java -cp /tmp/dsa-sorting-build PartitionPairChecks
```

The [full validator](../scripts/README.md) also runs canonical cyclic tests, now including all permutations through6, out-of-range pre-mutation rejection and an allowed duplicate partial-mutation fixture. [Two isolated judge adapters](leetcode-solutions/README.md) implement efficient sorting/reverse pairs. Tests compare every sort with Arrays.sort, inspect key-only record stability, validate regional partitions/permutations, enumerate pair predicates and cover numeric/domain limits. Legacy SearchAlgorithms.mergeSort remains for existing examples/core tests; it is not counted twice as a new implementation here.

[Exercises](EXERCISES.md) · [Separate answers](SOLUTIONS.md) · [Practice](PROBLEMS.md) · [Cheat sheet](CHEAT_SHEET.md) · [Revision](REVISION.md).

Nine reference snapshots retrieved/read2026-12-09: pinned Princeton Quick/Quick3way/Merge/Heap and OpenJDK17 Arrays/DualPivotQuicksort/TimSort/List/Collections. [Unique receipts](../research/source-checks.json), [research limits](../REFERENCES.md). Specification stability is distinguished from version-specific algorithms. Code/proofs/traces/diagrams are original. Official LeetCode metadata/access/online acceptance remain unverified.

[Previous: searching](../07-searching/README.md) · [Handbook](../README.md) · [Next: recursion](../09-recursion-divide-conquer/README.md)

<!-- generated-chapter-index -->

## Complete subtopic index

- [Bubble, selection, insertion and halving-gap Shell sort](01-elementary-shell/README.md)
- [Merge sort, observable stability, workspace and adaptation](02-merge-stability/README.md)
- [Quicksort, Lomuto/Hoare/three-way partitions and random pivots](03-quick-partitions/README.md)
- [Heap sort and constant-workspace worst-case bounds](04-heap-sort/README.md)
- [Counting, signed radix and bounded-domain bucket sorting](05-distribution-sorts/README.md)
- [Merge-based inversion and reverse-pair counting](06-order-pair-counts/README.md)
- [Java sorting APIs, comparators, stability and algorithm choice](07-java-selection/README.md)
- [Cyclic placement as a bounded-domain sorting pattern](08-cyclic-patterns/README.md)

## References and evidence

Original explanations and Java implementations accompany the [attributed research references](../REFERENCES.md) and [dated source receipts](../research/source-checks.json). External metadata/access is not verified by local code or index generation. New code after the user’s testing waiver is unexecuted. [Exercises](EXERCISES.md) · [Separate answers](SOLUTIONS.md) · [Practice hints](../PRACTICE_HINTS.md).
