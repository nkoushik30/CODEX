# Java sorting APIs, comparators, stability and algorithm choice

## A — Purpose and contract

Use library sorts for production unless a task specifically asks for an algorithm. Arrays.sort(int[]) mutates primitive values; Arrays.sort(T[],Comparator), List.sort and Collections.sort sort object/list elements under ordering contracts. Object/list sorts guarantee stability for comparator-equal elements. Mutable does not mean resizable: Arrays.asList is fixed-size but settable and can be sorted; List.of is immutable and sort throws.

## B — Invariant and correctness

Comparator must define consistent antisymmetric/transitive ordering; equality0 denotes one sorting equivalence class. Integer subtraction can overflow and violate order, so use Integer.compare/comparingInt. A key-only comparator plus stable sorting retains original order within ties. Adding a secondary key changes the order relation and is different from preserving original ties. Null requires a comparator policy such as nullsFirst; immutable records with primitive keys are convenient test payloads.

## C — Model

```text
[(2,0),(1,1),(2,2),(1,3)] by key only
->[(1,1),(1,3),(2,0),(2,2)] stable identities
primitive int[] has no observable separate identity for equal values
```

## D — Steps

Choose primitive/object/list API, ascending/descending comparator, tie/null policy and mutation expectation. Comparator overloads do not accept int[]; use boxed objects when comparator semantics require them or a task-specific primitive routine. OpenJDK17 primitive path uses a DualPivotQuicksort hybrid with insertion/merge/heap components; object default includes TimSort, and Collections.sort delegates List.sort. Treat these as pinned implementation observations, while stability requirements are API contracts.

## E — Complete Java

[JavaSortLab.java](../examples/JavaSortLab.java) demonstrates key-only records, MIN/MAX-safe comparators, reversed/secondary order, null policy and sortable fixed-size list. [SortingChecks.java](../tests/SortingChecks.java) verifies observable stability and immutable-list rejection. Pinned OpenJDK Arrays/DualPivotQuicksort/TimSort/List/Collections docs/code were retrieved/read; [receipts](../../research/source-checks.json).

## F — Normal and boundary dry runs

Normal records from the diagram sort with earlier equal indices retained. Tricky keys MAX and MIN: comparator Integer.compare correctly puts MIN first; subtracting MAX−MIN would overflow and can claim the opposite. A fixed Arrays.asList(3,1,2) sorts to[1,2,3] because set is supported; Collections.sort(List.of(3,1,2)) throws UnsupportedOperationException. Nullable[Entry(1,0),null] with nullsFirst puts null first; an unspecified non-null comparator would not support that input.

## G — Approaches

Select insertion for tiny/nearly sorted runs, stable merge/library object sort for stable payloads, heap for O(1) workspace and worst bound, random3way for duplicates/ordinary comparison speed, counting/radix for their stated key domains, and buckets only with justified distribution assumptions. Library hybrids combine methods; no single textbook label describes every branch. Specialized selection avoids fully sorting if only a rank is required.

## H — Complexity

Comparison sorting worst O(n log n) is the typical efficient target; include comparator evaluation cost and library implementation/workspace distinctions. Pinned OpenJDK17 int path includes depth-limited heap fallback, unlike our worst-quadratic teaching quicksort. TimSort is stable/adaptive with O(n log n) worst and linear-run benefits, using temporary reference storage. Actual List implementation may override sort; stable API semantics persist. Copying to preserve caller data costs O(n).

## I — Recognition

Determine n, key range/distribution, existing order, stability, mutation, memory and worst-case needs. A dataset of records with equal primary keys is a different contract from unlabelled ints. Standard-library guarantees should be read separately from version-specific implementation notes.

## J — Common mistakes

Do not claim object stability from primitive duplicates alone, use subtracting comparators, sort immutable lists, assume Arrays.asList resizable, confuse a secondary-key order with stability, or describe every Java primitive sort as the same textbook quicksort. Source observations are not universal JVM algorithm promises.

## K — Practice

[912. Sort an Array](https://leetcode.com/problems/sort-an-array/) (reported Medium), [179. Largest Number](https://leetcode.com/problems/largest-number/) (Medium), [56. Merge Intervals](https://leetcode.com/problems/merge-intervals/) (Medium). Official metadata/access unverified. Must Do912, Recommended179/56;35–45 minutes; Not Started.179 requires a concatenation-order proof, not ordinary numeric descending order.

## L — Worked task

Sort appointments by start while preserving arrival order for equal starts. A key-only comparingInt plus stable object/list sort satisfies that relation. If the task instead requires earlier end as a tie-break, thenComparingInt(end) defines a new desired ordering. Neither case is solved by sorting primitive start values alone because associated records would be lost.

## M — Exercises

1. Verify key-only stable order with original identities and test safe extreme/null comparators.
2. Compare mutable fixed-size and immutable lists, then choose algorithms for narrow-range, nearly-sorted, low-memory and stable-record workloads. [Answers](../SOLUTIONS.md).

## N — Interview checks

Is Collections.sort stable? Yes, while implementation can vary through List.sort. Does a fixed-size list prohibit sorting? Not if replacement is supported. Are comparator ties same as equals? Not necessarily. Are algorithm notes permanent API promises? Distinguish the specification from implementation notes.

## O — Revision and references

Read contracts, state tie/memory/mutation policy and justify selection. Nine sorting reference snapshots retrieved2026-12-09; [exact receipts](../../research/source-checks.json). Examples/selection reasoning original.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Solutions](../SOLUTIONS.md) · [Handbook](../../README.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [179. Largest Number](https://leetcode.com/problems/largest-number/) | Medium | Greedy, Array, String, Sorting | Recommended | 40 min | [Three prompts](../../PRACTICE_HINTS.md#179) | Not Started |
| [169. Majority Element](https://leetcode.com/problems/majority-element/) | Easy | Array, Hash Table, Divide and Conquer, Counting, Sorting, Boyer-Moore Voting | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#169) | Not Started |
| [56. Merge Intervals](https://leetcode.com/problems/merge-intervals/) | Medium | Array, Sorting, Quick Sort | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#56) | Not Started |

[Previous lesson](../06-order-pair-counts/README.md) · [Next lesson](../08-cyclic-patterns/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
