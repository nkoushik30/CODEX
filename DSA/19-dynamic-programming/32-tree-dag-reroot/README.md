# DP on trees, DAGs and bounded graph-state layers

## A — Purpose and contract

This lesson reuses complete Java implementations rather than duplicating them. TreeDynamic handles proper binary trees/general undirected trees under its documented validation. GraphCore.dagDistances requires a DAG; GraphPaths.bellmanFord expands bounded-edge walk layers and reports source-reachable negative cycles. Graph cycles do not magically become valid recursive memo states.

## B — State and correctness

Tree independent set: take(v)=weight(v)+sum skip(child); skip(v)=sum max(take,skip). Tree subproblems separate only after a proper parent/child structure is established. Vertex cover instead has take=1+sum min(childStates),skip=sum take(child).

Reroot distance sums: after computing subtree sizes and root sum, moving root across edge to child c decreases distance to size[c] nodes by1 and increases the other n−size[c] by1. Thus answer[c]=answer[parent]+n−2size[c].

A DAG path state relaxes predecessors in topological order. General signed graph walks can use state(edgeBudget,vertex): snapshot Bellman passes depend only on the previous budget layer, even when the original graph cycles.

## C — State diagram

```text
path0—1—2: subtree sizes from0 [3,2,1]
distance sums [3,2,3] via3+3−2*2=2, then2+3−2*1=3
```

## D — Algorithm steps

Follow the canonical code’s ownership/topology validation. Compute child states bottom-up; for reroot do a second parent-before-child pass. For DAG paths obtain a cycle-checked topological order. For bounded-edge relaxation retain previous-round values and propagate a negative-cycle flag rather than labeling provisional values finite optima.

## E — Executable Java

[TreeDynamic.java](../../13-trees/examples/TreeDynamic.java), [tree DP](../../13-trees/18-tree-dynamic-programming/README.md), [rerooting](../../13-trees/19-rerooting-distance-sums/README.md), [GraphCore](../../18-graphs/examples/GraphCore.java) and [Bellman–Ford](../../18-graphs/01-bellman-ford/README.md). These have historical executed evidence; no rerun after the waiver.

## F — Normal and boundary dry runs

Tree normal root3 with children2/4: take3,skip6, optimum6; minimum vertex cover1(root), not independent-set complement weighted profit. Boundary an isolated negative node has independent-set0(empty allowed), vertex-cover0, distance sum0; null gives empty results.

Reroot normal three-node path has[3,2,3]; singleton[0]. DAG normal0→1cost4,1→2cost−2 gets[0,4,2]. Boundary a directed cycle rejects DAG order; a reachable negative cycle makes general shortest-walk minima invalid and is flagged.

## G — Approaches

Tree DP, rerooting and DAG relaxation all exploit dependency order. Running one BFS per possible tree root is a slower O(n²) distance-sum baseline; rerooting shares changes in O(n). Arbitrary cyclic memoization needs more than a visited flag: solve equations, layered state or a different graph algorithm as appropriate.

## H — Complexity

Tree/reroot O(n) work/storage for the canonical iterative structures, checked long sums/int node values. DAG O(V+E) exact operations; Bellman snapshot layers O(VE) with its fixed-width guard contract. State expansion can turn cyclic topology into an acyclic layer dependency but adds a dimension.

## I — Recognition

If parent subproblems become independent after fixing a local state, tree DP may apply. If every-root answers differ by a local edge transfer, seek rerooting. If a graph state includes a decreasing budget, distinguish that state DAG from the original cyclic graph.

## J — Mistakes and failures

Do not apply subtree independence to shared-node graphs, reroot with the wrong subtree side, call a DFS ordering topological without cycle checks, return provisional negative-cycle distances, or promise arbitrary-graph longest-simple-path polynomial DP.

## K — Practice

Shared LC337 House Robber III,834 Sum of Distances in Tree and graph path practice. Reported metadata/access remain unverified; canonical source/adapters are preserved. No new unique-problem counts are invented by reusing them.

## L — Worked reasoning

Weighted independent set3/2/4 chooses children6, while unweighted cover chooses root1 because it touches both edges. Same tree, different objectives/combine operators. Moving root0→1 on a3-path moves2 vertices closer and1 farther, net−1.

## M — Exercises

32. Derive all child-state transitions, reroot3/2/3 and contrast DAG/edge-budget dependencies. [Answers](../SOLUTIONS.md#32-shared-graph-dp).

## N — Interview checks

Why reroot n−2size? One group gets−1, its complement+1. Is every graph recurrence DP? Only after the state/order and solution semantics are justified.

## O — Revision and references

Original derivations and manually worked traces. Further execution/testing was explicitly skipped at the user’s request on2026-12-10. Historical checks of reused examples remain historical, not a claim about newly generated code. See [validation policy](../../VALIDATION_REPORT.md), [actual research receipts](../../research/source-checks.json) and [references](../../REFERENCES.md).

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [121. Best Time to Buy and Sell Stock](https://leetcode.com/problems/best-time-to-buy-and-sell-stock/) | Easy | Array, Dynamic Programming | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#121) | Not Started |
| [70. Climbing Stairs](https://leetcode.com/problems/climbing-stairs/) | Easy | Memoization, Math, Dynamic Programming | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#70) | Not Started |
| [53. Maximum Subarray](https://leetcode.com/problems/maximum-subarray/) | Medium | Array, Divide and Conquer, Dynamic Programming | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#53) | Not Started |

[Previous lesson](../31-dp-optimization/README.md) · [Next lesson](../33-bitmask-tsp/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
