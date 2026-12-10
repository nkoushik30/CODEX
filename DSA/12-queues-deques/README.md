# Chapter 12 — Queues and Deques

Five A–O lessons cover15 required topics with original Java17 sources, shared canonical sliding-window code, independent models, paired traces and separate exercises/answers. Base instruction remains subject to final audit.

| Lesson | Topics | Complete implementation |
|---|---|---|
| [FIFO representations](01-fifo-representations/README.md) | Queue/FIFO, shifting array, linked ends, circular queue | [QueueStructures](examples/QueueStructures.java) |
| [Deques/adapters](02-deques-adapters/README.md) | Both ends, queue using stacks, stack using queue | [QueueStructures](examples/QueueStructures.java) |
| [Priority/stream/scheduling](03-priority-stream-scheduling/README.md) | Priority queue, first unique stream, nonpreemptive policy | [QueueApplications](examples/QueueApplications.java) |
| [Monotonic windows](04-monotonic-windows/README.md) | Expiry/dominance, sliding maximum/minimum | [Canonical WindowApplications](../05-sliding-window/examples/WindowApplications.java) |
| [BFS frontiers](05-breadth-first-frontiers/README.md) | Unit graph and simultaneous multi-source/grid BFS | [QueueBfs](examples/QueueBfs.java) |

```mermaid
flowchart TD
    A[Define which item leaves next] --> B[Oldest: FIFO]
    A --> C[Smallest key: priority queue]
    B --> D[Array, linked ends or circular storage]
    B --> E[Distance layers and simultaneous sources]
    D --> F[Deque: expire front, dominate back]
    C --> G[Admit ready tasks then select policy minimum]
```

Non-null inputs; all core int payloads are valid with OptionalInt absence. Bounded offers fail without changes. Capacity0 is both empty/full. Two-stack queue costs are amortized; one-queue stack push is linear. Task arrival≥0,duration>0,IDs unique,completion checked; priority ties are duration/arrival/id and running tasks are not preempted. BFS edges are unit weight and unreachable distance−1. Grid is rectangular/binary; no zeros means all−1. Shared window width must be1..n.

```sh
mkdir -p /tmp/dsa-queues-build
javac --release 17 -Xlint:all -Werror -d /tmp/dsa-queues-build DSA/12-queues-deques/examples/*.java DSA/12-queues-deques/tests/*.java
java -cp /tmp/dsa-queues-build QueueChecks
java -cp /tmp/dsa-queues-build QueueBfsChecks
```

Run from repository root. Independent models scan sequences, stream prefixes and ready tasks, compare graph distances with Floyd-Warshall/source minima and grid distances with direct Manhattan scans. The [full validator](../scripts/README.md) isolates five new judge interfaces and existing shared239. No online acceptance is claimed.

[Exercises](EXERCISES.md) · [Separate answers](SOLUTIONS.md) · [Problems](PROBLEMS.md) · [Cheat sheet](CHEAT_SHEET.md) · [Revision](REVISION.md).

Pinned OpenJDK deque/list/priority queue and CP minimum-queue/BFS sources: [receipts](../research/source-checks.json). The BFS lesson documents a same-end push/pop issue in the pinned article's Java illustration and tests the FIFO counterexample; original code uses addLast/removeFirst. Official metadata/access remain unverified.

[Previous: stacks](../11-stacks/README.md) · [Handbook](../README.md) · [Next: trees](../13-trees/README.md)

<!-- generated-chapter-index -->

## Complete subtopic index

- [FIFO queues: shifting arrays, linked ends and circular reuse](01-fifo-representations/README.md)
- [Double-ended queues, a queue from two stacks and a stack from one queue](02-deques-adapters/README.md)
- [FIFO candidates, priority queues and a nonpreemptive scheduling policy](03-priority-stream-scheduling/README.md)
- [Monotonic queues: expiry at the front, dominance at the back](04-monotonic-windows/README.md)
- [FIFO frontiers and simultaneous multi-source breadth-first search](05-breadth-first-frontiers/README.md)

## References and evidence

Original explanations and Java implementations accompany the [attributed research references](../REFERENCES.md) and [dated source receipts](../research/source-checks.json). External metadata/access is not verified by local code or index generation. New code after the user’s testing waiver is unexecuted. [Exercises](EXERCISES.md) · [Separate answers](SOLUTIONS.md) · [Practice hints](../PRACTICE_HINTS.md).
