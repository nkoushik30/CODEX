# Euler trails and Hierholzer with explicit edge witnesses

## A — Purpose and contract

Euler traverses every edge exactly once, while vertices may repeat. euler accepts directed/undirected GraphCore and returns vertex order plus original edge-ID order, or absence. For no edges,V0 yields empty/empty and V>0 yields vertex[0]/empty. Weights are ignored. Hamiltonian paths instead visit every vertex once and are a separate exponential task.

## B — Invariant and correctness

Undirected nonisolated connected graphs admit an Euler circuit iff every degree is even, or an open trail iff exactly two degrees are odd. Directed trails require out−in=1 at a start and−1 at an end, all others0, or all balanced for a circuit, plus suitable nonisolated connectivity.

Hierholzer consumes an unused outgoing edge and pushes its endpoint. When no edges remain at a top vertex, append it on backtrack. Reversing this output splices the closed subtrails in valid order. Stable edge IDs ensure each undirected edge is consumed once despite two arcs. Degree checks ensure legal endpoints; verifying exactly E consumed edges rejects disconnected leftover edge components.

## C — Model

```text
triangle0—1—2—0 plus1—3
start odd vertex1
vertices [1,0,2,1,3]
edges [0,2,1,3]
```

## D — Steps

Count degrees/imbalances, choose an odd/out+1 start when required, otherwise the first active vertex. Maintain per-vertex next arc, a used-edge bitmap and stack entries(vertex,enteringEdge). Pop exhausted vertices and their entering IDs into reversed output. Reject unless all E edge IDs appear; then reverse both lists.

## E — Java

[GraphConnectivity.java](../examples/GraphConnectivity.java), compiled with GraphCore.java; [ConnectivityChecks](../tests/ConnectivityChecks.java).

## F — Normal and edge traces

Undirected normal triangle+tail emits the displayed trail, repeating1 but no edge. Boundary two separate even-degree cycles pass degree tests but leave unused edges and return absent; a loop alone produces vertices[v,v] and its one edge ID.

Directed normal0→1,1→2,2→0,0→3 has start0/end3 and a trail0,1,2,0,3 under insertion order. Boundary two vertices with two parallel0→1 arcs have imbalance+2/−2 and reject before traversal. No-edge behavior is specified separately from a missing trail.

## G — Alternatives

Brute edge-permutation/subset-state search is exponential and useful as a tiny oracle. Repeatedly finding/splicing cycles explains Hierholzer; the stack implements splicing without costly list insertion. Greedily walking unused edges and returning immediately when stuck can miss edges; reversal/splicing is essential.

## H — Complexity

O(V+E) time: each arc cursor advances once and each edge is marked once. O(V+E) cursors/used/stack/output. Euler stack depth can be E+1, so it is not bounded by V. No recursion. Immutable output lists snapshot witnesses.

## I — Recognition

“Use every connection/ticket exactly once” suggests Euler, not shortest path or Hamiltonian. Lexicographic itinerary variants impose extra neighbor ordering and fixed-start conditions; this generic any-start API does not claim that extension.

## J — Failures

Do not test parity without connectivity/consumption, confuse undirected incidences with input edge count, delete the same undirected edge twice, force a circuit start for an open trail, or return a raw backtracking order without reversal.

## K — Practice

Local task: validate each adjacent vertex pair against its edge ID and direction. Reconstruct Itinerary332 is a follow-on requiring a fixedJFK start and lexical ordering; the generic solver is not advertised as its adapter. Metadata unverified, Not Started.

## L — Worked reasoning

A loop contributes2 to undirected degree but one used edge; its stack step returns to the same vertex. Disconnected isolated vertices do not block a trail covering all edges, while a disconnected component containing edges does.

## M — Exercises

15. Trace a directed cycle plus tail and a disconnected pair of cycles. Contrast Euler versus Hamiltonian. [Answers](../SOLUTIONS.md#15-euler).

## N — Interview checks

Why reverse output? Vertices are appended after all outgoing work completes. Why final edge count? It detects leftover edge-bearing components. Must every vertex be visited? Only those incident to used edges; isolated vertices may be irrelevant.

## O — References and revision

Original explanations and iterative Java. Pinned CP SCC/bridge/cutpoint/Euler references were retrieved/read on2026-12-09; [receipts](../../research/source-checks.json) record exact URLs/digests. Functional-graph tests use an independent first-repeat model. Official LeetCode metadata/access remains unverified; no online acceptance claimed.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [733. Flood Fill](https://leetcode.com/problems/flood-fill/) | Easy | Depth-First Search, Breadth-First Search, Array, Matrix | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#733) | Not Started |
| [200. Number of Islands](https://leetcode.com/problems/number-of-islands/) | Medium | Depth-First Search, Breadth-First Search, Union Find, Array, Matrix | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#200) | Not Started |
| [133. Clone Graph](https://leetcode.com/problems/clone-graph/) | Medium | Depth-First Search, Breadth-First Search, Graph, Hash Table | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#133) | Not Started |

[Previous lesson](../14-bridges-articulation/README.md) · [Next lesson](../16-functional-graphs/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
