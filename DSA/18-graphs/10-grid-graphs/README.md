# Flood fill, islands and multisource grid distances

## A — Contract and terminology

Cells are vertices; legal four-neighbor moves are implicit edges. GridGraphs requires rectangular non-null rows. Flood fill accepts arbitrary int colors and returns a deep copy with the start's same-color component replaced. Islands uses binary0/1 and counts four-connected1 components. nearestSources uses1 walkable/0 blocked and valid walkable sources; returns−1 for blocked/unreachable. Empty/zero-column grids have zero islands; flood start must exist.

## B — Invariant and correctness

Flood fill marks by changing the copied cell on enqueue; if replacement equals old color, return the copy immediately to avoid marking ambiguity. Only original-color connected cells are reached. Island BFS marks a separate matrix; each new unvisited1 starts exactly one component.

Multisource BFS initializes every distinct source at distance0 before processing. FIFO first discovery is the minimum over all source distances; treating a conceptual super-source's zero-cost arrivals as one initial layer avoids separate traversals. All three preserve the caller's grid.

## C — Representation

```text
grid 1 1 0       sources(0,0),(2,2)
     0 1 1       distances 0 1 -1
     1 0 1                -1 2 1
                          -1 -1 0
islands2; isolated(2,0) unreachable from these sources
```

## D — Algorithm steps

Validate shape/domain and checked rows·columns before encoding r·cols+c in int. For each BFS mark/recolor at insertion and generate four bounded neighbors on demand. Islands has an outer loop over all1s. Distance sources are validated first and duplicates inserted once. Return fresh rows; no explicit V² matrix or graph-edge objects are allocated.

## E — Executable Java

[GridGraphs.java](../examples/GridGraphs.java); [GridDsuChecks](../tests/GridDsuChecks.java) compares all65,536 binary4×4 island grids with repeated set expansion, flood copies against fixed-point components and distances against synchronous edge relaxation. These models avoid copying the queue implementation.

## F — Normal and edge traces

Flood normal displayed grid from(0,0) to7 changes the connected five1s at(0,0),(0,1),(1,1),(1,2),(2,2), leaving isolated(2,0)=1. Edge replacement1 returns an equal deep copy without changing input; empty start is invalid.

Islands normal displayed grid has main component plus isolated(2,0), count2. Edge[[1,0],[0,1]] has2, because diagonal adjacency is excluded; empty gives0.

Distance normal displayed sources yield the shown matrix. Edge no sources leaves every entry−1; duplicate sources do not duplicate queue work. A source on0 throws instead of treating an obstacle as passable.

## G — Approach comparison

Building a general adjacency list is possible but allocates up to4 arcs per cell. Generating neighbors implicitly saves objects. A DFS fill also works but recursive depth can reach all cells. Repeated BFS per source costs more than one multisource traversal. Weighted moves need a weighted shortest-path algorithm.

## H — Complexity

For N=rows·columns, each algorithm O(N+S) time where S is source-list length for multisource, O(N) result/visited/queue space. Each cell is enqueued at most once. No recursive frames. Product is checked before int encoding; queue capacity/object memory may still limit real inputs.

## I — Recognition

Use a location-only state when future moves depend only on that location and fixed cell contents. Keys, remaining obstacle removals or time parity require extending the vertex state, otherwise a single visited bit can incorrectly suppress distinct futures.

## J — Failure modes

Do not include diagonals silently, mutate caller input despite the copy contract, mark only after dequeue, flood with identical color without an early return/visited structure, or confuse blocked/unreachable−1 entries without consulting the original grid. Ragged grids reject.

## K — Practice

LC733 Flood Fill (Easy),200 Number of Islands (Medium), reported secondary labels;30/40 minutes, Not Started.733 adapter copies the core result back to satisfy its in-place judge interface;200 converts char0/1 to validated binary ints. Shared542 distance-to-zero adapter remains in Chapter12.

## L — Worked reasoning

The isolated1 at(2,0) cannot reach either source despite both existing elsewhere. Minimum Manhattan distance would cross blocked cells and therefore is not a valid oracle on obstacles; synchronous legal-edge relaxation respects them.

## M — Exercises

1. Predict diagonal-only island count.
2. Explain same-color fill termination.
3. Give an expanded-state example. [Answers](../SOLUTIONS.md#10-grid-graphs).

## N — Interview questions

Why validate all sources before traversal? An invalid later source must not partly initialize an observable result. Are no-source distances0? No, they are unreachable. Does multidirectional movement imply weighted edges? No, these moves all cost one.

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

[Previous lesson](../09-exact-weighted-paths/README.md) · [Next lesson](../11-bidirectional-bfs/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
