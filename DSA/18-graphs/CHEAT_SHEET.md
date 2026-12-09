# Chapter 18: Graphs and Graph Algorithms — Cheat Sheet

- Define input constraints and return contract before selecting an algorithm.
- State the invariant and prove why each update preserves it.
- Test empty, singleton, duplicate, extreme and overflow-sensitive cases.
- Java target: 17; prefer explicit types, safe arithmetic and `ArrayDeque` for stacks/queues.
- See [the Java reference](../JAVA_DSA_REFERENCE.md) and [complexity sheet](../COMPLEXITY_CHEAT_SHEET.md).

## New foundation contracts

GraphCore is an immutable edge-ID multigraph; undirected loops have two incidences. BFS ignores weights, marks on enqueue and supports multiple sources. DFS stores explicit neighbor-index frames. Components/undirected cycles/bipartite require undirected input; skip parent edge ID. Directed topo uses Kahn indegrees or gray/black reverse postorder. Exact DAG/Dijkstra return BigInteger[] with null unreachable; Dijkstra rejects all negative edges. Grid algorithms use four neighbors and preserve input; flood returns a deep copy. Bidirectional BFS needs reverse edges, full layers and a justified depth bound. DSU rank/size plus compression is amortizedα(n), not single-call constant time.

[Foundation lessons](README.md) · [Exercises](EXERCISES.md)

SCC: reverse finishing order+reverse graph (Kosaraju), or discovery/active lows (Tarjan). Cuts: bridge low[child]>tin[parent]; nonroot articulation≥; root>1 DFS child. Parent EDGE IDs preserve parallel alternatives. Euler: degree/imbalance conditions plus all-edge consumption; reversed finish order yields trail witnesses. Functional: indegree peel tails, enumerate rings, propagate metadata backward, lift only tail steps and reduce long ring steps modulo length.

Flow: residual forward c−f/reverse f; no augmenting path gives an equal cut. DFS FF pseudopolynomial; EK shortest augmenting paths; Dinic full blocking phases/current arcs. Matching unit flow gives pairs and alternating-reachability minimum cover. A*: h0atgoal and global consistency, f=g+h exact, settle target. TSP: DP[visited][last]+explicit close-to0, exponential with n≤18 here. Select algorithms from objective/topology/weight domain before complexity.
