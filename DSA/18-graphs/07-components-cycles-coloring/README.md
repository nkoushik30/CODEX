# Components, multigraph cycles and bipartite coloring

## A — Contract and terminology

Undirected components label vertices by connected groups, including isolated vertices. `undirectedCycle` recognizes loops and parallel-edge cycles. `bipartite` returns a fresh0/1 assignment or absence. Directed-cycle queries instead use gray/black DFS in lesson08. General graph coloring can need more than two labels; use the [backtracking CSP solver](../../16-backtracking/08-graph-constraints-bound/README.md) for that distinct problem.

## B — Invariant and correctness

Components start a traversal at each unassigned root; reachability is an equivalence relation in undirected graphs, so each traversal finds exactly one group. Undirected DFS skips only its entering edge ID. Encountering another arc to a seen vertex closes a cycle; skipping by parent vertex would hide a parallel second edge.

Bipartite BFS sets every neighbor to the opposite color. A same-color edge closes an odd-length cycle and proves impossibility; otherwise all edges join opposite sides, a valid bipartition. Repeat at every uncolored root. An undirected graph is bipartite iff it has no odd cycle, not iff it has no cycle at all.

## C — Representation

```text
0—1—2    3 isolated
components [0,0,0,1], colors [0,1,0,0]
add2—0: same-color conflict0/2 → odd triangle
parallel0—1 edges: cycle but still bipartite
```

## D — Algorithm steps

For components, mark on queue insertion and increment group ID after exhausting each root. For cycles, explicit frames hold parentEdge and next index. For coloring, initialize−1, seed each new root0 and propagate XOR1. Reject directed input for these undirected APIs. Directed-cycle detection is separately exposed by dfsTopological().isEmpty().

## E — Executable Java

[GraphCore.java](../examples/GraphCore.java) methods components, undirectedCycle and bipartite; [GraphCoreChecks.java](../tests/GraphCoreChecks.java) verifies components against all-pairs reachability, cycles against E>V−componentCount and coloring against every binary assignment on small graphs, including seeded loops/parallel edges.

## F — Normal and edge traces

Components normal edges0–1,1–2 with isolated3 give[0,0,0,1]. Edge V0 gives[] and no cycles; one loop gives cycletrue.

Cycle normal parallel0–1 edges: first is the DFS tree edge; its reverse is skipped by ID, but the second edge back to0 has a different ID and reports a cycle. Edge a single0–1 edge returnsfalse.

Color normal path0–1–2 assigns0,1,0. Edge triangle0–1–2–0 conflicts at a same-color edge and returns absent; isolated vertices each receive0; a self-loop is never bipartite.

## G — Approach comparison

Repeated pairwise reachability can form components but costs more than one series of traversals. DSU supports incremental undirected connectivity/cycle insertion checks. General m-color backtracking is exponential; two-coloring has special parity structure and is linear. Directed weak components need ignored direction; SCCs need mutual directed reachability.

## H — Complexity

Components/cycle/bipartite O(V+E) time and O(V) workspace beyond immutable graph/output. Returned component/color arrays are fresh caller-owned arrays. Explicit cycle frames use O(V) storage, no JVM recursion. The brute assignment oracle costs O(2^V·E) and is restricted to small V.

## I — Recognition

“Groups connected by undirected links” suggests components. “Can split into two groups with every edge crossing?” suggests bipartite parity. A graph can be cyclic and bipartite (even cycle), so keep those questions separate.

## J — Failure modes

Do not test only the source component, skip all arcs to a parent vertex, treat a directed visited edge as a cycle without checking active gray state, or call an arbitrary DFS forest an SCC decomposition. General graph coloring row coverage also references its exact CSP lesson.

## K — Practice

LC547 Number of Provinces (reported Medium),785 Is Graph Bipartite? (Medium),684 Redundant Connection (Medium).35–45 minutes each; Not Started, official verification/access unknown.684's incremental DSU adapter has a narrower simple-tree-plus-edge contract than the general multigraph cycle API.

## L — Worked reasoning

For an undirected multigraph with c connected components, a forest has exactly V−c edges. Every added nonforest edge produces a cycle, so E>V−c characterizes the existence of at least one cycle, including loops/parallel edges. This independent counting check is used by tests, not by the DFS implementation.

## M — Exercises

1. Trace two parallel edges and explain parent-edge IDs.
2. Give a cyclic bipartite graph.
3. Contrast connected, weakly connected and strongly connected. [Answers](../SOLUTIONS.md#7-components-and-coloring).

## N — Interview questions

Why repeat colors from every root? Disconnected components may contain a separate contradiction. Does a returned two-coloring have to use both labels? No, isolated vertices can all use0. Does a directed cross edge imply a cycle? No.

## O — Revision and references

Original implementations/proofs. Retrieved CP-Algorithms DFS/topological/Dijkstra/DSU and earlier BFS references are recorded in [receipts](../../research/source-checks.json); [reference notes](../../REFERENCES.md) describe convention differences. Official LeetCode metadata/access remains unverified; no online submissions claimed.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [547. Number of Provinces](https://leetcode.com/problems/number-of-provinces/) | Medium | Depth-First Search, Breadth-First Search, Union Find, Graph | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#547) | Not Started |
| [785. Is Graph Bipartite](https://leetcode.com/problems/is-graph-bipartite/) | Medium | Depth-First Search, Breadth-First Search, Union Find, Graph, Graph Coloring, Bipartite Graph | Recommended | 40 min | [Three prompts](../../PRACTICE_HINTS.md#785) | Not Started |
| [733. Flood Fill](https://leetcode.com/problems/flood-fill/) | Easy | Depth-First Search, Breadth-First Search, Array, Matrix | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#733) | Not Started |

[Previous lesson](../06-bfs-dfs/README.md) · [Next lesson](../08-topological-order/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
