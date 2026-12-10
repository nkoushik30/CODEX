# Functional graphs: tails, cycles and long successor jumps

## A — Purpose and contract

Every vertex has exactly one successor0..n-1. FunctionalGraph snapshots that array, decomposes each weak basin into a directed cycle with incoming trees, and supports distanceToCycle, cycleEntry, immutable cycles, kth for any nonnegative long and minimum forwardDistance. Empty topology is valid but has no queryable vertex. Returned cycles follow successor order, with deterministic smallest-undiscovered cycle start.

## B — Invariant and correctness

Indegree-zero peeling removes only tail vertices: cycles keep one predecessor within their ring, while every finite noncycle tree eventually loses its leaves. Enumerate remaining cycles and assign positions/IDs. Process peeled vertices backward, inheriting successor cycle/entry and setting depth=successorDepth+1.

For k<tailDepth, binary lifting follows the tail exactly. Otherwise subtract tailDepth and take the remainder modulo cycle length from entry position. For target on a tail, reachability requires sourceDepth≥targetDepth and jumping their difference to exactly target. For a cycle target in the same basin, distance is sourceDepth plus the forward cyclic offset. Different cycle IDs are unreachable.

## C — Model

```text
next [1,2,3,1,3,5]
0→1→2→3→1;4→3;5→5
cycles [[1,2,3],[5]], entry0=1/depth0=1
```

## D — Steps

Validate/copy successors; peel indegrees, enumerate surviving rings, propagate tail metadata in reverse peel order. Build only O(log n) jump levels for tail steps. For large k use cycle arithmetic rather than63 full tables. Validate vertices/negative k. Widen positional arithmetic before modular addition.

## E — Java

[FunctionalGraph.java](../examples/FunctionalGraph.java), [FunctionalGraphChecks](../tests/FunctionalGraphChecks.java). Tests compare all successor maps through5 and500 random graphs with direct first-repeat sequences, every target distance and longMAX jumps, plus a100k tail.

## F — Normal and edge traces

Decomposition normal displayed next array gives cycles[1,2,3]/[5]; entry0=1,depth0=1; vertex4 enters3 after1 edge. Edge a self-loop has depth0 and entry itself; empty topology has no cycles.

kth normal from0,k4 follows0→1→2→3→1, returns1. Boundary k0 returns0 and kMAX returns1 because(MAX−1) mod3=0. Forward distance normal4→2 is3 via4→3→1→2. Boundary1→0 is absent because a cycle cannot move outward into a tail, and0→5 is absent because cycles differ.

## G — Alternatives

Direct simulation is O(k) until repetition and serves as an independent oracle. Floyd detects a cycle from one start with constant workspace but does not precompute all basins/distances.63-level lifting supports long queries but uses more space; this decomposition uses O(log n) tail tables plus O(1) ring lookup for long cycle steps.

## H — Complexity

Build O(n log(n+1)) time/space; ring metadata O(n). kth uses O(log n) for a tail-only jump, O(1) after entering a cycle; forwardDistance O(log n) in the tail-target case and O(1) for a cycle target. No recursion. Big k is reduced before indexing and never converted to int prematurely.

## I — Recognition

Exactly one outgoing edge means every walk eventually repeats, yielding a tail and cycle. Do not extend this decomposition unchanged to vertices with multiple choices or missing successors; those require new contracts.

## J — Failures

Do not treat one weak basin as one SCC, assume every vertex lies on a cycle, overflow k arithmetic before modulo, or infer tail reachability from cycle ID alone. Vertices on different incoming branches can share a cycle but cannot necessarily reach one another.

## K — Practice

Local task: list all forward distances in the displayed graph and compare small k with literal stepping. LC287 uses a related functional interpretation but its canonical Floyd duplicate adapter remains in Chapter04. No invented functional-graph problem ID. Not Started.

## L — Worked reasoning

kMAX from0: first move reaches1, leaving9223372036854775806 steps, divisible by3, so return1. This avoids storing or iterating that many steps. The proof depends on the ring being in successor order.

## M — Exercises

16. Compute kth4 for k0..6 and explain why1 cannot reach4. Compare basin IDs with SCC membership. [Answers](../SOLUTIONS.md#16-functional-graphs).

## N — Interview checks

Why peel backward for tails? Successor metadata must already be known. Why only log n lifting levels? A tail-only query has k<depth≤n-1; large remaining jumps happen on a ring.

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

[Previous lesson](../15-euler-trails/README.md) · [Next lesson](../17-residual-flow/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
