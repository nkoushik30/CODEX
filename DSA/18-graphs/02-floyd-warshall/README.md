# Floyd–Warshall

## A — Concept and prerequisites

All-pairs shortest paths are useful when many source–target queries reuse a small graph. Floyd–Warshall uses a V×V table, allowing negative edges but reporting negative cycles. Its cubic cost suits small/dense graphs; repeatedly running a single-source method can be better for large sparse graphs. Zero diagonal means a zero-edge path is permitted, but a negative self-loop overrides zero and proves a negative cycle.

Prerequisites: adjacency/edge representations, path versus walk, infinity sentinels, and source reachability.

## B — Mathematical invariant and correctness

Let D_k[i,j] be the least path cost whose intermediate vertices lie among 0..k. Any shortest path either avoids k or splits into i→k and k→j, so D_k[i,j]=min(D_(k−1)[i,j], D_(k−1)[i,k]+D_(k−1)[k,j]). Keep k as the outer loop. With no negative cycle, in-place updates are valid because the diagonal is zero and revisiting k cannot improve costs further. A negative diagonal proves a negative closed walk. The provided implementation returns as soon as it finds one; other entries may be provisional and must not be interpreted as final all-pairs distances.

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

1. Validate endpoints and numeric bounds. 2. Set table to infinity and diagonal to zero. 3. Insert each edge using minimum to preserve parallel-edge choice. 4. For k, i, j in that order, skip infinity operands and relax through k. 5. Check negative diagonals and return a negative-cycle flag if found. 6. With a false flag, use table entries for queries; infinity denotes no path.

## E — Runnable Java implementation

The complete, original [GraphPaths.java](../examples/GraphPaths.java) implements `floydWarshall` with its input validation and result contract. Tests live in [GraphPathsChecks.java](../tests/GraphPathsChecks.java). Run `bash DSA/scripts/verify.sh` from the repository root. Vertices are zero-based; edges are directed. For an undirected graph insert both directions. A negative undirected edge creates a negative two-edge closed walk under shortest-walk semantics.

This fixed-width implementation uses `INF=Long.MAX_VALUE/4`, rejects edge weights outside ±INF/max(1,V), guards infinity and checks arithmetic. It may reject unsupported large intermediate path values instead of wrapping. A cycle flag invalidates unqualified distance use. Returned arrays are mutable; treat them as results, not immutable snapshots shared between threads.

## F — Two dry runs

### Ordinary case

| Allowed intermediate | D[0,1] | D[0,2] | D[1,2] | D[2,0] | Update |
|---|---:|---:|---:|---|---|
| none | 4 | 5 | −2 | ∞ | Input edges |
| 0 | 4 | 5 | −2 | ∞ | No useful route through 0 |
| 1 | 4 | 2 | −2 | ∞ | 0→1→2 costs 2 |
| 2 | 4 | 2 | −2 | ∞ | No further route |

Diagonal entries remain zero. Disconnected vertex 3 retains infinity to/from all other vertices.

### Boundary / tricky case

One vertex with self-loop −1 initializes D[0,0]=min(0,−1)=−1; the first diagonal check returns negativeCycle=true. By contrast, an empty graph with zero vertices returns a 0×0 matrix with no negative cycle; a one-vertex graph with no edges returns [[0]].

## G — Multiple approaches

Brute-force walk enumeration can be infinite around cycles. Running Bellman–Ford from each source costs O(V²E), which can be slower on a dense graph. Floyd uses O(V³) time absent early cycle exit and O(V²) matrix storage, with no recursion. For nonnegative sparse graphs, repeated Dijkstra often uses less work and avoids storing the full matrix if queries can be processed per source.

## H — Complexity and resource bounds

State V and E separately: a sparse graph has E much smaller than V². Edge-list passes cost Θ(E); adjacency scans cost Θ(V+E). Infinity initialization costs at least Θ(V), or Θ(V²) for the all-pairs table. No recursive call stack is used here. The algorithm-specific bounds and applicable input assumptions are derived in B and G; a probability-based average case is not claimed.

## I — Recognition and selection

Use the [shortest-path comparison](../README.md#shortest-path-selection) to decide: unweighted→BFS; 0/1→deque; nonnegative→Dijkstra; DAG with negative edges→topological relaxation; general negative edges→Bellman–Ford; small all-pairs graph→Floyd. Confirm assumptions from the complete input rather than a sample.

## J — Common mistakes

Wrong loop order loses the intermediate-vertex invariant and may miss routes. Overwriting parallel edges with a larger last edge is incorrect: take minimum. Adding infinity to a negative edge without guarding can produce a fake finite path. A negative cycle elsewhere is detected by this all-pairs method even when a particular source cannot reach it; that differs from Bellman–Ford’s source-scoped flag.

Parallel edges, zero self-loops, disconnected components and negative-cycle scope deserve distinct tests. Checked long arithmetic is not arbitrary precision.

## K — Directly related practice candidates

All title/ID/difficulty/tag/access fields remain **officially unverified**. The reported labels below come from the pinned secondary metadata in [problems.json](../../problems.json), not a current official-page check. Access/premium status is unknown; if a page is unavailable, use the original local exercises while checking a free alternative. Rows explicitly identify adaptations/prerequisites rather than claiming one unchanged algorithm solves every task.

| Problem ID and title | Reported difficulty* | Pattern / adaptation | Priority | Suggested time | Status |
|---|---|---|---|---|---|
| [1334. Find the City With the Smallest Number of Neighbors at a Threshold Distance](https://leetcode.com/problems/find-the-city-with-the-smallest-number-of-neighbors-at-a-threshold-distance/) | Medium | All-pairs distance threshold | Recommended | 35 min | Not Started |
| [1462. Course Schedule IV](https://leetcode.com/problems/course-schedule-iv/) | Medium | Boolean transitive closure | Recommended | 35 min | Not Started |
| [399. Evaluate Division](https://leetcode.com/problems/evaluate-division/) | Medium | Ratio closure adaptation, not min-plus | Recommended | 35 min | Not Started |

Attempt problems independently before reading [the separate chapter solutions](../SOLUTIONS.md). Official numeric constraints and judge acceptance are not claimed.
## L — Worked problem

Original task: answer the distances in the normal example, indicating unreachable vertices; if a negative cycle is detected, report the flag instead of final distances. First consider exhaustive path/walk exploration, then identify repeated subproblems or distance ordering. Apply the state/invariant in B, execute F, and inspect the result flag before printing. Edge cases include null/invalid inputs (invalid identifiers rejected), empty graph where a source is required, isolated vertices and parallel edges. This is a local exercise, not a claimed LeetCode submission.

## M — Exercises

1. Add a next-hop matrix to recover finite paths on cycle-free inputs; test 0→1→2 returns [0,1,2].
2. Implement boolean transitive closure by replacing min-plus with OR/AND; distinguish reachability from finite weighted shortest distance.

[Separate extension solutions](../SOLUTIONS.md) now include complete runnable code in `GraphExercises.java` and independent generated checks. Official metadata and practice-mapping refinement remain open.

## N — Interview questions

**Why distinguish negative edge from negative cycle?** A negative edge can have a finite shortest path; a reachable negative cycle permits indefinitely decreasing walk cost. **Why guard infinity?** The sentinel is a representation, not an integer path length to add. **How choose all-pairs versus single-source?** Count queries and consider graph size/density and memory. **Follow-up:** explain path reconstruction and what happens to targets downstream from a negative cycle.

## O — Revision

Reproduce the state definition and update order, explain termination, state the cycle scope, and test disconnected inputs. Five self-checks: (1) Which weights are valid? (2) What does infinity mean? (3) What does a cycle flag invalidate? (4) Where does the runtime come from? (5) Which alternative algorithm applies to a stricter input class?

## References

[CP-Algorithms source at pinned revision](https://github.com/cp-algorithms/cp-algorithms/blob/9392ad98aabadd2bc2feab65b91881918dfe560e/src/graph/all-pair-shortest-path-floyd-warshall.md) was retrieved and read on 2026-12-09. It corroborates the recurrence/ordering assumptions; [source receipts](../../research/source-checks.json) record the hash. Direct site access remained proxy-blocked. [Shared references and verification status](../../REFERENCES.md).

[Previous: graph overview](../README.md) · [Chapter home](../README.md) · [Main handbook](../../README.md) · [Next: graph practice](../PROBLEMS.md) · [Practice problems](../PROBLEMS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [733. Flood Fill](https://leetcode.com/problems/flood-fill/) | Easy | Depth-First Search, Breadth-First Search, Array, Matrix | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#733) | Not Started |
| [200. Number of Islands](https://leetcode.com/problems/number-of-islands/) | Medium | Depth-First Search, Breadth-First Search, Union Find, Array, Matrix | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#200) | Not Started |
| [133. Clone Graph](https://leetcode.com/problems/clone-graph/) | Medium | Depth-First Search, Breadth-First Search, Graph, Hash Table | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#133) | Not Started |

[Previous lesson](../01-bellman-ford/README.md) · [Next lesson](../03-zero-one-bfs/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
