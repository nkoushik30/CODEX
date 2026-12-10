# Chapter 18 — Graphs

A graph G=(V,E) models entities and relationships. Adjacency lists use O(V+E) space and make neighbor traversal O(degree); matrices use O(V²) space and give O(1) edge lookup. Choose directed/undirected and weighted/unweighted representation to match the problem. In a grid, cells can be vertices and legal moves edges; encode the full state if location alone is insufficient.

## BFS / DFS

BFS uses FIFO layers; mark visited at enqueue to avoid duplicate queue entries. On unweighted graphs, first discovery gives minimum edge-count distance. O(V+E) time, O(V) space. Disconnected graphs require an outer loop over unvisited vertices. DFS supports reachability, components and cycle/topological patterns, but recursive depth can be O(V).

## Shortest path selection

| Algorithm | Valid conditions | Time (common implementation) | Negative edges? |
|---|---|---:|---|
| BFS | Unweighted/equal positive edge cost | O(V+E) | No weighted negatives |
| DAG relaxation | Directed acyclic graph | O(V+E) after topo order | Yes |
| Dijkstra | Nonnegative edge weights | O((V+E)log V) with binary heap | No |
| Bellman–Ford | General single-source graph | O(VE) | Yes; detects reachable negative cycle |
| Floyd–Warshall | All-pairs; small dense V | O(V³), O(V²) | Yes; negative-cycle diagonal check |
| 0–1 BFS | Edge weights exactly 0 or 1 | O(V+E) deque | No other weights |

For Dijkstra, the shortest unsettled distance is finalized because all remaining edge costs are nonnegative. A stale-priority-queue entry must be skipped. The example checks negative edges and uses `Math.addExact` for overflow. It stores distances as `long`; unreachable vertices retain `Long.MAX_VALUE`.

## Connectivity and ordering

DSU uses path compression and union by size; amortized operations are O(α(n)). It handles edge additions, not arbitrary deletions. Topological order exists iff a directed graph is acyclic; Kahn's algorithm emits indegree-zero vertices, and fewer than V emissions signals a cycle.

[GraphAlgorithms.java](examples/GraphAlgorithms.java) tests Dijkstra, BFS across a disconnected component, and DSU union. The full coverage inventory includes cycle tests, bipartite coloring, topo sort, Bellman–Ford, Floyd–Warshall, MST, SCC, bridges, Euler, flow, matching, A*, TSP and functional graphs; each remains a distinct lesson/testing obligation.

## Detailed path algorithms

- [Bellman–Ford](01-bellman-ford/README.md)
- [Floyd–Warshall](02-floyd-warshall/README.md)
- [0–1 BFS](03-zero-one-bfs/README.md)

- [Kruskal and Prim minimum spanning forests](04-minimum-spanning-forests/README.md)

## Graph foundations and exact path APIs

- [Graph terminology and immutable multigraph construction](05-model-construction/README.md)
- [FIFO distances and recursive-style iterative DFS](06-bfs-dfs/README.md)
- [Components, multigraph cycles and bipartite coloring](07-components-cycles-coloring/README.md)
- [Kahn indegrees and DFS reverse postorder](08-topological-order/README.md)
- [Exact DAG paths, heap Dijkstra and negative-weight boundaries](09-exact-weighted-paths/README.md)
- [Flood fill, islands and multisource grid distances](10-grid-graphs/README.md)
- [Bidirectional BFS with complete layers and reverse edges](11-bidirectional-bfs/README.md)
- [Disjoint sets with rank, size and full path compression](12-dsu/README.md)

GraphCore is an immutable directed/undirected multigraph with explicit edge IDs, loops and parallel edges. New exact DAG/Dijkstra APIs use BigInteger distances/null unreachable; prior introductory/fixed-width examples remain preserved with their own contracts. GridGraphs provides copy-preserving implicit-grid algorithms. DisjointSets provides both rank and size balancing. All sources have mains; compile examples/tests together with genuine Java17.

[Foundation exercises](EXERCISES.md) · [Separate answers](SOLUTIONS.md) · [Judge adapters](leetcode-solutions/README.md). Other advanced graph topics remain explicit coverage-ledger obligations; these additions do not claim all55 graph topics are complete.

## Strong connectivity, cuts and edge traversal

- [Kosaraju and iterative Tarjan](13-strong-components/README.md)
- [Bridges and articulation points](14-bridges-articulation/README.md)
- [Euler trails and Hierholzer](15-euler-trails/README.md)
- [Functional graphs](16-functional-graphs/README.md)
- [Hamiltonian path and exact branch-and-bound paths](../16-backtracking/08-graph-constraints-bound/README.md): shared full vertex-once search/proofs/traces/tests. For a GraphCore instance, boolean adjacency records whether at least one arc exists; parallel edges do not change vertex-once existence. Hamiltonian paths may omit edges, while Euler uses every edge; exact TSP cycles still require a distinct closing-edge treatment.

[GraphConnectivity.java](examples/GraphConnectivity.java) uses GraphCore and explicit frames; [FunctionalGraph.java](examples/FunctionalGraph.java) is standalone. All returned lists are snapshots; SCC arrays are fresh caller-owned.55 graph inventory rows remain tracked in the global ledger; flow/matching/A*/TSP/selection lessons are now linked below; final audits remain open.

## Capacity and exact optimization

- [Residual flow, Ford–Fulkerson and Edmonds–Karp](17-residual-flow/README.md)
- [Dinic, bipartite matching and minimum vertex cover](18-dinic-matching/README.md)
- [A* with consistent exact potentials](19-a-star/README.md)
- [Held–Karp exact Traveling Salesman cycles](20-traveling-salesman/README.md)
- [Algorithm selection by objective and constraints](21-algorithm-selection/README.md)

[GraphFlows.java](examples/GraphFlows.java) is standalone. [GraphOptimization.java](examples/GraphOptimization.java) uses GraphCore. Flow exposes exact total/per-edge/cut witnesses and configured augmentation exceptions; self-loops reject and parallel/antiparallel capacities remain separate. Matching is a unit-capacity reduction with a cover witness. A* requires globally consistent h; exact TSP is capped at18 vertices. The chapter now has base lessons for its complete55-topic inventory, subject to final per-topic depth/reference/practice/editorial audit.

<!-- generated-chapter-index -->

## Complete subtopic index

- [Bellman–Ford](01-bellman-ford/README.md)
- [Floyd–Warshall](02-floyd-warshall/README.md)
- [0–1 BFS](03-zero-one-bfs/README.md)
- [Minimum spanning forests: Kruskal and Prim](04-minimum-spanning-forests/README.md)
- [Graph terminology and immutable multigraph construction](05-model-construction/README.md)
- [FIFO distances and recursive-style iterative DFS](06-bfs-dfs/README.md)
- [Components, multigraph cycles and bipartite coloring](07-components-cycles-coloring/README.md)
- [Kahn indegrees and DFS reverse postorder](08-topological-order/README.md)
- [Exact DAG paths, heap Dijkstra and negative-weight boundaries](09-exact-weighted-paths/README.md)
- [Flood fill, islands and multisource grid distances](10-grid-graphs/README.md)
- [Bidirectional BFS with complete layers and reverse edges](11-bidirectional-bfs/README.md)
- [Disjoint sets with rank, size and full path compression](12-dsu/README.md)
- [Strong components: Kosaraju and iterative Tarjan](13-strong-components/README.md)
- [Undirected bridges and articulation points with edge IDs](14-bridges-articulation/README.md)
- [Euler trails and Hierholzer with explicit edge witnesses](15-euler-trails/README.md)
- [Functional graphs: tails, cycles and long successor jumps](16-functional-graphs/README.md)
- [Flow fundamentals, Ford–Fulkerson and Edmonds–Karp](17-residual-flow/README.md)
- [Dinic blocking flows and bipartite matching with a cover witness](18-dinic-matching/README.md)
- [A* with checked consistent potentials and exact costs](19-a-star/README.md)
- [Exact Traveling Salesman cycles with Held–Karp subset DP](20-traveling-salesman/README.md)
- [Selecting graph algorithms from constraints and objectives](21-algorithm-selection/README.md)

## References and evidence

Original explanations and Java implementations accompany the [attributed research references](../REFERENCES.md) and [dated source receipts](../research/source-checks.json). External metadata/access is not verified by local code or index generation. New code after the user’s testing waiver is unexecuted. [Exercises](EXERCISES.md) · [Separate answers](SOLUTIONS.md) · [Practice hints](../PRACTICE_HINTS.md).
