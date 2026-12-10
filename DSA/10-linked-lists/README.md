# Chapter 10 — Linked Lists

Seven A–O lessons cover the26 required topics with original Java17 structures/algorithms/manual caches, identity/restoration proofs, paired traces, independent models and separate exercises/answers. This is base instruction pending final per-topic audit. Node identity, ownership and mutation policies are part of correctness, not optional implementation details.

| Route | Scope | Complete Java |
|---|---|---|
| [1. Nodes/structures](01-node-structures/README.md) | Singly/doubly/circular, insertion/deletion/get, dummies/sentinels | [ListStructures](examples/ListStructures.java), [ListAlgorithms](examples/ListAlgorithms.java) |
| [2. Reversal/cycles](02-reversal-cycles/README.md) | Iterative/recursive reverse, middle, Floyd entry, identity intersection | [ListAlgorithms](examples/ListAlgorithms.java) |
| [3. Sorted merges](03-sorted-merges/README.md) | Stable2way/K-way frontier merge, linked merge sort | [ListAlgorithms](examples/ListAlgorithms.java) |
| [4. Rearrangements](04-rearrangements/README.md) | Nth removal, K-groups, restored palindrome, rotate/reorder | [ListAlgorithms](examples/ListAlgorithms.java) |
| [5. Topology/copies](05-topology-copies/README.md) | Multilevel DFS flatten, identity-map/interleaved random copy | [ListCopies](examples/ListCopies.java) |
| [6. Manual LRU](06-lru/README.md) | Key map+doubly sentinel recency | [ListCaches](examples/ListCaches.java) |
| [7. Manual LFU](07-lfu/README.md) | Frequency buckets, LRU ties, tracked minimum | [ListCaches](examples/ListCaches.java) |

```mermaid
flowchart TD
    A[Define node identity and ownership] --> B[Finite, circular or random/child topology]
    B --> C[State links, sentinels and size invariant]
    C --> D[Save overwritten successors and relink]
    D --> E[Verify identities, termination and restoration]
    C --> F[Cache map plus known-node constant-time edits]
```

Array/list containers are non-null; null heads represent empty chains where documented. Most destructive transforms trust finite acyclic chains; sorted merges additionally require sorted, disjoint inputs. cycleEntry accepts cycles and middle rejects them. Recursive reversal is bounded learning; iterative reversal handles long chains. Palindrome restores exact next links on normal completion. Random-copy map validates internal random membership; interleaving trusts that domain and temporarily mutates/restores source. Flatten trusts unique acyclic next/child ownership and repairs previous links. Cache APIs accept every int payload with OptionalInt absence; capacities≥0, cap0empty, frequency increments checked. Diagnostic snapshots have their own O(n) costs.

From repository root:

```sh
mkdir -p /tmp/dsa-lists-build
javac --release 17 -Xlint:all -Werror -d /tmp/dsa-lists-build DSA/10-linked-lists/examples/*.java DSA/10-linked-lists/tests/*.java
java -cp /tmp/dsa-lists-build ListAlgorithmChecks
java -cp /tmp/dsa-lists-build ListStructureChecks
java -cp /tmp/dsa-lists-build ListCopyChecks
java -cp /tmp/dsa-lists-build ListCacheChecks
```

The [full validator](../scripts/README.md) also isolates [fifteen conventional adapters](leetcode-solutions/README.md), with problem-specific random/multilevel Node fixtures and existing ListNode fixtures. Oracles use node-reference arrays, independent identity sets/DFS, ArrayList models and slow timestamp/recency cache policies. They verify exact restoration, clone disjointness, backward links and eviction semantics, not just final values. No online acceptance is claimed.

[Exercises](EXERCISES.md) · [Separate answers](SOLUTIONS.md) · [Problems](PROBLEMS.md) · [Cheat sheet](CHEAT_SHEET.md) · [Revision](REVISION.md).

References retrieved2026-12-09: pinned OpenJDK LinkedList/IdentityHashMap/PriorityQueue plus shared Floyd/linked-map sources; [exact receipts](../research/source-checks.json), [research limits](../REFERENCES.md). JDK node designs differ from our teaching sentinels; code/proofs/traces are original. Official current LeetCode metadata/access remain unverified.

[Previous: recursion](../09-recursion-divide-conquer/README.md) · [Handbook](../README.md) · [Next: stacks](../11-stacks/README.md)

<!-- generated-chapter-index -->

## Complete subtopic index

- [Singly, doubly and circular lists: nodes, sentinels, insertion and deletion](01-node-structures/README.md)
- [Reversal, midpoint, Floyd cycle entry and identity intersection](02-reversal-cycles/README.md)
- [Stable two-list/K-list merging and linked merge sort](03-sorted-merges/README.md)
- [Nth removal, K-group reversal, restored palindrome, rotation and reorder](04-rearrangements/README.md)
- [Flattening multilevel links and deep-copying random pointers](05-topology-copies/README.md)
- [Manual LRU cache: keyed lookup plus doubly linked recency](06-lru/README.md)
- [Exact LFU cache: frequency buckets with LRU ties and constant-time promotion](07-lfu/README.md)

## References and evidence

Original explanations and Java implementations accompany the [attributed research references](../REFERENCES.md) and [dated source receipts](../research/source-checks.json). External metadata/access is not verified by local code or index generation. New code after the user’s testing waiver is unexecuted. [Exercises](EXERCISES.md) · [Separate answers](SOLUTIONS.md) · [Practice hints](../PRACTICE_HINTS.md).
