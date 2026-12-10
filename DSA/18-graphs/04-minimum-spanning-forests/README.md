# Minimum spanning forests: Kruskal and Prim

## A — Concept overview

An undirected connected graph may have many spanning trees. A minimum spanning tree (MST) connects every vertex with V−1 edges and minimum total weight. For a disconnected graph, build a minimum spanning tree for each connected component: together they form a minimum spanning forest (MSF). With C components the forest has V−C edges. Negative edge weights are valid; directionality is not. A directed minimum branching is a different problem.

Use spanning forests for minimum-cost network interconnection when the objective is the sum of selected link costs. Do not use an MST to answer shortest paths: in triangle A–B=2, B–C=2, A–C=3, the MST path A→C costs 4 although the shortest graph path costs 3. Self-loops never help connect distinct components; parallel edges may help if the cheaper one is selected. Distinct weights imply a unique MST, but equal weights can permit multiple equally good answers.

Prerequisites are undirected edges, connected components, greedy exchange arguments, sorting, heaps, and DSU for Kruskal.

## B — Cut property and correctness

A cut partitions vertices into two nonempty sets. Suppose a partial forest F is contained in some optimum spanning forest, and a cut is respected by F (no edge of F crosses it). Let e be a minimum-weight edge crossing that cut within an original connected component. There is an optimum containing F and e: add e to the optimum, which creates a cycle; that cycle contains another cut-crossing edge f. Since weight(e) ≤ weight(f), replacing f by e keeps connectivity, removes the cycle, and does not increase weight. This is the exchange argument. Ties allow arbitrary choices of a minimum crossing edge.

Kruskal scans all edges from lightest to heaviest and accepts an edge iff its endpoints are in different DSU components. For the cut around one such component, all lighter crossing edges would already have merged components if available; the accepted edge is safe. Every acceptance decreases component count by one, so at most V−C edges are accepted. After scanning all edges no original component remains split, proving spanning.

Prim grows one connected tree from a start vertex. Among edges from the visited set to an unvisited endpoint, accept the lightest. This is exactly a cut-property choice. When no frontier edges remain, the connected component is complete; restart at the next unvisited vertex to cover disconnected input. A lazy heap retains stale edges whose destination is already visited; skip them when popped.

## C — Visual representation

```mermaid
graph LR
  a["0"] ---|4| b["1"]
  a ---|1| c["2"]
  b ---|2| c
  d["3"] ---|minus 3| e["4"]
```

The triangle and the isolated two-node component need three total forest edges. Choose 3–4 at −3, 0–2 at 1, and 2–1 at 2. Total cost is 0; components=2.

## D — Algorithms

**Kruskal:** validate all undirected endpoints; copy and sort edges by weight using a safe comparator; initialize each vertex as its own set; scan edges; union and accumulate only if roots differ; return accepted edges, cost and component count. The input list is not sorted in place.

**Prim:** build symmetric adjacency lists; loop over every vertex; if unvisited start a component and enqueue incident edges; repeatedly pop minimum; skip if destination visited; otherwise accept, mark destination and enqueue its edges toward unvisited vertices. Return forest, cost and number of starts. No null entries are put in the heap.

## E — Java implementation

[MinimumSpanningForest.java](../examples/MinimumSpanningForest.java) contains complete `kruskal`, `prim` and iterative `Dsu` implementations. Its result record exposes the checked long total, an immutable list of selected edge records, and component count. `Math.addExact` rejects intermediate accumulator overflow rather than silently wrapping. Run `bash DSA/scripts/verify.sh` from the repository root; [independent subset-oracle checks](../tests/MinimumSpanningForestChecks.java) compare both implementations against brute force.

## F — Two worked dry runs

### Normal two-component graph

| Step | Sorted edge | DSU components before | Decision | Cost after | Components after |
|---:|---|---|---|---:|---:|
| 0 | — | {0},{1},{2},{3},{4} | Seed | 0 | 5 |
| 1 | 3–4: −3 | 3 and 4 separate | Accept | −3 | 4 |
| 2 | 0–2: 1 | 0 and 2 separate | Accept | −2 | 3 |
| 3 | 1–2: 2 | 1 separate from {0,2} | Accept | 0 | 2 |
| 4 | 0–1: 4 | Both in {0,1,2} | Reject cycle | 0 | 2 |

Prim starting at 0 sees candidate 0–2=1 before 0–1=4. It accepts 0–2, then 2–1=2; stale 0–1 is skipped. Start 3 next and accept 3–4=−3. Different acceptance order, same optimum cost and components.

### Parallel edges and negative self-loop

Vertices 0,1; edges 0–0=−100, 0–1=9, 0–1=−2. Kruskal first rejects the self-loop because union(0,0) cannot join components, then accepts −2 and rejects 9. Prim marks 0 visited; the self-loop leads to an already visited vertex and is skipped; −2 reaches 1 before 9. Both return cost −2 with one component. Isolated vertices still count as components; V=0 returns empty forest and cost zero.

## G — Baseline and improvements

Enumerate every subset of E edges, retain acyclic subsets preserving original component connectivity, then minimize cost. This is exponential and suitable only for tiny test oracles. The tests do precisely that for up to nine edges, using separate reachability code instead of the production DSU. Kruskal replaces subset enumeration with sorting and safe greedy unions. Prim grows a frontier instead; neither always dominates the other.

For dense graphs, array-based Prim can achieve O(V²) without a heap and can avoid storing all pairwise edges when weights can be calculated on demand. This implementation is lazy heap Prim, which has different memory bounds.

## H — Complexity

Kruskal copies E edges and sorts in O(E log E); DSU operations take amortized O(α(V)) with union-by-size and path compression. Total O(V + E log E + Eα(V)), extra O(V+E) including sort copy and DSU. For parallel edges E can exceed V², so state E log E rather than silently replacing log E with log V.

Lazy Prim builds O(V+E) adjacency entries and may hold O(E) candidate edges; heap pushes/pops cost O(log E). Total O(V+E log E), auxiliary O(V+E), selected result O(V−C). For empty-edge input the V scan remains. No recursive call stack is used. DSU root search is iterative and compresses visited links, avoiding recursion depth concerns.

## I — Recognition

Look for undirected minimum total connection cost covering every component or vertex. Verify that cycles are unnecessary under the exact objective. Shortest-route queries, minimum-cost flow, directed branching and constraints requiring exactly k special edges are not solved by ordinary MST selection without further reasoning.

## J — Common mistakes

- Stopping after the first component in Prim loses disconnected vertices.
- Rejecting negative edges confuses MST with Dijkstra restrictions.
- Comparing edge weights by subtraction can overflow; use `Comparator.comparingLong`.
- Counting equal node values as identical vertices corrupts connectivity; endpoints are integer identifiers.
- Requiring V−1 edges on disconnected input is impossible; return V−C and a forest.
- Assuming one unique edge set under ties makes valid answers look incorrect; test weight and spanning/cycle properties.

## K — Directly related practice candidates

All title/ID/difficulty/tag/access fields remain **officially unverified**. The reported labels below come from the pinned secondary metadata in [problems.json](../../problems.json), not a current official-page check. Access/premium status is unknown; if a page is unavailable, use the original local exercises while checking a free alternative. Rows explicitly identify adaptations/prerequisites rather than claiming one unchanged algorithm solves every task.

| Problem ID and title | Reported difficulty* | Pattern / adaptation | Priority | Suggested time | Status |
|---|---|---|---|---|---|
| [1584. Min Cost to Connect All Points](https://leetcode.com/problems/min-cost-to-connect-all-points/) | Medium | Minimum geometric connection cost | Must Do | 35 min | Not Started |
| [1489. Find Critical and Pseudo-Critical Edges in Minimum Spanning Tree](https://leetcode.com/problems/find-critical-and-pseudo-critical-edges-in-minimum-spanning-tree/) | Hard | Critical/pseudo-critical MST edges; advanced extension | Advanced | 55 min | Not Started |
| [684. Redundant Connection](https://leetcode.com/problems/redundant-connection/) | Medium | DSU cycle detection prerequisite, not an MST optimization task | Must Do | 35 min | Not Started |

Attempt problems independently before reading [the separate chapter solutions](../SOLUTIONS.md). Official numeric constraints and judge acceptance are not claimed.
## L — Worked representative task

Given the five-vertex graph in C, compute the minimum total edge cost to connect every original component and report how many components remain. Brute-force subsets expose the connectivity/cycle conditions but are exponential. Sort-and-union selects the three edges in F; the cut proof establishes minimality; the result is cost 0, three chosen edges, two components. Empty input and parallel/self-loop cases are handled in F. Use either provided implementation and verify selected forest size V−C in addition to cost.

## M — Exercises

1. Reconstruct component membership from the returned forest using BFS and verify that every input edge's endpoints remain in the same forest component. Expected sample groups are {0,1,2} and {3,4}.
2. Implement dense Prim on a matrix of nullable/missing edges and compare cost with Kruskal on generated graphs. Do not use zero as a missing-edge sentinel because legitimate zero-cost edges exist.

[Separate runnable answers](../SOLUTIONS.md) now implement BFS forest verification and dense Prim, with generated checks. Official metadata and practice-mapping review remain open.

## N — Interview questions

**Can weights be negative?** Yes; cut/exchange proofs do not require nonnegative weights. **Why ignore self-loops?** They create a cycle and cannot reduce component count. **Can an MST answer shortest path?** Not generally; see the triangle counterexample. **Follow-up: second-best tree?** Investigate replacing a tree-path maximum after adding a non-tree edge, with careful tie handling. **Can online additions be handled?** DSU handles connectivity, but maintaining a minimum-cost tree under updates requires more machinery.

## O — Revision

Remember safe cut edges, component count decreasing on each successful union, and lazy-heap stale-edge rejection. Five checks: (1) Prove the exchange step. (2) Explain disconnected input. (3) Trace parallel edges. (4) Derive heap/sort complexity with E. (5) Give a shortest-path counterexample. Keep these algorithms distinct from directed-graph shortest paths.

## References

[CP-Algorithms Kruskal source, pinned revision](https://github.com/cp-algorithms/cp-algorithms/blob/9392ad98aabadd2bc2feab65b91881918dfe560e/src/graph/mst_kruskal.md) was retrieved and read on 2026-12-09. Its algorithm and cut-property discussion were used for cross-checking; the explanations, Java implementation and tests here were written for this handbook. [Research receipts](../../research/source-checks.json) contain source hashes.

[Previous: graph overview](../README.md) · [Chapter home](../README.md) · [Main handbook](../../README.md) · [Next: graph practice](../PROBLEMS.md) · [Practice problems](../PROBLEMS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [733. Flood Fill](https://leetcode.com/problems/flood-fill/) | Easy | Depth-First Search, Breadth-First Search, Array, Matrix | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#733) | Not Started |
| [200. Number of Islands](https://leetcode.com/problems/number-of-islands/) | Medium | Depth-First Search, Breadth-First Search, Union Find, Array, Matrix | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#200) | Not Started |
| [133. Clone Graph](https://leetcode.com/problems/clone-graph/) | Medium | Depth-First Search, Breadth-First Search, Graph, Hash Table | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#133) | Not Started |

[Previous lesson](../03-zero-one-bfs/README.md) · [Next lesson](../05-model-construction/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
