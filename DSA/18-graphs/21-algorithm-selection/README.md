# Selecting graph algorithms from constraints and objectives

## A — Purpose and contract

Choose by the exact objective, topology, weight domain and resource limits. The same graph may support many algorithms with different guarantees. This lesson links executable implementations already tested in the chapter; it does not label one algorithm universally optimal.

## B — Invariant and correctness

The selection proof is a checklist of prerequisites: FIFO minimizes equal-cost edges; topological order finalizes all predecessors only in a DAG; Dijkstra/A* settlement needs nonnegative actual/reduced costs; Bellman–Ford handles general negatives but its cycle flag must invalidate unqualified finite-path claims. Matching/flow/Euler/Hamiltonian optimize different feasible objects. An algorithm is valid only when its proof assumptions match the input.

## C — Model

| Query/domain | Candidate | Main limit |
|---|---|---|
| Unweighted nearest-source | BFS/multisource | O(V+E) |
| Two endpoints, reverse moves available | Bidirectional BFS | worst-case still linear |
| DAG weighted paths | Topological relaxation | negatives allowed |
| 0/1 costs | 0–1 BFS | no other weights |
| Nonnegative costs | Dijkstra | multigraph heap O(E) |
| Consistent endpoint heuristic | A* | global validation here |
| General signed single-source | Bellman–Ford | O(VE), cycle scope |
| Dense small all-pairs | Floyd–Warshall | O(V³)/O(V²) |
| Undirected minimum total spanning cost | Prim/Kruskal | disconnected→forest |
| Directed mutual groups | SCC | not DSU |
| Throughput capacities | Flow | conservation/residuals |
| Every edge once | Euler | degree+connectivity |
| Every vertex once, close tour | Held–Karp | exponential, n≤18 here |

## D — Steps

Write a contract before coding: path versus cycle, directed versus undirected, parallel/loop policy, weights, source scope, required witness, mutation and overflow policy. Estimate V/E and output size. Choose a baseline and independently check small cases. If assumptions fail, change the algorithm or reject input; do not reinterpret it silently.

## E — Java

Executable sources span [GraphCore](../examples/GraphCore.java), [GraphPaths](../examples/GraphPaths.java), [MinimumSpanningForest](../examples/MinimumSpanningForest.java), [GraphConnectivity](../examples/GraphConnectivity.java), [GraphFlows](../examples/GraphFlows.java) and [GraphOptimization](../examples/GraphOptimization.java). Every source has a main and focused independent tests.

## F — Normal and edge traces

Normal signed DAG0→1=4,1→2=−2: choose DAG relaxation and get[0,4,2]; Dijkstra rejects the negative edge. Boundary adding2→1=−3 makes a reachable negative cycle: DAG validation rejects and Bellman reports invalid finite minima. A disconnected negative cycle instead requires a global/super-source check if the query scope is all components.

## G — Alternatives

Baseline costs matter: a matrix may be fine for n20 but not n100000. Dense Floyd may be simpler than many sparse heap runs at small n. A* can reduce expansions yet still pay full input validation. Exact exponential TSP may be appropriate at n12 and inappropriate at n40, regardless of graph density.

## H — Complexity

Count representation and validation plus algorithm work, output, arithmetic width and frames. O(V+E) assumes adjacency lists/implicit neighbor scans, not an O(V²) matrix scan. BigInteger protects numerical correctness but has bit costs. Enumeration output may dominate all search overhead.

## I — Recognition

Inspect constraints for structural information before reaching for a familiar template. “Minimum” may refer to path cost, spanning cost, cover size, resources, flow cut or a Hamiltonian tour; each has a different proof.

## J — Failures

Do not use DSU for directed SCC, MST as a shortest path tree, DFS first route as shortest, all-pairs queries with one-source output, or a Hamiltonian solver for an every-edge problem. Similar diagrams do not imply equivalent objectives.

## K — Practice

Local mixed review: classify ten contracts using the table and justify rejected alternatives with one concrete violated assumption. Reuse chapter problems rather than inflate the unique-problem count. All Not Started; metadata remains secondary/unverified.

## L — Worked reasoning

For a triangle with edge costs1,1,3, MST total2 connects all vertices but does not state every source-to-target route cost. A shortest-path query and a spanning objective can share edges by coincidence while solving different optimization tasks.

## M — Exercises

21. Classify the signed-cycle boundary, a capacity network and an all-tickets-once route; state required witnesses and domains. [Answers](../SOLUTIONS.md#21-selection).

## N — Interview checks

What should be specified before complexity? Input representation and required output. Does passing tests prove the rule applies to a new domain? No, the proof assumptions must be rechecked.

## O — References and revision

Original implementations/proofs. CP Ford–Fulkerson/Edmonds–Karp, Dinic and matching references were retrieved/read on2026-12-09; [receipts](../../research/source-checks.json) record exact URLs/digests. A* potential and Held–Karp explanations are original and independently tested; no additional external retrieval is claimed. Official problem metadata/access remains unverified.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [733. Flood Fill](https://leetcode.com/problems/flood-fill/) | Easy | Depth-First Search, Breadth-First Search, Array, Matrix | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#733) | Not Started |
| [200. Number of Islands](https://leetcode.com/problems/number-of-islands/) | Medium | Depth-First Search, Breadth-First Search, Union Find, Array, Matrix | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#200) | Not Started |
| [133. Clone Graph](https://leetcode.com/problems/clone-graph/) | Medium | Depth-First Search, Breadth-First Search, Graph, Hash Table | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#133) | Not Started |

[Previous lesson](../20-traveling-salesman/README.md) · [Next lesson](../../19-dynamic-programming/01-house-robber/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
