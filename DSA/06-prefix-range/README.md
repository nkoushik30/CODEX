# Chapter 06 — Prefix Sums and Range Techniques

Six A–O lessons cover the16 required topics with executable Java17, correctness arguments, paired normal/boundary traces and separate exercise answers. Shared ArrayFamilies matrix-prefix instruction/tests remain canonical. These are base lessons pending final topic-depth/practice audit; passing tests do not imply full curriculum completion or online acceptance.

| Lesson | Scope | Java |
|---|---|---|
| [1. Prefix relations](01-prefix-relations/README.md) | Sums/suffix/running/XOR/frequencies/equilibrium | [PrefixPatterns](examples/PrefixPatterns.java), [PrefixExtensions](examples/PrefixExtensions.java) |
| [2. Products](02-prefix-products/README.md) | Checked prefixes, exact zero-aware BigInteger ranges | [PrefixExtensions](examples/PrefixExtensions.java) |
| [3. Differences](03-difference-updates/README.md) | Batched1D/2D additive updates and atomic boundary checks | [DifferenceUpdates](examples/DifferenceUpdates.java) |
| [4.2D prefixes](04-two-dimensional-prefix/README.md) | Rectangle inclusion/exclusion and endpoint translation | [ArrayFamilies](../01-arrays/examples/ArrayFamilies.java) |
| [5. Search/hashing](05-search-hashing/README.md) | Nonnegative lower bounds, signed exact-range counts | [PrefixExtensions](examples/PrefixExtensions.java), [PrefixPatterns](examples/PrefixPatterns.java) |
| [6. Sweep line](06-sweep-line/README.md) | Sparse grouped events, peak/slabs/exact union | [SweepLine](examples/SweepLine.java) |

```mermaid
flowchart LR
    A[Additive range] --> B[Static query: prefix cancellation]
    A --> C[Batched update: difference boundaries]
    C --> D[Sparse coordinates: ordered event sweep]
    B --> E[Monotone prefix: binary search]
    B --> F[Prefix equality: frequency lookup]
```

Ranges/rectangles/intervals are half-open. Inputs are non-null. Int-array sums use long; checked prefix products reject any unrepresentable required prefix. Exact product index handles zeros/signs with BigInteger and honest bit complexity. Difference boundary overflow rejects before mutation, and materialization rejects out-of-long outputs. Its checked internal representation can reject some mathematically representable final grids when a difference cell is outside long; this limitation is explicit. Sweep endpoints are arbitrary longs, and union length is BigInteger because their distance may exceed long.

Compile/test this chapter from repository root:

```sh
mkdir -p /tmp/dsa-prefix-build
javac --release 17 -Xlint:all -Werror -d /tmp/dsa-prefix-build DSA/06-prefix-range/examples/*.java DSA/06-prefix-range/tests/*.java
java -cp /tmp/dsa-prefix-build PrefixRangeChecks
java -cp /tmp/dsa-prefix-build DifferenceSweepChecks
```

The [full validator](../scripts/README.md) also runs shared matrix tests and [six isolated judge adapters](leetcode-solutions/README.md), including conventional NumArray.java. Independent oracles directly scan ranges/cells, multiply with BigInteger, count unit-interval coverage, and verify atomic failed updates. They do not mirror optimized prefix/difference/sweep state.

[Exercises](EXERCISES.md) · [Separate answers](SOLUTIONS.md) · [Problems](PROBLEMS.md) · [Cheat sheet](CHEAT_SHEET.md) · [Revision](REVISION.md).

References retrieved2026-12-09: pinned CP segment-union sweep plus related Java/matrix/hashing sources. [Exact receipts](../research/source-checks.json), [research limitations](../REFERENCES.md). All explanations/code/diagrams are original. Official LeetCode metadata/access and online acceptance remain unverified.

[Previous: sliding window](../05-sliding-window/README.md) · [Handbook](../README.md) · [Next: searching](../07-searching/README.md)

<!-- generated-chapter-index -->

## Complete subtopic index

- [Prefix/suffix sums, XOR, frequencies and equilibrium](01-prefix-relations/README.md)
- [Prefix products with zeros and exact arithmetic](02-prefix-products/README.md)
- [Difference arrays, offline range updates and two-dimensional corners](03-difference-updates/README.md)
- [Two-dimensional prefix sums and rectangle cancellation](04-two-dimensional-prefix/README.md)
- [Prefix relations with binary search and hashing](05-search-hashing/README.md)
- [Sweep line, grouped events, overlap and exact union length](06-sweep-line/README.md)

## References and evidence

Original explanations and Java implementations accompany the [attributed research references](../REFERENCES.md) and [dated source receipts](../research/source-checks.json). External metadata/access is not verified by local code or index generation. New code after the user’s testing waiver is unexecuted. [Exercises](EXERCISES.md) · [Separate answers](SOLUTIONS.md) · [Practice hints](../PRACTICE_HINTS.md).
