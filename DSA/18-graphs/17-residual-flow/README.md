# Flow fundamentals, Ford–Fulkerson and Edmonds–Karp

## A — Purpose and contract

A directed edge capacity bounds a nonnegative per-edge flow. Every nonterminal vertex conserves flow; source net outflow equals sink net inflow. GraphFlows accepts integral nonnegative long capacities, distinct valid terminals and a positive augmentation budget. Self-loops reject (removing them does not change s–t maximum value); parallel/antiparallel edges are supported separately. Each call builds fresh residual state and returns exact BigInteger total, per-input-edge flows, residual source side and cut capacity.

## B — Invariant and correctness

An original edge with flow f has forward residual c−f and its paired reverse residual f. Sending δ on a residual path preserves capacity bounds and conservation, increasing total by δ. Reverse arcs allow undoing earlier routing choices; they are not optional bookkeeping.

Every source/sink cut upper-bounds feasible flow by conservation. When no positive-residual s–t path remains, let S be residual-reachable vertices. Sink is outside S; all original S→outside edges are saturated and all original outside→S flows are zero. Thus flow value equals this cut capacity, proving maximum flow/minimum cut. Integral capacities make every augmentation increase value by at least1, giving finite termination, although arbitrary path selection may be slow.

## C — Model

```text
capacities: 0→1:3,0→2:2,1→2:1,1→3:2,2→3:3
source0, sink3; cut {0} capacity3+2=5
one optimum edge flows[3,2,1,2,3]
```

## D — Steps

Validate all inputs, create an independent reverse-paired arc for each input edge, then repeatedly find a residual path. DFS Ford–Fulkerson uses explicit frames/cursors; Edmonds–Karp uses FIFO BFS to select a minimum-edge augmenting path. Walk parent arcs backward to compute bottleneck, subtract forward/add reverse, and add δ to BigInteger total. If a path remains after the augmentation budget is used, throw; never return a partial flow as maximum. After exhaustion, compute S and the cut witness.

## E — Java

[GraphFlows.java](../examples/GraphFlows.java), [FlowChecks](../tests/FlowChecks.java). Compile with Java17; the example is standalone.

## F — Normal and edge traces

DFS normal displayed network: first0→1→2→3 pushes1, then0→1→3 pushes2, then0→2→3 pushes2; total5. Boundary no edges yields0 and cut0 with no augmentations; source==sink rejects.

Edmonds–Karp normal: BFS paths0→1→3 push2,0→2→3 push2,0→1→2→3 push1; total5. Boundary two parallel0→1 edges eachMAX yield exact2·MAX with budget2; budget1 throws because another residual path remains. This distinguishes configured exhaustion from a proven optimum.

## G — Alternatives

Enumerating all cuts is an exponential small-graph value oracle. Ford–Fulkerson is an augmenting-path method; DFS is one concrete selection policy. Edmonds–Karp chooses shortest residual paths, giving a polynomial bound independent of numeric flow value. Greedily routing without reverse arcs can get stuck below optimum.

## H — Complexity

Let F be numeric integral maximum value. DFS policy has O((V+E)(F+1)) search work in a coarse bound, plus BigInteger total accounting; it is pseudopolynomial in capacity bit length. Edmonds–Karp has O(VE) augmentations and O(V+E) per BFS, yielding conservative O((V+E)(VE+1)) for this array-initializing multigraph implementation; customary O(VE²) assumes the relevant graph has E=Ω(V). Storage O(V+E). Every paired residual remains within its own long capacity; total/cut may exceed long.

## I — Recognition

Capacity/conservation constraints suggest flow, not a single shortest path. A bottleneck path value is not the whole network throughput. Distinguish maximizing total shipment from minimizing its cost: this API is not min-cost flow.

## J — Failures

Do not omit reverse arcs, merge antiparallel input edges into one mutable pair, add capacities in long for the total, confuse outgoing source flow with net flow when incoming edges exist, or call an interrupted result maximum. Integer termination does not establish a fast runtime.

## K — Practice

Local task: verify all per-edge bounds, every intermediate balance and the capacity5 source cut. Find a network where a later residual path cancels an earlier choice. All learner items Not Started; no invented LeetCode number for the generic max-flow API.

## L — Worked reasoning

For edge0→1 capacity3/flow3, residual forward0/reverse3. A reverse traversal1→0 can cancel up to3 of that original flow; it does not create negative original flow. Independent antiparallel capacity has its own pair so its original bounds remain separate.

## M — Exercises

17. Trace all augmentations for both policies, verify conservation and explain the cut proof. Compare budget exhaustion with no path. [Answers](../SOLUTIONS.md#17-flow).

## N — Interview checks

Why does no augmenting path prove optimality? Residual reachability gives an equal-capacity cut. Why exact total? Several legal long edge flows can sum aboveMAX. Does DFS support irrational capacities here? No, only integral long inputs.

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

[Previous lesson](../16-functional-graphs/README.md) · [Next lesson](../18-dinic-matching/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
