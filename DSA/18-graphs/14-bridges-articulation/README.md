# Undirected bridges and articulation points with edge IDs

## A — Purpose and contract

cuts requires an undirected multigraph and returns sorted original bridge edge IDs and articulation vertex IDs. A bridge deletion increases component count; an articulation deletion increases it after removing that vertex. Parallel edges and self-loops are supported. Labels/weights do not change this structural query.

## B — Invariant and correctness

tin[v] is discovery time; low[v] is the earliest discovery reachable from v's subtree via tree edges followed by an eligible nonparent edge. After child c returns, edge(v,c) is a bridge iff low[c]>tin[v]: no alternate path escapes to v or above. A nonroot v is articulation iff some child has low[c]>=tin[v]; reaching v itself cannot reconnect the child after v is removed. A DFS root is articulation iff it has more than one DFS child. Skip only the parent edge ID, preserving parallel alternatives.

## C — Model

```text
triangle0—1—2—0 plus edge1—3(id3)
tin [0,1,2,3], low [0,0,0,3]
bridges [3], articulation [1]
```

## D — Steps

Use explicit frames carrying parent vertex/edge, next arc and child count. On a new vertex initialize tin/low. On a seen nonparent target lower with tin[target]. On frame exit propagate child low, test strict bridge and nonstrict articulation conditions; handle roots separately.

## E — Java

[GraphConnectivity.java](../examples/GraphConnectivity.java), compiled with GraphCore.java; [ConnectivityChecks](../tests/ConnectivityChecks.java).

## F — Normal and edge traces

Bridges normal triangle+tail: back edge2→0 lowers low2/low1 to0; child3 has low3=3>tin1=1, so edge3 is the only bridge. Edge two parallel0–1 edges: the second lowers low1 to0, so neither is a bridge; a self-loop is also not a bridge.

Articulation normal1 separates vertex3 from the triangle when removed, while removing0 or2 leaves the rest connected. Edge a two-vertex single edge has no articulation point: deleting either leaves one component, although its edge is a bridge. A root with two tree children is articulation even if ordinary nonroot tests do not apply.

## G — Alternatives

Remove each edge/vertex and recompute components for a simple independent O((V+E)²) style baseline. One low-link DFS shares information across all deletion questions. Dynamic bridge maintenance is a distinct problem; this method audits a fixed snapshot.

## H — Complexity

O(V+E) traversal plus O(B log B) sorting of B bridge IDs, O(V+B+A) state/output for A articulation points. The current sorted-output contract therefore is not strictly linear overall. Explicit frame stack O(V), no recursive JVM frames.

## I — Recognition

Network single-link/single-site failures suggest bridges/articulations. Edge redundancy and vertex redundancy are different. A loop cannot disconnect anything when removed; parallel alternatives protect each other.

## J — Failures

Do not replace > with >= in the bridge test, use the bridge strict comparison for articulation, skip every arc to a parent vertex, count root neighbors instead of DFS children, or forget disconnected outer roots.

## K — Practice

LC1192 Critical Connections in a Network, reported Hard,60 minutes; Not Started, official metadata unverified. The adapter maps bridge IDs back to input endpoints. Local articulation exercises have no invented LeetCode ID.

## L — Worked reasoning

low[child]==tin[parent] means the child can return to its parent by another edge, so the entering edge is not a bridge. But after removing that parent vertex, that return route disappears, so a nonroot parent may still be an articulation point.

## M — Exercises

14. Explain equality versus strict inequality using two triangles joined at one vertex. Trace the two-parallel-edge boundary. [Answers](../SOLUTIONS.md#14-cuts).

## N — Interview checks

Why use edge IDs? Parallel arcs to the same parent are distinct edges. Is a root with one DFS child articulation? No, its child subtree already contains the whole original component after root removal.

## O — References and revision

Original explanations and iterative Java. Pinned CP SCC/bridge/cutpoint/Euler references were retrieved/read on2026-12-09; [receipts](../../research/source-checks.json) record exact URLs/digests. Functional-graph tests use an independent first-repeat model. Official LeetCode metadata/access remains unverified; no online acceptance claimed.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [1192. Critical Connections in a Network](https://leetcode.com/problems/critical-connections-in-a-network/) | Hard | Depth-First Search, Graph, Bridge, Biconnected Component | Must Do | 65 min | [Three prompts](../../PRACTICE_HINTS.md#1192) | Not Started |
| [733. Flood Fill](https://leetcode.com/problems/flood-fill/) | Easy | Depth-First Search, Breadth-First Search, Array, Matrix | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#733) | Not Started |
| [200. Number of Islands](https://leetcode.com/problems/number-of-islands/) | Medium | Depth-First Search, Breadth-First Search, Union Find, Array, Matrix | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#200) | Not Started |

[Previous lesson](../13-strong-components/README.md) · [Next lesson](../15-euler-trails/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
