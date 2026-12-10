# Exact DAG paths, heap Dijkstra and negative-weight boundaries

## A — Contract and terminology

GraphCore.dagDistances returns exact BigInteger source distances in a directed acyclic graph and accepts negative long weights. dijkstra accepts only nonnegative edges, in either graph direction model. Both return a fresh BigInteger[] with null for unreachable; a distance may equal or exceed Long.MAX_VALUE without collision. Source must exist. Earlier fixed-width GraphPaths Bellman/Floyd implementations retain their explicitly bounded contracts.

## B — Invariant and correctness

DAG relaxation processes vertices in topological order, so all possible incoming predecessor paths have already been considered when a vertex is processed. One pass suffices even with negative edges because no path can return to an earlier vertex.

Dijkstra extracts the smallest current tentative distance. On a shortest path to it, the first unsettled predecessor cannot have a larger true distance because remaining edges are nonnegative; its settled prefix would already have relaxed that distance. Therefore extraction is final. Strict improvements create new heap entries; stale entries with different recorded distance are skipped. Negative weights invalidate this settlement proof.

## C — Representation

```text
0→1 cost4,0→2 cost1,2→1 cost1,1→3 cost2;4 unreachable
Dijkstra: settle0,2,1,3
exact distances[0,2,1,4,null]
```

## D — Algorithm steps

DAG: obtain Kahn order or reject a cycle; initialize only source0; relax outgoing edges from reachable vertices in order. Dijkstra: reject all negative input edges, seed the source heap entry, pop and skip stale values, add exact edge costs and push strict improvements. Neither uses a finite numeric sentinel for unreachable.

## E — Executable Java

[GraphCore.java](../examples/GraphCore.java) methods dagDistances and dijkstra; [GraphCoreChecks.java](../tests/GraphCoreChecks.java) uses independent exact Floyd–Warshall on random nonnegative multigraphs and signed DAGs. Shared [Bellman–Ford](../01-bellman-ford/README.md)/[Floyd–Warshall](../02-floyd-warshall/README.md) lessons cover general negatives and reachable/global cycle flags.

## F — Normal and edge traces

DAG normal0→1 weight4,0→2 weight5,1→2 weight−2 processes0,1,2 and gets[0,4,2]. Edge a directed cycle, even with positive weights, is rejected by the DAG API; a negative edge alone is allowed.

Dijkstra normal displayed graph improves1 from4 to2 via2; later pending(1,4) is stale and skipped; final[0,2,1,4,null]. Edge chain of two MAX-weight edges returns exact2·MAX=18446744073709551614 at the final vertex. A negative edge in an unreachable component is still rejected as a global domain violation.

## G — Approach comparison

BFS minimizes edge count, not arbitrary cost. DAG relaxation is linear but requires acyclicity. Dijkstra uses nonnegativity. Bellman–Ford handles negatives and reports a source-reachable negative cycle; Floyd handles all pairs and global negative-cycle diagonal checks. A reachable negative cycle means affected destinations lack a finite minimum, not merely that one negative edge exists.

## H — Complexity

DAG O(V+E) BigInteger additions/comparisons plus topological order, O(V) distance/order state. Lazy-heap Dijkstra on a multigraph has O(V+E log(E+1)) arithmetic-operation time and O(V+E) peak auxiliary storage; parallel edges mean a logV bound is not universally justified without extra assumptions. A nonnegative simple shortest path uses≤V-1 edges, so exact distances need O(63+log(V+1)) bits; arithmetic/heap comparisons pay bit costs. Output O(V).

## I — Recognition

First inspect weight domain and topology: equal weights→BFS,0/1→deque, DAG→topological relaxation, nonnegative→Dijkstra, general negatives→Bellman–Ford. “Shortest” alone does not determine the algorithm.

## J — Failure modes

Do not equate MAX with unreachable, finalize Dijkstra under negatives, apply DAG order to a cyclic graph, return provisional Bellman distances after a negative-cycle flag, or use a path-sum width inferred only from one edge. The earlier introductory GraphAlgorithms sentinel example remains preserved but is not the exact-distance API.

## K — Practice

LC743 Network Delay Time (reported Medium),45 minutes: directed1-based input becomes0-based; all distances must exist, then take maximum. Canonical exact adapter checks conversion at its int boundary. Reported tags/metadata remain secondary; Not Started.

## L — Worked reasoning

A negative edge may reduce a path without forming a cycle:4+(−2)=2 in the DAG. By contrast repeating a reachable negative-total cycle yields arbitrarily lower walk costs. Bellman's source scope matters: an unreachable negative cycle does not invalidate source-component finite paths, while a global all-pairs query must report it.

## M — Exercises

1. Trace both normal algorithms and stale heap entries.
2. Explain why null and a valid MAX distance differ.
3. Compare reachable/global negative-cycle checks. [Answers](../SOLUTIONS.md#9-weighted-paths).

## N — Interview questions

Why does DAG relaxation allow negatives? Every predecessor is finalized by order, independent of weight sign. Does Dijkstra need a decrease-key API? No, lazy duplicates plus stale checks are sufficient. Why logE here? The heap can hold O(E) multigraph candidates.

## O — Revision and references

Original implementations/proofs. Retrieved CP-Algorithms DFS/topological/Dijkstra/DSU and earlier BFS references are recorded in [receipts](../../research/source-checks.json); [reference notes](../../REFERENCES.md) describe convention differences. Official LeetCode metadata/access remains unverified; no online submissions claimed.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [743. Network Delay Time](https://leetcode.com/problems/network-delay-time/) | Medium | Depth-First Search, Breadth-First Search, Graph, Shortest Path, Dijkstra, Heap (Priority Queue) | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#743) | Not Started |
| [733. Flood Fill](https://leetcode.com/problems/flood-fill/) | Easy | Depth-First Search, Breadth-First Search, Array, Matrix | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#733) | Not Started |
| [200. Number of Islands](https://leetcode.com/problems/number-of-islands/) | Medium | Depth-First Search, Breadth-First Search, Union Find, Array, Matrix | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#200) | Not Started |

[Previous lesson](../08-topological-order/README.md) · [Next lesson](../10-grid-graphs/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
