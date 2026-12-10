# A* with checked consistent potentials and exact costs

## A — Purpose and contract

aStar accepts nonnegative weighted GraphCore, valid source/target and one nonnegative long heuristic per vertex with h[target]=0. It validates global consistency h[u]≤w(u,v)+h[v] for every arc, including unreachable components. Returns exact cost/immutable vertex path or absence. Arbitrary admissible-but-inconsistent heuristics are outside this API and reject if inconsistent.

## B — Invariant and correctness

Define reduced cost w′(u,v)=w+h[v]−h[u], nonnegative by consistency. Along any source→v path, heuristic terms telescope: g′=g+h[v]−h[source]. Ordering by f=g+h[v] is therefore Dijkstra ordering by g′ plus one constant. The nonnegative settlement proof applies, and with h[target]=0, popping the target returns its optimal original cost. Zero heuristic exactly reduces to Dijkstra. No geometry is assumed.

## C — Model

```text
0→1:2,0→2:5,1→2:1,2→3:1,1→3:5
h=[4,2,1,0]
optimal path0→1→2→3 cost4; all f on that route equal4
```

## D — Steps

Clone/validate heuristic, validate every nonnegative arc and exact consistency sum. Initialize g[source]=0, heap by f then g then vertex. Skip stale g entries; on strict relaxation update parent and push exact f/g. Return when target is popped; reconstruct parents back to source. No tentative-cost cutoff is used.

## E — Java

[GraphOptimization.java](../examples/GraphOptimization.java), compiled with GraphCore.java; [OptimizationChecks](../tests/OptimizationChecks.java).

## F — Normal and edge traces

Normal displayed graph: pop0(f4), improve1(g2,f4)/2(g5,f6); pop1 improves2(g3,f4)/3(g7,f7); pop2 improves3(g4,f4); pop3 returns[0,1,2,3],cost4. Boundary source==target returns0/singleton after validation. If no route exists return absent; on edge0→1 cost1, heuristic[2,0] is inconsistent and rejects rather than silently returning an unproved result.

## G — Alternatives

Dijkstra is the zero-heuristic baseline. A useful consistent heuristic can reduce expanded vertices, but this implementation still validates the whole graph first, so it does not promise sublinear total work. An inconsistent admissible heuristic may require reopening logic and a different proof; it is not accepted by this contract.

## H — Complexity

Validation O(V+E). Lazy-heap search O(V+E log(E+1)) arithmetic operations and O(V+E) auxiliary storage in a multigraph, plus path output≤V vertices. BigInteger f/g avoid path/heuristic addition overflow; arithmetic cost depends on bit width. A poor heuristic retains Dijkstra worst-case behavior. No recursion.

## I — Recognition

Use when a proven lower-bound estimate is available and both endpoints are known. Manhattan distance is consistent for unit orthogonal open-grid moves; changing weights/moves requires rechecking. Consistency is a local arc condition stronger than mere admissibility.

## J — Failures

Do not sum f in long, return on first discovery instead of extraction, ignore stale heap entries, use a negative/overestimating heuristic, or claim every heuristic accelerates runtime. The global validation policy is explicit even for source==target.

## K — Practice

Local task: derive Manhattan consistency on four-neighbor unit moves, then contrast weighted teleport edges where it can fail. All learner items Not Started; no judge ID invented for the generic A* API.

## L — Worked reasoning

For0→1 cost2, reduced cost2+h1−h0=0;1→2 gives1+1−2=0;2→3 gives1+0−1=0. Their reduced total0 plus h[source]4 equals original optimum4. The worse0→2 edge has reduced2, so it need not be popped first.

## M — Exercises

19. Trace heap f/g values, prove the telescope identity and explain the invalid[2,0] case. [Answers](../SOLUTIONS.md#19-a-star).

## N — Interview checks

Why target h0? It makes returned target f align with original g and the heuristic contract. Is consistency checked with exact arithmetic? Yes. Does this API serialize a map/grid? No; it consumes the shared graph model.

## O — References and revision

Original implementations/proofs. CP Ford–Fulkerson/Edmonds–Karp, Dinic and matching references were retrieved/read on2026-12-09; [receipts](../../research/source-checks.json) record exact URLs/digests. A* potential and Held–Karp explanations are original and independently tested; no additional external retrieval is claimed. Official problem metadata/access remains unverified.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [733. Flood Fill](https://leetcode.com/problems/flood-fill/) | Easy | Depth-First Search, Breadth-First Search, Array, Matrix | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#733) | Not Started |
| [200. Number of Islands](https://leetcode.com/problems/number-of-islands/) | Medium | Depth-First Search, Breadth-First Search, Union Find, Array, Matrix | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#200) | Not Started |
| [133. Clone Graph](https://leetcode.com/problems/clone-graph/) | Medium | Depth-First Search, Breadth-First Search, Graph, Hash Table | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#133) | Not Started |

[Previous lesson](../18-dinic-matching/README.md) · [Next lesson](../20-traveling-salesman/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
