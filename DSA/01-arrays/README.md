# Chapter01 — Arrays

An array stores fixed-length indexed positions. Algorithms use these positions as an iteration order, a place to compact data, a value's home, a partition boundary or a coordinate in a matrix. Before choosing one, state whether the task needs a subarray or subsequence, whether original indices/order must survive, whether mutation is allowed, and which numeric states can overflow.

This chapter's detailed lessons form the following learning route. Read a concept, trace its invariant, implement the method, compare against a simple oracle, then attempt the separate problems before opening complete answers. The examples target Java17; local execution evidence is recorded in the handbook validation report. Topic coverage remains subject to the explicit editorial/metadata gaps in the ledger rather than inferred from folder existence.

## Detailed lesson route

| Step | Lesson | What you learn |
|---:|---|---|
| 01 | [Array foundations and contracts](01-array-foundations/README.md) | Representation, dynamic versus fixed storage, counts, duplicates, missing values, compaction and stable rearrangement. |
| 02 | [Reversal and rotation](02-reversal-rotation/README.md) | Symmetric swaps, normalized offsets and three alternative rotation approaches. |
| 03 | [Partition and selection](03-partition-selection/README.md) | Predicate boundaries, stable versus unstable results, DNF and deterministic/randomized quickselect. |
| 04 | [Majority voting](04-voting/README.md) | Cancellation proofs, strict thresholds and generalized candidate verification. |
| 05 | [Subarray extrema](05-subarray-extrema/README.md) | Sum/product endpoint states, signs/zeros, bounds and tie-aware reconstruction. |
| 06 | [Closed intervals](06-intervals/README.md) | Merge/insert/intersect, endpoint semantics and ownership-preserving output. |
| 07 | [Products and trapped water](07-products-and-water/README.md) | Prefix/suffix decomposition, exact signed-long handling and wall-boundary methods. |
| 08 | [Cyclic placement and permutation](08-cyclic-and-permutation/README.md) | Bounded homes, missing positives, duplicate-safe swaps and lexicographic successors. |
| 09 | [Matrix algorithms](09-matrices/README.md) | Shape validation, spiral values/coordinates, rotation, two search contracts and prefix rectangles. |

## Choose by contract

| Question | Candidate method | Assumption to verify |
|---|---|---|
| Need all arbitrary-key frequencies? | Map counts | Memory for distinct keys and hashing costs. |
| Keep a stable meaningful prefix? | Compaction | Returned logical length, not physical array shrinkage. |
| Only classify sides? | Predicate partition | Whether instability is acceptable. |
| Only labels0,1,2? | DNF or counting | Validate domain before classifying. |
| Only one rank rather than full order? | Quickselect | Rank convention, mutation and expected/worst-case bound. |
| Strict majority threshold? | Voting plus verification | A survivor is not automatically a qualifying answer. |
| Contiguous maximum sum/product? | Endpoint DP | Nonempty semantics, negative factors and numeric range. |
| Static repeated rectangle sums? | 2D prefix | Immutable snapshot, half-open endpoints and checked arithmetic. |

## Source and mutation map

| Source | Main contents | Mutation |
|---|---|---|
| [ArrayBasics.java](examples/ArrayBasics.java) | Counts, trusted/checked missing0..n, masks, compaction and copied/in-place partitions | Each method documents whether it writes input. |
| [ArrayAlgorithms.java](examples/ArrayAlgorithms.java) | Reversal/rotation, Kadane, DNF, exact exclusion products, two quickselect variants | Most transforms/selectors mutate; reverseCopy preserves. |
| [ArrayFamilies.java](examples/ArrayFamilies.java) | Voting, missing homes, permutations, intervals, water, matrices and max-sum boundaries | Interval/copy outputs preserve; cyclic/next-permutation/square rotation mutate. |
| [Judge adapters](leetcode-solutions/README.md) | Self-contained classes per problem | Separate compile directories; current official constraints/acceptance remain unverified. |

Three original suites support the core examples: [array basics](tests/ArrayBasicsChecks.java), [family methods](tests/ArrayFamiliesChecks.java) and [exact product boundaries](tests/ProductExceptSelfChecks.java). Additional reversal/rotation/selection tests are in [core checks](../tests/CorePatternsChecks.java). Run `DSA_JAVA_HOME=/path/to/jdk17 bash DSA/scripts/verify.sh` from the repository root.

## Practice and revision

[Chapter problem candidates](PROBLEMS.md) · [Separate complete solutions](SOLUTIONS.md) · [Cheat sheet](CHEAT_SHEET.md) · [Revision prompts](REVISION.md) · [Coverage ledger](../TOPIC_COVERAGE_MATRIX.md)

Worked examples are local executions and original explanations; none is a claim of an accepted LeetCode submission. Official metadata/access remains unverified where the source was unreachable. [Shared references and receipts](../REFERENCES.md).

[Previous chapter: foundations](../00-foundations/README.md) · [Main handbook](../README.md) · [Next chapter: strings](../02-strings/README.md)

<!-- generated-chapter-index -->

## Complete subtopic index

- [Array contracts: representation, counting and rearrangement](01-array-foundations/README.md)
- [Reversal and rotation: preserve a permutation of positions](02-reversal-rotation/README.md)
- [Predicate partition, Dutch National Flag and quickselect](03-partition-selection/README.md)
- [Majority voting and Misra–Gries candidate reduction](04-voting/README.md)
- [Maximum-sum and maximum-product contiguous subarrays](05-subarray-extrema/README.md)
- [Closed intervals: merge, insert and intersect](06-intervals/README.md)
- [Exclusion products and trapped water: prefix information versus two boundaries](07-products-and-water/README.md)
- [Cyclic placement and next permutation](08-cyclic-and-permutation/README.md)
- [Matrix traversal, rotation, search and two-dimensional prefixes](09-matrices/README.md)

## References and evidence

Original explanations and Java implementations accompany the [attributed research references](../REFERENCES.md) and [dated source receipts](../research/source-checks.json). External metadata/access is not verified by local code or index generation. New code after the user’s testing waiver is unexecuted. [Exercises](EXERCISES.md) · [Separate answers](SOLUTIONS.md) · [Practice hints](../PRACTICE_HINTS.md).
