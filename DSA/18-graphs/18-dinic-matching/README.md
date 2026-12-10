# Dinic blocking flows and bipartite matching with a cover witness

## A — Purpose and contract

Dinic shares the fresh-network/exact-total/augmentation-limit contract in lesson17. A level graph keeps positive-residual edges from level d to d+1. A blocking flow saturates at least one edge on every s–t path of that level graph; it need not be a maximum flow in the unrestricted residual network.

bipartiteMatching takes fixed left/right partition sizes and valid pairs (duplicates allowed), returns a maximum-cardinality matching and an equal-size minimum vertex cover. This is bipartite matching, not weighted or general-graph blossom matching.

## B — Invariant and correctness

BFS levels are shortest residual edge distances. Each blocking phase eliminates all current shortest s–t routes. Newly available reverse arcs point backward relative to the old levels, so shortest distances do not decrease and sink distance strictly increases after a completed phase. There are fewer than V successful phases.

The unit-capacity reduction has source→left, original left→right and right→sink edges. Integral flow1 selects a pair; terminal capacities ensure no vertex is selected twice, so integral flows and matchings correspond. Residual paths are alternating matching improvements. If Z is residual reachable, C=(left outside Z)∪(right inside Z) covers every pair. An uncovered unmatched pair would be traversable; for a matched pair reachability of one endpoint forces the other through its alternating relation. Each matched edge contributes exactly one cover endpoint and unmatched vertices none, so cover size equals matching size, proving both optimal.

## C — Model

```text
L0→R0,R1; L1→R0
first L0—R0 can be rerouted by alternating path
L1→R0→L0→R1
maximum pairs[(0,1),(1,0)], minimum cover left{0,1}
```

## D — Steps

Build levels, initialize current-arc pointers and repeatedly find admissible paths with an explicit stack. Skip exhausted arcs permanently within a phase; prune dead vertices. Push bottleneck flow and continue without resetting pointers. Rebuild levels after blocking exhaustion. For matching, build unit network, run Dinic, read original pair-edge flows and derive the cover from the final residual source side.

## E — Java

[GraphFlows.java](../examples/GraphFlows.java), [FlowChecks](../tests/FlowChecks.java). Compile with Java17; the example is standalone.

## F — Normal and edge traces

Dinic normal lesson17 network: first levels[0,1,1,2] send2 via0→1→3 and2 via0→2→3, blocking at4. Next levels[0,1,2,3] send1 via0→1→2→3, reaching5. Boundary no residual route stops after BFS with value0; long-chain tests avoid recursive stack overflow.

Matching normal displayed pair set initially can choose(0,0), then reroutes to(0,1)/(1,0), cardinality2 and coverLeft[0,1]. Boundary either partition empty returns empty matching/cover; duplicate pair(0,0) twice still allows only one match. A maximal matching of size1 here is not maximum.

## G — Alternatives

Edmonds–Karp performs one shortest-path augmentation per BFS; Dinic reuses a level graph to find a blocking flow. Brute assignment or subset search is a small independent matching oracle. Kuhn's alternating DFS is a simpler separate matching algorithm; this implementation uses the flow reduction, and does not claim to contain Kuhn or Hopcroft–Karp code.

## H — Complexity

Current-arc advances total O(E) per phase; at most E augmentations each traverse O(V) path positions, giving O(VE) blocking work plus level/array costs. General Dinic bound is O(V²E), with conservative O(V²(E+1)) including empty/sparse array overhead here. O(V+E) network/workspace/output. Matching network has N=L+R+2 and M=L+R+inputPairs; the generic bound applies. Unit-network sharper theorems are references, not required performance claims for this lesson.

## I — Recognition

Bipartite assignment with one-use endpoints suggests matching/flow. If endpoints have capacities>1, change the terminal capacities to model b-matching. Weighted preferences require a weighted optimization method rather than maximizing cardinality alone.

## J — Failures

Do not stop after one augmenting path, call any maximal matching maximum, keep a dead current-arc pointer across BFS phases, allow level-nondecreasing cycles in blocking search, or treat an arbitrary graph as already bipartite. Returned vertex-cover sides use local partition indices.

## K — Practice

Local tasks: construct the unit reduction and verify the minimum cover touches every input pair. Compare a greedy maximal matching with the returned optimum. All Not Started. No fabricated judge ID or acceptance claim.

## L — Worked reasoning

Why reverse arcs matter in the example: after L0–R0, L1 has no unused direct partner, but the alternating route unmatches L0–R0 and creates L1–R0 plus L0–R1, increasing size by1. A purely greedy no-rerouting matcher would incorrectly stop at1.

## M — Exercises

18. Derive both phases and the cover; prove no uncovered pair remains. Explain why a unit-capacity flow is integral. [Answers](../SOLUTIONS.md#18-dinic-and-matching).

## N — Interview checks

Is blocking flow globally maximum? Not necessarily; later level graphs can contain longer routes. Why current arcs? Failed/saturated admissible choices need not be retried in the same phase. Why cover equality proves optimum? Every matching needs distinct covered endpoints, so any cover lower-bounds matching size.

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

[Previous lesson](../17-residual-flow/README.md) · [Next lesson](../19-a-star/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
