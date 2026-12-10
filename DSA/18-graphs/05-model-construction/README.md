# Graph terminology and immutable multigraph construction

## A — Contract and terminology

A vertex is an entity; an edge is a relation. Directed edges have a source and destination; undirected edges have two incidences. Edge weights describe costs, while an unweighted algorithm counts edges regardless of stored weight. A walk may repeat vertices/edges, a simple path does not repeat vertices, and a cycle closes a nontrivial route. Connectedness in undirected graphs differs from strong/weak directed connectivity. A DAG is directed and acyclic; a forest is undirected and acyclic.

GraphCore accepts n≥0, vertices0..n-1 and a copied edge list. Parallel edges and self-loops are retained. It is immutable; returned neighbors and edges are unmodifiable. Every algorithm states whether it requires directed or undirected input.

## B — Invariant and correctness

Construction assigns each input edge a stable ID. Directed edges create one arc; undirected edges create two with the same ID, even for a self-loop. Each adjacency row therefore represents exactly all outgoing incidences. Freezing rows and the outer list prevents later caller edits from altering topology. Endpoint checks occur during construction before a usable object is returned.

## C — Representation

```text
undirected edges id0:(0,1), id1:(0,1), id2:(1,1)
row0: (to1,id0),(to1,id1)
row1: (to0,id0),(to0,id1),(to1,id2),(to1,id2)
arc-count matrix: [[0,2],[2,2]]
```
Matrix values are incidence counts, not weights or a minimum-distance matrix.

## D — Algorithm steps

Allocate n mutable rows, validate endpoints and append arcs in input order. Snapshot every row, outer list and edge list. Expose vertices/directed/edges/neighbors. `matrix` counts arcs into a fresh long matrix; `reverse` swaps directed endpoints and preserves weights/order. Undirected reverse returns the same safe immutable object.

## E — Executable Java

[GraphCore.java](../examples/GraphCore.java) constructor, Edge/Arc records, matrix and reverse. [GraphCoreChecks.java](../tests/GraphCoreChecks.java) validates input snapshots, immutable lists, multiplicities and loop conventions. Compile all graph examples/tests together with Java17, or compile GraphCore.java alone for its main.

## F — Normal and edge traces

Normal undirected two parallel0–1 edges create two arcs per row and matrix off-diagonal2. Adding a loop at1 contributes two diagonal incidences; degree1 becomes4. Edge empty n3 creates three isolated vertices and all-zero3×3 matrix. Directed0→1 reverse has1→0 only; an endpoint outside0..n-1 throws.

## G — Approach comparison

An edge list is compact and ideal for scanning all edges, e.g.Bellman–Ford/Kruskal, but neighbor queries scan E without an index. Adjacency lists use O(V+E) storage and enumerate neighbors by degree. A matrix uses O(V²) and constant-time pair lookup but must define parallel-edge aggregation and absent-edge values. A boolean matrix loses multiplicity/weights.

## H — Complexity

Construction/reverse O(V+E) time/storage; undirected incidence count is2E. Neighbors lookup O(1), iteration O(degree). Matrix materialization O(V²+E) time/O(V²) result storage. List snapshots are shallow but contain immutable records. Object allocation limits can be reached before representational integer bounds.

## I — Recognition

Choose direction, edge multiplicity, loop policy and weight domain before selecting an algorithm. A grid can be an implicit graph whose edges are generated on demand. A location may be only part of a state when keys, parity or resources affect future moves.

## J — Failure modes

Do not call adjacency matrix counts shortest distances, deduplicate parallel edges needed by cycle/indegree algorithms, assume DFS on a directed graph gives undirected components, or use one numeric sentinel as both a valid distance and unreachable. Numeric weights need not fit a path sum.

## K — Practice

Local construction task: build directed/undirected versions of the same edge list and predict every row/matrix/reverse. Then use LC547 provinces after specifying its symmetric adjacency-matrix contract. All learner statuses Not Started; metadata secondary/unverified.

## L — Worked reasoning

The undirected degree sum remains2E even with loops because each loop has two incidences. Here three edges have total degree2+4=6. A degree computed from distinct neighbors would incorrectly lose parallel and loop incidences.

## M — Exercises

1. Build the displayed rows and matrix by hand.
2. Explain why immutable Edge records make shallow snapshots sufficient.
3. Contrast DAG and forest. [Answers](../SOLUTIONS.md#5-graph-model).

## N — Interview questions

Is a zero-weight edge absent? No. Can an undirected graph have a length2 cycle? Under this multigraph convention two parallel edges form one. What is connected when V0? Algorithms return empty partitions rather than requiring a universal convention.

## O — Revision and references

Original implementations/proofs. Retrieved CP-Algorithms DFS/topological/Dijkstra/DSU and earlier BFS references are recorded in [receipts](../../research/source-checks.json); [reference notes](../../REFERENCES.md) describe convention differences. Official LeetCode metadata/access remains unverified; no online submissions claimed.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [733. Flood Fill](https://leetcode.com/problems/flood-fill/) | Easy | Depth-First Search, Breadth-First Search, Array, Matrix | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#733) | Not Started |
| [200. Number of Islands](https://leetcode.com/problems/number-of-islands/) | Medium | Depth-First Search, Breadth-First Search, Union Find, Array, Matrix | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#200) | Not Started |
| [133. Clone Graph](https://leetcode.com/problems/clone-graph/) | Medium | Depth-First Search, Breadth-First Search, Graph, Hash Table | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#133) | Not Started |

[Previous lesson](../04-minimum-spanning-forests/README.md) · [Next lesson](../06-bfs-dfs/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
