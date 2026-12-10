# Lowest common ancestors, distances, distance-K sets and burning time

## A — Purpose and contract

TreeIndex captures a proper binary tree's topology at construction. It retains node identities and ignores later child-link edits. Queries with an outsider or null node reject, even if its value equals a member's value. Depth and distance count edges. kthAncestor(node,0) returns that node; k greater than its depth returns empty, and negative k rejects. Distance-K results follow the original root-BFS snapshot order. Burning spreads simultaneously through every neighbor at one time unit per edge.

## B — Invariant and correctness

Parent links define unique ancestor chains. Their deepest common node is the LCA. Align depths with binary jumps; if the nodes coincide, return that node. Otherwise inspect jumps from largest to smallest, lifting both only when their jump ancestors differ. This keeps both below their LCA until their parents coincide. Distance is depth(u)+depth(v)−2*depth(LCA): the shared root-path segment cancels. BFS through captured parent/left/right edges gives shortest distances from any source. Distance-K selects one layer; burning time is the maximum distance.

## C — Model

```text
sample values in BFS order: 1 2 3 4 5 6
parent values:             1 1 1 2 2 3  (root self internally)
edge depths:               0 1 1 2 2 2
LCA(4,5)=2; LCA(4,6)=1; distance(4,6)=4
from2: distances [1,0,2,1,1,3]; K2 -> [3]
```

## D — Steps

Validate ownership and capture BFS IDs, parent/left/right/depth arrays. Precompute binary ancestors and Euler intervals as described in the next lesson. Resolve query identities before accessing arrays. LCA aligns depths and climbs highest differing ancestors. Distance uses a long intermediate before checked int conversion. K/burning queries use FIFO and mark at enqueue. The root's self-parent is already visited, so it cannot create a loop.

## E — Complete Java

[TreeIndex.java](../examples/TreeIndex.java) and [TreeIndexChecks.java](../tests/TreeIndexChecks.java). Independent oracles walk actual parent chains and BFS all node pairs. Tests include equal payloads, later topology edits, outsider/negative-K rejection and a 20000-node chain. Adapters [236](../leetcode-solutions/236/Solution.java), [863](../leetcode-solutions/863/Solution.java) and [2385](../leetcode-solutions/2385/Solution.java) use the snapshot engine. 2385 resolves its unique judge value to a node; the core accepts identities.

## F — Normal and boundary dry runs

Normal LCA(4,6): both depths are2. Their two-step ancestors are root, so do not lift at that bit. Parents2/3 differ; lift to2/3, then return parent1. LCA(4,5) returns their already-common parent2. Distance(4,6)=2+2−0=4. Boundary LCA(2,4) aligns4 upward to2 and returns2; LCA(4,4)=4 and distance(4,4)=0. Equal-valued distinct siblings still have their parent as LCA.

Normal distance-K from2 has distances [1,0,2,1,1,3] in original root-BFS order; K2 returns3. Boundary K0 returns the source, K≥n returns empty, negative K rejects. Burning from4 visits layers {4},{2},{1,5},{3},{6}, taking4 units. A singleton burns in0; an empty snapshot has no valid source. Later child edits do not change these captured answers.

## G — Approaches

For a single LCA query, parent-chain intersection or a presence-aware recursive search can take O(n). Preprocessing pays O(n log n) for repeated cheap queries. A parent-chain oracle is deliberately simpler. Distance-K can use blocked-parent DFS, but BFS directly expresses shortest layers. Burning from an internal source needs upward and downward edges, so root depth alone is insufficient.

## H — Complexity

Construction O(n log n) time/space, including the jump table and validated capture. LCA/kth/distance O(log n); identity lookup is expected O(1). Each K or burning query takes O(n) time and O(n) distance/queue workspace, plus returned K nodes. This implementation does not precompute every eccentricity. It stores O(n) member references and never consults mutable child fields after capture.

## I — Recognition

Repeated ancestor/distance queries justify indexing. Spread from an arbitrary node requires bidirectional parent/child access. “Lowest” means deepest ancestor, not smallest value. If queries must reflect structural edits, rebuild the snapshot or choose a dynamic-tree algorithm.

## J — Common mistakes

Do not compare payloads for membership, omit depth alignment, return a partial LCA when one node is absent, walk only downward from an internal burning source, or advertise K queries as logarithmic. Use wide intermediate distance arithmetic. State whether the index follows mutations; this one explicitly does not.

## K — Practice

Must Do [236.LCA](https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-tree/), [863.Distance K](https://leetcode.com/problems/all-nodes-distance-k-in-binary-tree/) and [2385.Infection time](https://leetcode.com/problems/amount-of-time-for-binary-tree-to-be-infected/), reported Medium. Estimate35–50minutes each. Metadata/access remain unverified; learner status Not Started.

## L — Worked task

Starting at leaf4, the furthest node is6 through4→2→1→3→6, so burning takes4 units. The root's maximum depth is3 nodes or2 edges, which answers a different question. For863, K2 from2 returns3; nodes4/5 are only one edge away.

## M — Exercises

1. Trace LCA(4,6), LCA(2,4), LCA(4,4) and outsider rejection; derive distances.
2. Enumerate burning layers and K sets from2/4, then edit original child links and verify snapshot behavior. [Answers](../RELATION_SOLUTIONS.md#4-ancestor-and-distance-index).

## N — Interview checks

Why align first? Equal depths permit synchronized jumps below the common ancestor. Why root self-parent internally? It makes every table lookup defined; the public kth depth check still returns absence for overshoot. Why max distance for burning? Simultaneous unit spread reaches exactly one BFS layer per unit. Why identities? Values need not be unique.

## O — Revision and references

Retrieved/read pinned CP-Algorithms binary lifting on2026-12-09. It supports both ancestor tests and depth-alignment variants. The Java snapshot/iterative construction is original. TreeIndexChecks passed771,293 independent assertions. [Receipt](../../research/source-checks.json), [references](../../REFERENCES.md). No online acceptance is claimed.

[Chapter](../README.md) · [Exercises](../RELATION_EXERCISES.md) · [Separate answers](../RELATION_SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [236. Lowest Common Ancestor of a Binary Tree](https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-tree/) | Medium | Tree, Depth-First Search, Binary Tree, Lowest Common Ancestor, Binary Lifting | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#236) | Not Started |
| [2385. Amount of Time for Binary Tree to Be Infected](https://leetcode.com/problems/amount-of-time-for-binary-tree-to-be-infected) | Medium | Tree, Depth-First Search, Breadth-First Search, Hash Table, Binary Tree | Recommended | 40 min | [Three prompts](../../PRACTICE_HINTS.md#2385) | Not Started |
| [863. All Nodes Distance K in Binary Tree](https://leetcode.com/problems/all-nodes-distance-k-in-binary-tree) | Medium | Tree, Depth-First Search, Breadth-First Search, Hash Table, Binary Tree | Recommended | 40 min | [Three prompts](../../PRACTICE_HINTS.md#863) | Not Started |

[Previous lesson](../13-tree-transformations/README.md) · [Next lesson](../15-euler-binary-lifting/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
