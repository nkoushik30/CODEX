# Bellman–Ford

## A — Concept and prerequisites

Single-source shortest paths may include negative edges. Dijkstra's finalization proof no longer applies: a later negative edge can improve an already finalized vertex. Bellman–Ford instead limits path length by edges. It also identifies a negative cycle reachable from the chosen source, where an unbounded number of traversals makes minimum walk cost undefined. A negative cycle in an unreachable component does not invalidate the source's reachable distances.

Prerequisites: adjacency/edge representations, path versus walk, infinity sentinels, and source reachability.

## B — Mathematical invariant and correctness

Let D_k[v] be the minimum cost of a walk from source to v using at most k edges. D_0[source]=0 and all other entries are infinity. Then D_k[v]=min(D_(k−1)[v], min over edges (u,v) of D_(k−1)[u]+w(u,v)). The supplied code uses a cloned next array per pass, so it implements exactly this recurrence. If a shortest path exists without a reachable negative cycle, remove repeated cycles of nonnegative cost to obtain a simple path of at most V−1 edges. An improvement after that bound proves a reachable negative cycle. Returning immediately on unchanged pass is safe because the recurrence has reached a fixed point.

## C — Graphical representation

```mermaid
graph LR
  a["0"] -->|4| b["1"]
  a -->|5| c["2"]
  b -->|minus 2| c
  d["3: isolated"]
```

The signed graph above is for Bellman–Ford/Floyd–Warshall. For the 0–1 trace replace costs by 0→1:1, 0→2:0, 2→1:0; that variant has no negative edges.

## D — Algorithm steps

1. Validate all endpoints and supported numeric ranges. 2. Seed source and infinity. 3. For passes 1 through V−1, clone distances and relax every edge from the previous pass snapshot. 4. Stop early only when no changes occurred. 5. Scan for any additional reachable relaxation. 6. Return a flag plus provisional distances; callers must inspect the flag before treating them as shortest paths.

## E — Runnable Java implementation

The complete, original [GraphPaths.java](../examples/GraphPaths.java) implements `bellmanFord` with its input validation and result contract. Tests live in [GraphPathsChecks.java](../tests/GraphPathsChecks.java). Run `bash DSA/scripts/verify.sh` from the repository root. Vertices are zero-based; edges are directed. For an undirected graph insert both directions. A negative undirected edge creates a negative two-edge closed walk under shortest-walk semantics.

This fixed-width implementation uses `INF=Long.MAX_VALUE/4`, rejects edge weights outside ±INF/max(1,V), guards infinity and checks arithmetic. It may reject unsupported large intermediate path values instead of wrapping. A cycle flag invalidates unqualified distance use. Returned arrays are mutable; treat them as results, not immutable snapshots shared between threads.

## F — Two dry runs

### Ordinary case

| Pass | Distance 0 | Distance 1 | Distance 2 | Distance 3 | Reason |
|---:|---:|---:|---:|---|---|
| 0 | 0 | ∞ | ∞ | ∞ | Source seed |
| 1 | 0 | 4 | 5 | ∞ | Direct edges 0→1 and 0→2 |
| 2 | 0 | 4 | 2 | ∞ | Previous D[1]=4 plus −2 |
| 3 | 0 | 4 | 2 | ∞ | No change, terminate |

Edge list is 0→1 cost 4, 0→2 cost 5, 1→2 cost −2; vertex 3 is disconnected. A final scan finds no further improvement.

### Boundary / tricky case

For vertices 0,1,2 and edges 1→2 cost −1 and 2→1 cost −1: from source 0, both remain infinity and the reachable-cycle flag is false. From source 1, D0=[∞,0,∞], D1=[∞,0,−1], D2=[∞,−2,−1]. The final scan can improve vertex 2 to −3 and flags a reachable negative cycle. This exact distinction is regression-tested.

## G — Multiple approaches

Enumerating all walks is exponential and fails to terminate usefully around cycles. Snapshot relaxation, including the cloned V-entry table per round, has the direct bound O(V(V+E)) worst case, O(V+E) best with the early-exit scan and input validation, and O(V) extra arrays beyond the edge list. In-place relaxation is also valid for cycle detection but does not mean pass k represents exactly at most k edges; use the snapshot form when explaining this recurrence. If the graph is a DAG, topological relaxation is faster, O(V+E).

## H — Complexity and resource bounds

State V and E separately: a sparse graph has E much smaller than V². Edge-list passes cost Θ(E); adjacency scans cost Θ(V+E). Infinity initialization costs at least Θ(V), or Θ(V²) for the all-pairs table. No recursive call stack is used here. The algorithm-specific bounds and applicable input assumptions are derived in B and G; a probability-based average case is not claimed.

## I — Recognition and selection

Use the [shortest-path comparison](../README.md#shortest-path-selection) to decide: unweighted→BFS; 0/1→deque; nonnegative→Dijkstra; DAG with negative edges→topological relaxation; general negative edges→Bellman–Ford; small all-pairs graph→Floyd. Confirm assumptions from the complete input rather than a sample.

## J — Common mistakes

Skipping the infinity guard makes unreachable vertices appear reachable or risks overflow. Using only V−2 passes misses a simple chain of V−1 edges. Flagging a negative cycle anywhere in the graph is wrong for source-specific reachability. A true flag means provisional distances must not be used as final minima.

Parallel edges, zero self-loops, disconnected components and negative-cycle scope deserve distinct tests. Checked long arithmetic is not arbitrary precision.

## K — Directly related practice candidates

All title/ID/difficulty/tag/access fields remain **officially unverified**. The reported labels below come from the pinned secondary metadata in [problems.json](../../problems.json), not a current official-page check. Access/premium status is unknown; if a page is unavailable, use the original local exercises while checking a free alternative. Rows explicitly identify adaptations/prerequisites rather than claiming one unchanged algorithm solves every task.

| Problem ID and title | Reported difficulty* | Pattern / adaptation | Priority | Suggested time | Status |
|---|---|---|---|---|---|
| [787. Cheapest Flights Within K Stops](https://leetcode.com/problems/cheapest-flights-within-k-stops/) | Medium | Edge-budget relaxation variant; track stops | Must Do | 35 min | Not Started |
| [743. Network Delay Time](https://leetcode.com/problems/network-delay-time/) | Medium | Nonnegative single-source; Dijkstra is faster | Must Do | 35 min | Not Started |
| [1334. Find the City With the Smallest Number of Neighbors at a Threshold Distance](https://leetcode.com/problems/find-the-city-with-the-smallest-number-of-neighbors-at-a-threshold-distance/) | Medium | Repeated single-source or all-pairs distances | Recommended | 35 min | Not Started |

Attempt problems independently before reading [the separate chapter solutions](../SOLUTIONS.md). Official numeric constraints and judge acceptance are not claimed.
## L — Worked problem

Original task: answer the distances in the normal example, indicating unreachable vertices; if a negative cycle is detected, report the flag instead of final distances. First consider exhaustive path/walk exploration, then identify repeated subproblems or distance ordering. Apply the state/invariant in B, execute F, and inspect the result flag before printing. Edge cases include null/invalid inputs (invalid identifiers rejected), empty graph where a source is required, isolated vertices and parallel edges. This is a local exercise, not a claimed LeetCode submission.

## M — Exercises

1. Return a predecessor chain for finite-distance paths, leaving unreachable targets without a chain. Do not attempt path reconstruction when a reachable negative cycle is flagged.
2. Add a synthetic source with zero-cost edges to every vertex to detect a negative cycle anywhere; explain why the reachability scope changes.

[Separate extension solutions](../SOLUTIONS.md) now include complete runnable code in `GraphExercises.java` and independent generated checks. Official metadata and practice-mapping refinement remain open.

## N — Interview questions

**Why distinguish negative edge from negative cycle?** A negative edge can have a finite shortest path; a reachable negative cycle permits indefinitely decreasing walk cost. **Why guard infinity?** The sentinel is a representation, not an integer path length to add. **How choose all-pairs versus single-source?** Count queries and consider graph size/density and memory. **Follow-up:** explain path reconstruction and what happens to targets downstream from a negative cycle.

## O — Revision

Reproduce the state definition and update order, explain termination, state the cycle scope, and test disconnected inputs. Five self-checks: (1) Which weights are valid? (2) What does infinity mean? (3) What does a cycle flag invalidate? (4) Where does the runtime come from? (5) Which alternative algorithm applies to a stricter input class?

## References

[CP-Algorithms source at pinned revision](https://github.com/cp-algorithms/cp-algorithms/blob/9392ad98aabadd2bc2feab65b91881918dfe560e/src/graph/bellman_ford.md) was retrieved and read on 2026-12-09. It corroborates the recurrence/ordering assumptions; [source receipts](../../research/source-checks.json) record the hash. Direct site access remained proxy-blocked. [Shared references and verification status](../../REFERENCES.md).

[Previous: graph overview](../README.md) · [Chapter home](../README.md) · [Main handbook](../../README.md) · [Next: graph practice](../PROBLEMS.md) · [Practice problems](../PROBLEMS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [733. Flood Fill](https://leetcode.com/problems/flood-fill/) | Easy | Depth-First Search, Breadth-First Search, Array, Matrix | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#733) | Not Started |
| [200. Number of Islands](https://leetcode.com/problems/number-of-islands/) | Medium | Depth-First Search, Breadth-First Search, Union Find, Array, Matrix | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#200) | Not Started |
| [133. Clone Graph](https://leetcode.com/problems/clone-graph/) | Medium | Depth-First Search, Breadth-First Search, Graph, Hash Table | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#133) | Not Started |

[Previous lesson](../../17-greedy/08-greedy-feasibility-search/README.md) · [Next lesson](../02-floyd-warshall/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
