# Exact Traveling Salesman cycles with Held–Karp subset DP

## A — Purpose and contract

travelingSalesman accepts a square directed cost matrix, nonnegative long costs or−1 absent, with n≤18 as an educational resource cap. It finds a minimum-cost Hamiltonian cycle through0 visiting every vertex once and returning0. n0 has cost0/empty tour; n1 has cost0/tour[0] with zero traversed edges, independent of diagonal. Returns an immutable exact-cost tour or absence; source matrix unchanged.

## B — Invariant and correctness

DP[mask][last] is the least exact cost of any path starting0, visiting exactly mask and ending last. Base DP[{0}][0]=0. Every nonbase path has a unique previous last vertex; relaxing every unused next vertex therefore considers all possible decompositions. Increasing masks ensure predecessors are computed first. At full mask, explicitly add last→0; absent closing edges cannot form a tour. Minimizing those completions proves the optimum. Stored parent bytes reconstruct one optimum.

## C — Model

```text
costs [[0,10,15,20],[10,0,35,25],[15,35,0,30],[20,25,30,0]]
optimum0→2→3→1→0 =15+30+25+10=80
0→1→3→2→0 also80; any optimum allowed
```

## D — Steps

Validate all rows/weights and n cap before allocation. Allocate exact-cost and byte-parent tables indexed by subset/last; use only masks containing0. Relax to unused vertices1..n-1 through existing edges, retaining strict improvements. At full mask evaluate every closing edge. Walk parents while removing last bits, reverse the recovered path, append0. Return absence if no closure exists.

## E — Java

[GraphOptimization.java](../examples/GraphOptimization.java), compiled with GraphCore.java; [OptimizationChecks](../tests/OptimizationChecks.java).

## F — Normal and edge traces

Normal displayed matrix returns cost80/tour[0,2,3,1,0] under current iteration/tie rules. One contributing prefix0→2→3→1 costs70, then1→0 adds10. Boundary directed chain0→1→2 without2→0 has a Hamiltonian path but no tour, so returns absent. n1 returns[0]/0, while three all-MAX off-diagonal costs return exact3·MAX=27670116110564327421.

## G — Alternatives

Enumerating all(n−1)! permutations is a clear independent oracle for small n. Held–Karp merges paths with identical(mask,last), cutting factorial growth to subset-exponential growth. Nearest-neighbor greedy can fail; general directed input has no metric triangle inequality, so metric approximation guarantees are not assumed. Chapter16's branch-and-bound solves a path, not this cycle contract.

## H — Complexity

O(n²2^n) BigInteger transition operations, O(n2^n) references/parent bytes plus BigInteger payloads, O(n) tour output. Finite tour costs need O(63+log(n+1)) bits. The n≤18 cap still permits substantial memory/time; it is not a universal JVM resource guarantee. No recursion. Parent last indices fit signed byte under this explicit cap.

## I — Recognition

“Visit every location once and return home” suggests a cycle state with visited subset and last vertex. Returning to start must be part of the objective. A shortest path visiting some vertices is a different problem.

## J — Failures

Do not omit the closing edge, reuse a vertex, treat−1 as negative travel cost, assume undirected symmetry, allocate2^n for unbounded n, or call a nearest-neighbor tour optimal without proof. n1's zero-edge convention is explicitly different from requiring a self-loop.

## K — Practice

Local task: enumerate both displayed optimum tours, then remove their closing edges and rerun the permutation oracle. All learner statuses Not Started; no unrelated LeetCode problem is presented as an exact adapter.

## L — Worked reasoning

Why mask alone is insufficient: two paths visiting the same set but ending at different vertices have different available edge costs to the remaining vertices and to0. Conversely, their earlier internal order need not be retained once cost and last are known; the cheapest prefix dominates more expensive prefixes with the same state.

## M — Exercises

20. Derive the recurrence, trace the70+10 closure and distinguish cycle from shared Hamiltonian path search. [Answers](../SOLUTIONS.md#20-tsp).

## N — Interview checks

What proves optimal substructure? A cheaper prefix for the same(mask,last) could replace the original prefix without changing any suffix edges. Is this polynomial? No, the subset dimension is exponential.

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

[Previous lesson](../19-a-star/README.md) · [Next lesson](../21-algorithm-selection/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
