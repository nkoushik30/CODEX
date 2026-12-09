# Graph extension exercise solutions

Attempt the exercises in the detailed [graph lessons](README.md#detailed-path-algorithms) first. [GraphExercises.java](examples/GraphExercises.java) contains all eight original executable answers, reusing the base path and forest implementations. [GraphExercisesChecks.java](tests/GraphExercisesChecks.java) tests them against path-cost, reachability, exhaustive-grid and forest checks.

## Bellman–Ford 1 — Finite path reconstruction

Run Bellman–Ford and inspect its reachable-negative-cycle flag. If true, `pathTo` throws instead of presenting provisional distances as final. Otherwise form the implicit tight-edge graph: u→v is tight when d[u]+weight(u,v)=d[v]. Every finite shortest path consists of tight edges, and every source-to-target path made entirely of tight edges has total weight d[target] by telescoping.

BFS from the source on tight edges assigns one parent only on first discovery. This avoids cycles in the predecessor relation even when tight edges form zero-cost cycles. Reconstruct backward to source, then reverse. Unreachable targets return an empty list; source-to-source returns `[source]`. Invalid target is rejected. For 0→1=4, 0→2=5, 1→2=−2, path to2 is `[0,1,2]` with cost2; isolated3 has no path.

The extra graph construction/BFS costs O(V+E) time/space beyond Bellman–Ford; reconstructing a path costs O(V) worst case and output length space. The record exposes mutable arrays, so callers must not mutate them before reconstruction. This method intentionally rejects all reconstruction when the source can reach a negative cycle, even if a particular target is unaffected; finer per-target cycle influence is a later extension.

## Bellman–Ford 2 — Detect any negative cycle

Add a synthetic source V with zero-cost directed edges to all original vertices. Run Bellman–Ford from it. Every original component becomes reachable, so a negative cycle anywhere is now in scope. The added edges cannot themselves form a cycle because no original edge leads into the synthetic source. Vertices1↔2 with weights−1 are detected even when original vertex0 is isolated. Empty original graph has no negative cycle.

The graph has V+1 vertices and E+V edges; apply the base implementation's complexity to those counts. Its numeric-range validator also applies to the augmented graph; exceptionally large weights can be rejected rather than overflow.

## Floyd–Warshall 1 — Next-hop paths

Compute all-pairs distances and reject reconstruction if the global negative-cycle flag is true. For each destination t, start reverse BFS at t over incoming tight edges satisfying d[u,t]=w(u,v)+d[v,t]. On first discovery of u through v, assign next[u,t]=v. Because BFS discovery links point toward earlier-discovered vertices, repeated next hops reach t without looping through a zero-cost cycle.

Example: d[0,2]=2, incoming tight edge1→2 with weight−2 discovers1; then0→1 with weight4 discovers0. next[0,2]=1 and next[1,2]=2, giving `[0,1,2]`. An unreachable pair has next=−1 and returns `[]`. A vertex reaches itself via its zero-length path.

Distances cost the base O(V³) Floyd work; constructing all reverse tight-edge searches adds O(V(V+E)); the matrix is O(V²), and edge storage O(E). This avoids a second copy of the Floyd recurrence and explicitly handles zero-cost-cycle reconstruction. It is not a claim that next-hop reconstruction must always use BFS; maintaining next hops during Floyd relaxation is another standard design.

## Floyd–Warshall 2 — Transitive closure

Replace weighted min-plus by boolean OR/AND: reach[i,j] |= reach[i,k] && reach[k,j], with k outermost. Diagonal is true for zero-edge paths, even isolated nodes. Input edges set direct reachability. The invariant is reachability using only processed intermediate vertices, so the same two-case split proves correctness. Edge weights are ignored. Time O(V³), space O(V²). A graph with a negative cycle still has meaningful reachability even though some shortest distances do not exist.

## 0–1 BFS 1 — Arrow-change grid

Each cell is a vertex. For each legal move, edge cost is0 if the cell's arrow points that direction and1 otherwise. Directions are1=right,2=left,3=down,4=up. Run 0–1 BFS from top-left to bottom-right. A one-cell grid costs0. The grid `[[1,1,3],[3,2,2],[1,1,4]]` has a zero-cost route through all rows; a grid of up arrows generally needs paid moves.

The edge cost charges the arrow at the departure cell. A nonnegative-cost shortest walk can have cycles removed without increasing cost, so an optimal simple path exists and no cell needs more than one departure change. This justifies interpreting cost as changed cells along the chosen route. Rectangular shape and every direction are validated; the input is not mutated. With R·C cells and at most four outgoing edges each, time/space are O(RC). The implementation builds explicit edges for clarity; an implicit-neighbor version can save edge-object allocation.

## 0–1 BFS 2 — Distance budget

Run one 0–1 BFS and count finite distances≤K, including the source when K≥0. Explicitly exclude the infinity sentinel even when K is a very large long. A negative budget counts nothing because all supported edges have nonnegative weights. For a zero-cost-connected set of three vertices plus one isolated node, budget0 counts3. Search plus scan costs O(V+E), O(V+E) retained graph/frontier workspace.

## Spanning forests 1 — Verify membership, acyclicity and component coverage

`verifiesForest` first checks that each selected edge occurrence exists in the undirected input multiset with the same weight, allowing reversed endpoint orientation. It removes matched occurrences so duplicates cannot be reused indefinitely. Build selected adjacency and label each selected connected component with BFS. Reject unless selected-edge count equals V−selectedComponents; an undirected connected subgraph is a tree exactly when it has vertices−1 edges, including the rejection of self-loops and parallel-edge cycles.

Finally require every original edge's endpoints to have the same selected component label. Since selected edges are a subset, this proves that exactly each original connected component is spanned. This verifies spanning-forest validity, not minimum weight; use the independent optimum oracle or cut proof for minimality. The educational edge-multiset matching uses O(FE) time for F chosen edges, plus O(V+E+F) validation/adjacency work and storage. A normalized edge-count map can improve matching if needed.

## Spanning forests 2 — Dense Prim

Use a square symmetric `Long[][]` matrix, where null means missing edge. Zero/negative weights remain legitimate. Keep best crossing weight and parent for every unvisited vertex. Scan all V candidates to select the minimum best weight, accept its connecting edge if it has a parent, and relax its row. If no candidate has a finite best value, start another component at an unvisited vertex with artificial cost0; that seed is not a selected graph edge.

This is the same cut-property greedy proof as heap Prim. A V-vertex graph uses O(V²) scanning/validation time, O(V) extra arrays plus result, and input matrix O(V²). Asymmetry is rejected, isolated vertices count as components, and an empty matrix returns an empty forest. Checked long accumulation rejects overflow. Tests compare it with Kruskal on generated symmetric matrices, including missing and negative-weight edges.

## Local validation scope

The extension suite checks250 generated path graphs with negative-edge DAGs/nonnegative cycles,200 tiny grids against exhaustive simple-path search, and200 dense forests against Kruskal plus independent selected-forest BFS verification. It includes source/global negative-cycle scope, zero-cost next-hop cycles and self-loop rejection. These are local executions; no online judge submissions are claimed.

## 5. Graph model

Parallel0–1 IDs0/1 create two arcs each direction; loop1 creates two more row1 incidences. Matrix[[0,2],[2,2]], degrees2/4. Records contain immutable primitive values, so freezing list structure suffices for ownership. A DAG is directed acyclic; an undirected forest is a union of trees. Neither term can replace the other without changing direction semantics.

## 6. BFS and DFS

Sources0/3 in the lesson graph produce distances[0,1,1,0,-1]. Vertex3's parent is itself, so its path is[3] rather than a path through0. Copies prevent caller edits from corrupting later path queries. For edges0→1,1→2,2→3,0→3 in that neighbor order, DFS first follows length3 to3; BFS finds direct length1. FIFO first discovery minimizes edges; recursive preorder does not.

## 7. Components and coloring

When DFS enters1 from0 by edge0, only edge0 is skipped on return; edge1 between the same vertices closes the2-edge multigraph cycle. A square0–1–2–3–0 is cyclic but has colors0/1/0/1. Undirected connectivity uses unoriented reachability; weak directed connectivity ignores direction; strong connectivity requires paths both ways. A directed chain is weakly connected but has singleton SCCs.

## 8. Topological order

Two parallel0→1 arcs give indegree1=2. Emitting0 decrements twice and queues1 only at0, not after the first decrement. Gray means the vertex remains on the active DFS path, so an edge to it closes a cycle. Black means its descendants finished; an edge to black may simply be a DAG dependency. The outer loop/root queue must cover disconnected vertices, including an otherwise hidden cycle.

## 9. Weighted paths

DAG0→1=4,0→2=5,1→2=−2 yields[0,4,2]. In the nonnegative lesson graph, d1 starts4 and improves2 via2; pending distance4 is discarded later. Two MAX edges have exact sum18446744073709551614; null represents unreachable separately. Bellman source detection only reports cycles reachable from that source; a super-source reaches every component for a global check. Negative edges without negative cycles can still have finite minima.

## 10. Grid graphs

[[1,0],[0,1]] has two four-connected islands. Same-color replacement must return its deep copy early or use separate marks; otherwise recoloring does not distinguish discovered cells and repeated queueing can occur. A key/door problem needs state(cell,keyMask): visiting a cell before acquiring a key must not suppress a later visit with that key. Manhattan distance is only a lower bound when obstacles block direct routes.

## 11. Bidirectional BFS

On0→1→2→3, the smaller-frontier tie chooses forward each time, discovering layers1/2/3 and best3; next depth sum3 proves termination. Different per-side depths are safe because each side still completes one whole layer before updating its depth. Target traversal must follow incoming original edges. Reversing directed adjacency costs O(V+E) time/storage; the undirected immutable reverse can reuse the same object. Concatenated meeting paths may be walks, but still provide a valid upper bound.

## 12. DSU

Rank merges0/1 and2/3 make ranks0=1,2=1; merge0/2 attaches2 to0 and increments rank0 to2. Parent3 remains2 until find3 follows3→2→0 and compresses3 directly to0. Rank stays2 as a historical upper bound. Validate both endpoints before find so an invalid union cannot even cause partial compression. A node attached by size enters a group at least twice as large, so it changes ancestor height O(log n) times; the stronger α(n) amortized theorem also uses compression and a deeper analysis. DSU merges undirected equivalence classes and does not discover directed SCCs.

## 13. Strong components

Kosaraju finishes3/2/1/0 and reversed traversal finds0/1 then2/3. Tarjan pops3/2 first and1/0 second; numeric IDs differ but pairwise membership agrees. Adding3→0 closes a directed cycle through both groups, making all four mutually reachable. A DFS frame ends when a vertex's outgoing scan finishes; Tarjan's active component membership may persist beyond that frame until the SCC root pops it.

## 14. Cuts

Two triangles sharing v have no bridge: every edge lies on a cycle. Removing v separates the two remaining pairs, so v is articulation. A child subtree that can return to v has low==tin[v], preventing its entering edge from being a bridge, but that return disappears when v itself is removed. Parent-edge ID skipping permits a second parallel edge to lower low[child]; parent-vertex skipping would lose it. Root articulation depends on more than one DFS child, not ordinary degree.

## 15. Euler

For directed0→1→2→0 plus0→3, out−in is+1 at0 and−1 at3, so use0. Under insertion order traversal builds the cycle before tail and reversed finish output is0,1,2,0,3. Two disconnected cycles satisfy degree balance but only one is consumed; edge-count verification rejects. Euler may revisit0 and must use all edges. Hamiltonian instead uses each vertex once and can leave edges unused, so the cycle+tail has different feasible requirements.

## 16. Functional graphs

From4, successive vertices for k0..6 are4,3,1,2,3,1,2. Its entry is3 at tail depth1. Vertex1 cannot reach4 because successor motion never leaves the cycle for an incoming branch. Vertices0 and4 share a basin/cycle but neither can reach the other; cycle equality alone is insufficient for tail targets. The tail jump uses O(log n) bits, while remaining long steps are reduced modulo cycle length before indexing. Empty topology has no queryable vertex; self-loops are rings of length1.

## 17. Flow

DFS uses paths0–1–2–3 at1,0–1–3 at2,0–2–3 at2; Edmonds–Karp uses0–1–3 at2,0–2–3 at2,0–1–2–3 at1. Both produce original edge flows[3,2,1,2,3]. Vertex1 receives3 and sends1+2; vertex2 receives2+1 and sends3; total5. Residual source cannot leave0, so cut{0} has capacity3+2=5, matching flow and proving optimality. Two parallel MAX edges need two augmentations; a cap1 throws while the input list remains unchanged. No result is returned with an unproved optimum. To expose reverse rerouting, source→L0/L1, L0→R0/R1, L1→R0, R0/R1→sink all capacity1: first choosing L0–R0 needs the reverse R0→L0 later to reach matching size2.

## 18. Dinic and matching

First BFS levels[0,1,1,2] admit only0–1–3 and0–2–3, pushing2+2=4. Remaining0–1–2–3 has length3, appears in the next level graph and pushes1. Each blocking phase removes all shortest residual routes, so the next sink level increases. In the matching example, augment L1→R0→L0→R1 cancels(0,0) and selects(1,0)/(0,1). Final coverLeft{0,1} covers all pairs and has size2, equal to the matching. More generally C=(L outside Z)∪(R inside Z): an uncovered unmatched edge would extend residual reachability, while matched endpoints have coupled reachability through alternating edges. Every matching needs at least one distinct cover vertex per edge, so equality certifies both optima.

## 19. A-star

For h[4,2,1,0], optimal route edges have reduced cost w+h[v]−h[u]=0. Source f4; after0 heap contains1(g2,f4),2(g5,f6);1 improves2(g3,f4) and3(g7,f7);2 improves3(g4,f4); extracting3 returns cost4. Reduced path costs telescope to g+h[end]−h[start], so consistent h yields Dijkstra on nonnegative reduced edges. On0→1 cost1, h[2,0] violates2≤1+0 and is rejected. Zero h is a valid baseline. Full graph validation remains part of runtime even when a heuristic prunes search.

## 20. TSP

DP[{0}][0]=0; transition to an unused vertex adds its edge and updates the cheapest prefix with the same visited set/last. For the sample optimum0→2→3→1, cost15+30+25=70; adding1→0=10 gives80. Omitting closure would solve a path problem and could accept a tour that cannot return home. A cheaper prefix for identical(mask,last) can replace any more expensive one without changing suffix feasibility, proving optimal substructure. Parent bytes fit because n≤18; total cost still needs BigInteger. n1 has a zero-edge tour[0], not a required self-loop.

## 21. Selection

Signed DAG→topological relaxation, with an exact distance array and no cycle. Reachable negative cycle→Bellman flag that invalidates unqualified finite shortest distances; a global query needs all-component scope. Capacity network→flow with conservation, original edge bounds and an equal cut witness. All tickets once→Euler with edge IDs, direction/degree/connectivity plus any fixed-start/lexical rules required by the caller. DSU does not replace SCC, MST does not replace shortest path, and a Hamiltonian cycle is not an Euler trail.
