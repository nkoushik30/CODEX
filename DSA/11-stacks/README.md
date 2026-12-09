# Chapter 11 — Stacks

Six A–O lessons cover all23 minimum topics with four standalone Java17 examples, two independent suites, nine isolated judge adapters, matched normal/boundary traces and separate exercises/answers. This is base instruction pending the final per-topic audit.

| Lesson | Scope | Source |
|---|---|---|
| [1. Stack contracts](01-stack-contracts/README.md) | ADT, fixed array, linked, ArrayDeque, overflow/underflow | [StackStructures](examples/StackStructures.java) |
| [2. Delimiters/minimum](02-delimiters-minimum/README.md) | Balanced nesting, saved Min Stack aggregates | [StackStructures](examples/StackStructures.java) |
| [3. Expressions](03-expressions/README.md) | Infix/prefix/postfix, six conversions, checked evaluation | [StackExpressions](examples/StackExpressions.java) |
| [4. Monotonic neighbors](04-monotonic-neighbors/README.md) | Increasing/decreasing candidates, four strict neighbors, spans, temperatures | [MonotonicStacks](examples/MonotonicStacks.java) |
| [5. Rectangles](05-rectangles/README.md) | Histogram and maximal binary matrix rectangle | [MonotonicStacks](examples/MonotonicStacks.java) |
| [6. Simulations/decoding](06-simulations-decoding/README.md) | Asteroid encounters, bounded nested materialization | [StackSimulations](examples/StackSimulations.java) |

```mermaid
flowchart TD
    A[Define stack meaning and empty policy] --> B[Newest unmatched state]
    B --> C[Openings or saved aggregates]
    B --> D[Pending expression operators]
    B --> E[Undominated neighbor candidates]
    B --> F[Survivors or enclosing decode frames]
    E --> G[Nearest boundaries and rectangles]
    D --> H[Validate precedence and operand order]
```

Containers/text are non-null. Fixed stack returns OptionalInt at empty and false at capacity; Min Stack throws on empty. Arrays are unchanged. Neighbors are strict and return indices. Histogram areas use long; matrix is rectangular/binary. Asteroids exclude zero and handle MIN magnitude in long. Decoder accepts ASCII letters/positive-int repetitions and bounds every materialized intermediate. Expression core accepts nonnegative long literals and binary operators only, with right-associative power and checked intermediates. Judge150 separately permits signed int literals, and394 has an explicit100000-character intermediate budget. No online acceptance is claimed.

From repository root:

```sh
mkdir -p /tmp/dsa-stacks-build
javac --release 17 -Xlint:all -Werror -d /tmp/dsa-stacks-build DSA/11-stacks/examples/*.java DSA/11-stacks/tests/*.java
java -cp /tmp/dsa-stacks-build StackChecks
java -cp /tmp/dsa-stacks-build StackExpressionChecks
```

The [full validator](../scripts/README.md) additionally isolates [nine judge interfaces](leetcode-solutions/README.md). Tests use ArrayList/rescan models, exhaustive short delimiter reduction, direct neighbor/range/rectangle scans, repeated adjacent collisions, independently generated expression trees with BigInteger values and independently generated decoding expectations. Deep iterative conversions/decoding are tested without deliberately exhausting the VM stack.

[Exercises](EXERCISES.md) · [Separate answers](SOLUTIONS.md) · [Problems](PROBLEMS.md) · [Cheat sheet](CHEAT_SHEET.md) · [Revision](REVISION.md).

References: pinned OpenJDK ArrayDeque and CP-Algorithms stack/queue material, plus expression-parsing article retrieved/read2026-12-09; [receipts](../research/source-checks.json), [research limitations](../REFERENCES.md). Code/proofs/tests are original; official current metadata/access remain unverified.

[Previous: lists](../10-linked-lists/README.md) · [Handbook](../README.md) · [Next: queues](../12-queues-deques/README.md)
