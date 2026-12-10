# FIFO distances and recursive-style iterative DFS

## A — Contract and terminology

`bfs(int... sources)` computes unweighted distances from the nearest source, ignoring edge weights. Empty sources make all vertices unreachable; duplicate sources are harmless. Distances use−1 for unreachable and roots have parent[root]=root. `pathTo` returns an immutable source→target path or empty. `dfs(source)` returns preorder in insertion-neighbor order, only over reachable vertices.

## B — Invariant and correctness

BFS marks at enqueue, so each vertex enters the queue once. FIFO order processes distance d before d+1; the first discovered route to a neighbor has minimum edge count. Parent edges point to the preceding layer, making reconstruction finite. DFS frames retain `(vertex,next-neighbor-index)`, exactly simulating suspended recursive calls. Seen is permanent for traversal, unlike path-local marks in backtracking.

## C — Representation

```text
directed0→1,0→2,2→1,1→3; vertex4 isolated
BFS distances [0,1,1,2,-1], pathTo3 [0,1,3]
DFS preorder [0,1,3,2]
```

## D — Algorithm steps

BFS initializes all valid distinct sources before scanning, uses addLast/removeFirst, and snapshots distance arrays on access. DFS marks/records source, inspects one next arc from the top frame and pushes only unseen targets; pop exhausted frames. This preserves recursive neighbor order without recursion-depth failure.

## E — Executable Java

[GraphCore.java](../examples/GraphCore.java) methods bfs, Bfs.pathTo and dfs. [GraphCoreChecks.java](../tests/GraphCoreChecks.java) compares BFS with Floyd edge-count distances and DFS with a recursive oracle on small graphs, plus a20,000-vertex explicit-frame chain. The older GraphAlgorithms.java is preserved as an introductory example; this class supplies the more explicit ownership/representation contract.

## F — Normal and edge traces

BFS normal displayed graph: dequeue0 discovers1/2 at1; dequeue1 discovers3 at2;2 cannot improve1;3 ends;4 stays−1. Edge source3 yields distance3=0 and path[3], while target4 is unreachable/empty. Empty sources yield all−1.

DFS normal follows0→1→3, exhausts3/1, returns to0 then visits2; its arc2→1 is skipped. Edge a self-loop at the source is skipped as seen and source appears once. Invalid source throws rather than allocating a misleading result.

## G — Approach comparison

Repeated relaxation of unweighted edges is a slower baseline. BFS exploits equal edge cost; Dijkstra is needed for nonnegative unequal costs. A stack that pushes all neighbors at once can produce a different DFS order, especially with cross edges. Explicit frames mirror recursive suspension and are useful for postorder algorithms.

## H — Complexity

Each run O(V+E) time, O(V) arrays/queue/frames, plus O(R) returned traversal/path for R vertices. Bfs.pathTo costs O(path length); distances accessor copies O(V). Reconstructing all target paths separately can total O(V²) even though BFS itself is linear. DFS has no JVM recursive frames.

## I — Recognition

Use BFS for minimum edge-count distance; DFS for a deep traversal/entry-exit structure. Disconnected whole-graph tasks need an outer root loop. If all sources start simultaneously, enqueue them together rather than run one BFS per source.

## J — Failure modes

Do not use push/pop at one deque end for BFS, mark only on dequeue and allow duplicates, claim DFS's first route is shortest, or share a mutable parent/distance array with callers. Parent roots, not one global source field, identify origins for multisource paths.

## K — Practice

Local task: compare the displayed BFS and DFS orders and reconstruct every path. Review LC733/200 for implicit grids and graph cloning133 for identity preservation (cloning remains a separate task). Metadata unverified, Not Started.

## L — Worked reasoning

Why is source0→3 distance2 despite0→2→1→3 length3? FIFO discovers1 at layer1 and its neighbor3 at layer2 before any layer3 route could improve it. DFS may happen to find the same route here, but changing adjacency order can make DFS take the longer one first.

## M — Exercises

1. Trace sources[0,3] in the displayed graph.
2. Explain why copying distance arrays matters.
3. Give a DFS-first route longer than a BFS route. [Answers](../SOLUTIONS.md#6-bfs-and-dfs).

## N — Interview questions

Does BFS use weights here? No. Why are parent chains acyclic? Distances strictly decrease toward a source. How is recursive order retained iteratively? Store each frame's next-neighbor index.

## O — Revision and references

Original implementations/proofs. Retrieved CP-Algorithms DFS/topological/Dijkstra/DSU and earlier BFS references are recorded in [receipts](../../research/source-checks.json); [reference notes](../../REFERENCES.md) describe convention differences. Official LeetCode metadata/access remains unverified; no online submissions claimed. The pinned BFS Java illustration discrepancy is documented in the shared reference notes; this implementation explicitly uses FIFO.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [733. Flood Fill](https://leetcode.com/problems/flood-fill/) | Easy | Depth-First Search, Breadth-First Search, Array, Matrix | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#733) | Not Started |
| [200. Number of Islands](https://leetcode.com/problems/number-of-islands/) | Medium | Depth-First Search, Breadth-First Search, Union Find, Array, Matrix | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#200) | Not Started |
| [133. Clone Graph](https://leetcode.com/problems/clone-graph/) | Medium | Depth-First Search, Breadth-First Search, Graph, Hash Table | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#133) | Not Started |

[Previous lesson](../05-model-construction/README.md) · [Next lesson](../07-components-cycles-coloring/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
