# Binary lifting, LCA and Euler intervals

## A — Purpose and contract

TreeIndex snapshots a proper binary-tree topology using node identity, with depth, kth ancestors, LCA, distance and Euler entry/exit. Later child edits are ignored by the snapshot. Compile with TreeTraversals.java and TreeMetrics.java from the same examples directory; their helper dependencies are retained there. A node outside the snapshot rejects.

## B — Invariant and correctness

up[j][v] is the 2^j-th ancestor, with the root’s internal ancestor fixed at itself. The recurrence up[j][v]=up[j−1][up[j−1][v]] composes two equal jumps. To find LCA, equalize depths; if vertices differ, jump both by the largest powers that keep ancestors distinct, then their parents coincide at the lowest common ancestor. A DFS assigns each subtree a contiguous half-open [tin,tout) interval, so ancestry is interval containment.

## C — State diagram

```text
2^j jump = two 2^(j-1) jumps; subtree -> [tin,tout)
```

## D — Algorithm steps

Build IDs, parents and depths iteratively. Fill the doubling table. Use explicit entry/exit DFS events for timestamps. For kth ancestor, reject negative k and return empty when k exceeds depth before jumping its bits. LCA compares ancestors from high levels down. Distance is depth(u)+depth(v)−2depth(lca).

## E — Java implementation

[Complete Java implementation](../../13-trees/examples/TreeIndex.java). New sources are generated without compilation/execution; canonical sources retain their historical status. Read declared dependencies and domains before adapting interfaces.

## F — Two normal and boundary traces

On root0 with children1,2 and children3,4 below1: LCA(3,4)=1, LCA(3,2)=0, distance(3,2)=3; kthAncestor(3,2)=0. With left-first Euler order0,1,3,4,2, subtree1 is[1,4). Boundary: kthAncestor(v,0)=v; beyond-root returns empty despite internal root self-links; LCA(v,v)=v; an outside node rejects.

## G — Baseline and optimized approaches

Parent walking takes O(height) per ancestor/LCA query and can be O(n). Binary lifting uses O(n log n) preprocessing. An Euler depth walk with repeated vertices plus RMQ can give O(1) LCA after suitable preprocessing; preorder entry/exit alone is not that repeated depth walk.

## H — Complexity

O(n log n) preprocessing/storage, O(log n) ancestor/LCA/distance and O(1) ancestry checks. Iterative topology/timestamp traversal uses O(n) work storage. Some other TreeIndex methods, such as distance-layer BFS, remain O(n) per call.

## I — Recognition

Repeated ancestor/distance queries on an unchanged tree suggest preprocessing. Euler intervals also turn rooted subtree aggregates into array ranges; HLD adds arbitrary path decomposition.

## J — Mistakes and failures

Do not conflate node values with identity, preorder intervals with the repeated-vertex Euler RMQ sequence, or root self-links with valid unbounded ancestors. Snapshot changes require rebuilding.

## K — Practice

LC236 Lowest Common Ancestor of a Binary Tree, LC1483 Kth Ancestor of a Tree Node, LC863 All Nodes Distance K in Binary Tree (40–60 minutes). Metadata/access unverified; Not Started.

## L — Worked reasoning

up[j][v] is the 2^j-th ancestor, with the root’s internal ancestor fixed at itself. The recurrence up[j][v]=up[j−1][up[j−1][v]] composes two equal jumps. To find LCA, equalize depths; if vertices differ, jump both by the largest powers that keep ancestors distinct, then their parents coincide at the lowest common ancestor. A DFS assigns each subtree a contiguous half-open [tin,tout) interval, so ancestry is interval containment.

On root0 with children1,2 and children3,4 below1: LCA(3,4)=1, LCA(3,2)=0, distance(3,2)=3; kthAncestor(3,2)=0. With left-first Euler order0,1,3,4,2, subtree1 is[1,4). 

## M — Exercises

5. Work both ordinary examples, then a boundary variant. State the numeric/domain hypotheses and compare the baseline. Use [separate exercises](../EXERCISES.md) before [answers](../SOLUTIONS.md#5-tree-indexing).

## N — Interview checks

Why jump only while ancestors differ? Jumping to the same ancestor could skip below the lowest meeting point. Why test depth for kth ancestor? Root self-links are an implementation convenience, not a valid extra ancestor.

## O — Revision and references

Review on days 1,3,7,14,30. Original derivation/manual traces. Metadata/access remain unverified. No new execution checks were run. [Validation policy](../../VALIDATION_REPORT.md).

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

This topic uses the original chapter exercises rather than assigning unrelated judge problems. Use [mixed collections](../../collections/MIXED.md) for transfer practice and [separate hints](../../PRACTICE_HINTS.md) after identifying the relevant pattern.

[Previous lesson](../04-offline-queries/README.md) · [Next lesson](../06-randomized-sampling/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
