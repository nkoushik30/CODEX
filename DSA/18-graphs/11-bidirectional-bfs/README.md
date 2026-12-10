# Bidirectional BFS with complete layers and reverse edges

## A — Contract and terminology

bidirectionalDistance(source,target) returns minimum edge count or absence, ignoring weights. It works for directed and undirected graphs. The target-side search follows reverse edges, representing distances to the target in the original graph. Source==target returns0. This API reports distance only, not a stitched witness.

## B — Invariant and correctness

Each frontier is one complete BFS layer with depths a and b; visited distances on either side are exact. Whenever a vertex is known on both sides, distA+distB is a feasible route length, so best is an upper bound. Expanding an entire chosen frontier preserves layer invariants even when choosing the smaller side.

Stop only after a complete expansion when best≤a+b for the next frontiers. Any route shorter than best would have length<a+b and must contain a vertex within both already discovered depth regions, so its meeting value would already improve best. If either frontier empties, all vertices reachable on that side have been exhausted; any possible route has already met the opposite source region.

## C — Representation

```text
original0→1→2→3
forward starts0; backward starts3 in reversed graph3→2→1→0
meeting distances add, not subtract
```

## D — Algorithm steps

Validate endpoints, reverse directed graph, initialize source/target depth0 and best infinity. Choose the smaller frontier, process every vertex and outgoing arc in that layer, discover next depths and update best for all intersections. Replace only that frontier, increment its depth and check the bound. Candidate sums widen to long before comparing with best to avoid int overflow.

## E — Executable Java

[GraphCore.java](../examples/GraphCore.java) bidirectionalDistance; [GraphCoreChecks.java](../tests/GraphCoreChecks.java) compares every source/target pair with Floyd distances over all small directed/undirected graphs plus random multigraphs. A source-side BFS oracle also checks the result independently of frontier tie choices.

## F — Normal and edge traces

Normal chain0→1→2→3: equal-size tie chooses forward, layers0,1,2 discover target3 at distance3; next a3/b0 gives best3≤3, return3. On branching graphs the smaller side can switch, but complete-layer bounds remain the same.

Edge source==target returns0 even without edges. For only edge1→0, query0→1 has no path; reverse-side neighbors must follow original incoming edges, not outgoing ones. Empty frontier with no intersection yields absence.

## G — Approach comparison

One-sided BFS is simpler and also O(V+E). Bidirectional search can reduce explored regions in broad roughly symmetric instances, often described heuristically as b^(d/2) rather than b^d. That heuristic is not a worst-case guarantee, especially on unbalanced or directed graphs. This implementation also pays to construct reverse adjacency.

## H — Complexity

Worst-case O(V+E) time and O(V+E) auxiliary reverse graph plus O(V) distances/frontiers. Each side discovers a vertex once and scans its outgoing/reversed arcs once. For an undirected immutable graph reverse returns the same object. No recursion. Path-length arithmetic is widened before comparison.

## I — Recognition

Use when both endpoints are known and reverse transitions can be generated correctly. Expanding the smaller frontier is an ordering optimization; exact distance still depends on BFS layers and a justified termination condition.

## J — Failure modes

Do not run both sides on outgoing edges in a directed graph, return an arbitrary first per-node intersection without its layer argument, mix weighted costs into unweighted BFS, or claim guaranteed exponential improvement. A reverse transition may be nontrivial in implicit state spaces.

## K — Practice

Local task: compare directed queries on0→1→2 and2→1→0; explain reverse-edge construction. Word-ladder127 is a practice extension whose implicit neighbor generation and allowed-word contracts require separate care. Metadata unverified, Not Started.

## L — Worked reasoning

Why best is an upper bound: concatenate a valid source→meeting path with a valid meeting→target path represented by reverse BFS. They may overlap, but the concatenated walk still proves a route of that length; deleting cycles cannot worsen minimum edge count. The stopping lower bound then proves no shorter route remains.

## M — Exercises

1. Trace the displayed chain with smaller-frontier ties.
2. Explain why per-side depths can differ without breaking correctness.
3. Account for reverse graph storage. [Answers](../SOLUTIONS.md#11-bidirectional-bfs).

## N — Interview questions

What does the target-side distance mean? Original distance from a vertex to target. Why full layers? The frontier-depth lower bound must remain valid. Does this return a path? No, distance only.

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

[Previous lesson](../10-grid-graphs/README.md) · [Next lesson](../12-dsu/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
