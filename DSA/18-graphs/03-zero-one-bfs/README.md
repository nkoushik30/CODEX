# 0–1 BFS

## A — Concept and prerequisites

A graph whose edge weights are exactly zero or one permits a specialized deque-based shortest-path search. Ordinary BFS counts edges and fails when a route of two zero-cost edges beats one cost-one edge. Dijkstra is valid, but a deque can preserve the priority order in linear time. Typical models include paying one for a state change while following an existing choice costs zero. All weights, including unreachable edges, are checked by this implementation.

Prerequisites: adjacency/edge representations, path versus walk, infinity sentinels, and source reachability.

## B — Mathematical invariant and correctness

When the minimum pending distance is d, relaxing a zero edge creates distance d and belongs at the front; relaxing a one edge creates d+1 and belongs at the back. Ignoring stale entries, the deque processes distances in nondecreasing order. Once settled, a node cannot be improved by a later path because all edge costs are nonnegative. Each settled node scans its outgoing edges once. Each successful relaxation creates at most one pending entry, so O(V+E) total work and storage for the adjacency list/pending entries; the distance/settled arrays are O(V).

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

1. Validate source, endpoints and every weight. 2. Build adjacency lists and distance/settled arrays. 3. Seed source at the front. 4. Remove front; skip a stale distance or settled node. 5. Settle it, then relax its neighbors. 6. Put improved zero-cost destinations at front and one-cost destinations at back. 7. Stop when empty and return distances.

## E — Runnable Java implementation

The complete, original [GraphPaths.java](../examples/GraphPaths.java) implements `zeroOneBfs` with its input validation and result contract. Tests live in [GraphPathsChecks.java](../tests/GraphPathsChecks.java). Run `bash DSA/scripts/verify.sh` from the repository root. Vertices are zero-based; edges are directed. For an undirected graph insert both directions. A negative undirected edge creates a negative two-edge closed walk under shortest-walk semantics.

This fixed-width implementation uses `INF=Long.MAX_VALUE/4`, rejects edge weights outside ±INF/max(1,V), guards infinity and checks arithmetic. It may reject unsupported large intermediate path values instead of wrapping. A cycle flag invalidates unqualified distance use. Returned arrays are mutable; treat them as results, not immutable snapshots shared between threads.

## F — Two dry runs

### Ordinary case

| Step | Popped entry | Action | Deque after | Distances |
|---:|---|---|---|---|
| 0 | — | Seed source | [(0,0)] | [0,∞,∞] |
| 1 | (0,0) | 0→1 weight 1; 0→2 weight 0 | [(2,0),(1,1)] | [0,1,0] |
| 2 | (2,0) | 2→1 weight 0 improves 1 | [(1,0),(1,1)] | [0,0,0] |
| 3 | (1,0) | Settle node 1 | [(1,1)] | [0,0,0] |
| 4 | (1,1) | Stale: 1 != distance[1] | [] | [0,0,0] |

### Boundary / tricky case

For source 0 with zero-cost edges 0→1 and 1→0, distance[0]=distance[1]=0. The back edge does not strictly improve 0, so no infinite enqueue loop occurs. Add isolated vertex 2 and its distance stays infinity. An edge of weight 2 is rejected before the search, even if its origin is disconnected.

## G — Multiple approaches

BFS is a valid baseline only when every edge has the same cost; it is not a slower correct solution for mixed 0/1 weights. Dijkstra costs O((V+E)log V) with a binary heap and is a correct general alternative. Bellman–Ford costs O(VE) and tolerates negative edges, which this problem forbids. The specialized deque removes the heap factor because at each useful processing step only two adjacent distance priorities are needed.

## H — Complexity and resource bounds

State V and E separately: a sparse graph has E much smaller than V². Edge-list passes cost Θ(E); adjacency scans cost Θ(V+E). Infinity initialization costs at least Θ(V), or Θ(V²) for the all-pairs table. No recursive call stack is used here. The algorithm-specific bounds and applicable input assumptions are derived in B and G; a probability-based average case is not claimed.

## I — Recognition and selection

Use the [shortest-path comparison](../README.md#shortest-path-selection) to decide: unweighted→BFS; 0/1→deque; nonnegative→Dijkstra; DAG with negative edges→topological relaxation; general negative edges→Bellman–Ford; small all-pairs graph→Floyd. Confirm assumptions from the complete input rather than a sample.

## J — Common mistakes

Marking visited when first enqueued is wrong: a node first reached at cost 1 can later improve to 0. Push zero edges at front, not back. Relax only on strictly smaller distance or zero cycles can enqueue indefinitely. Keeping stale distances inside entries makes it explicit why outdated work is skipped.

Parallel edges, zero self-loops, disconnected components and negative-cycle scope deserve distinct tests. Checked long arithmetic is not arbitrary precision.

## K — Directly related practice candidates

All title/ID/difficulty/tag/access fields remain **officially unverified**. The reported labels below come from the pinned secondary metadata in [problems.json](../../problems.json), not a current official-page check. Access/premium status is unknown; if a page is unavailable, use the original local exercises while checking a free alternative. Rows explicitly identify adaptations/prerequisites rather than claiming one unchanged algorithm solves every task.

| Problem ID and title | Reported difficulty* | Pattern / adaptation | Priority | Suggested time | Status |
|---|---|---|---|---|---|
| [1368. Minimum Cost to Make at Least One Valid Path in a Grid](https://leetcode.com/problems/minimum-cost-to-make-at-least-one-valid-path-in-a-grid/) | Hard | Zero/one arrow-change grid | Advanced | 55 min | Not Started |
| [2290. Minimum Obstacle Removal to Reach Corner](https://leetcode.com/problems/minimum-obstacle-removal-to-reach-corner/) | Hard | Zero/one obstacle removal cost | Advanced | 55 min | Not Started |
| [1824. Minimum Sideway Jumps](https://leetcode.com/problems/minimum-sideway-jumps/) | Medium | Zero-cost forward and paid lateral moves | Recommended | 35 min | Not Started |

Attempt problems independently before reading [the separate chapter solutions](../SOLUTIONS.md). Official numeric constraints and judge acceptance are not claimed.
## L — Worked problem

Original task: answer the distances in the normal example, indicating unreachable vertices; if a negative cycle is detected, report the flag instead of final distances. First consider exhaustive path/walk exploration, then identify repeated subproblems or distance ordering. Apply the state/invariant in B, execute F, and inspect the result flag before printing. Edge cases include null/invalid inputs (invalid identifiers rejected), empty graph where a source is required, isolated vertices and parallel edges. This is a local exercise, not a claimed LeetCode submission.

## M — Exercises

1. Return the minimum number of changed arrows in a directed grid model where following the cell’s arrow costs zero and another direction costs one.
2. Count how many vertices are reachable at cost at most K after one 0–1 BFS; test K=0 and isolated vertices.

[Separate extension solutions](../SOLUTIONS.md) now include complete runnable code in `GraphExercises.java` and independent generated checks. Official metadata and practice-mapping refinement remain open.

## N — Interview questions

**Why distinguish negative edge from negative cycle?** A negative edge can have a finite shortest path; a reachable negative cycle permits indefinitely decreasing walk cost. **Why guard infinity?** The sentinel is a representation, not an integer path length to add. **How choose all-pairs versus single-source?** Count queries and consider graph size/density and memory. **Follow-up:** explain path reconstruction and what happens to targets downstream from a negative cycle.

## O — Revision

Reproduce the state definition and update order, explain termination, state the cycle scope, and test disconnected inputs. Five self-checks: (1) Which weights are valid? (2) What does infinity mean? (3) What does a cycle flag invalidate? (4) Where does the runtime come from? (5) Which alternative algorithm applies to a stricter input class?

## References

[CP-Algorithms source at pinned revision](https://github.com/cp-algorithms/cp-algorithms/blob/9392ad98aabadd2bc2feab65b91881918dfe560e/src/graph/01_bfs.md) was retrieved and read on 2026-12-09. It corroborates the recurrence/ordering assumptions; [source receipts](../../research/source-checks.json) record the hash. Direct site access remained proxy-blocked. [Shared references and verification status](../../REFERENCES.md).

[Previous: graph overview](../README.md) · [Chapter home](../README.md) · [Main handbook](../../README.md) · [Next: graph practice](../PROBLEMS.md) · [Practice problems](../PROBLEMS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [733. Flood Fill](https://leetcode.com/problems/flood-fill/) | Easy | Depth-First Search, Breadth-First Search, Array, Matrix | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#733) | Not Started |
| [200. Number of Islands](https://leetcode.com/problems/number-of-islands/) | Medium | Depth-First Search, Breadth-First Search, Union Find, Array, Matrix | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#200) | Not Started |
| [133. Clone Graph](https://leetcode.com/problems/clone-graph/) | Medium | Depth-First Search, Breadth-First Search, Graph, Hash Table | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#133) | Not Started |

[Previous lesson](../02-floyd-warshall/README.md) · [Next lesson](../04-minimum-spanning-forests/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
