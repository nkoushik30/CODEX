# Graph coloring, Hamiltonian paths and exact branch and bound

## A — Purpose and contract

Coloring accepts a simple undirected adjacency matrix and returns one fresh color array or absence. Hamiltonian search accepts directed edges and returns one immutable path visiting every vertex exactly once, with any start/end. Minimum Hamiltonian path accepts square long costs, -1 absent and all other values nonnegative; it returns an exact BigInteger cost/path or absence. These are paths, not cycles. n0 returns an empty witness and optimization cost0.

## B — Invariant and correctness

Coloring maintains consistency on assigned endpoints; MRV selects the uncolored vertex with fewest available colors. Trying all available labels is complete. Clamping the palette to min(m,n) preserves existence because n vertices never need more than n colors; it does not preserve counts of labeled colorings.

Hamiltonian search keeps a simple directed path and tries all starts and unvisited out-neighbors. For optimization let C be current cost, U unvisited vertices, last the path endpoint and g(u) the globally cheapest outgoing edge from u (or0 if none). Any completion pays at least min(last→U) next, and every u except its final vertex pays at least g(u). Therefore `LB=C+min(last→U)+sum(g(u))-max(g(u))` is a lower bound. A global cheapest edge may point to a visited vertex, making the bound loose but still safe. If LB≥incumbent, no better answer lies below. This implementation returns any optimum, so equal-cost branches may be pruned.

## C — State model

```text
partial path P, cost C → last → unvisited U → final vertex
one next edge is compulsory
all U vertices except one terminal need outgoing edges
subtract largest g to allow whichever terminal gives weakest bound
```

## D — Algorithm steps

Validate matrices/domain. Coloring scans domains, rejects a zero domain, tries colors ascending and restores assignments; return a clone. Hamiltonian tries vertices ascending and snapshots a complete path. Optimization precomputes g, forms the bound at each partial path and sorts candidate edges by cost then vertex. Replace the incumbent only at a complete path. Search all remaining unpruned starts/branches before returning it; any limit exception propagates instead.

## E — Executable Java

[GraphConstraints.java](../examples/GraphConstraints.java) contains all three complete solvers. [GraphConstraintChecks](../tests/GraphConstraintChecks.java) compares all undirected graphs through5 vertices with full color assignments, and250 directed weighted graphs with full vertex permutations. Long.MAX_VALUE edges test costs beyond long range.

## F — Two matched dry runs

Color normal triangle with3 colors: vertex0→0, vertex1→1, vertex2→2, return[0,1,2]. Boundary the same triangle with2 colors reaches a zero domain and exhausts alternatives, returning absent; n0 returns an empty assignment.

Hamiltonian normal directed chain0→1→2 returns[0,1,2]. Boundary two vertices with no edges exhaust both starts, returning absent; n0 returns one empty path.

Optimization normal matrix `[[0,1,2,100],[100,0,1,1],[100,1,0,100],[100,100,100,0]]`: edge ordering first finds[0,1,2,3], cost102, then improves to[0,2,1,3], cost4. Completing the admissibly pruned search proves4 optimal. Boundary a four-entry visited cap throws after the first incumbent instead of reporting102 as optimal. Two vertices with both off-diagonal costs -1 yield absence; n0 yields cost0/empty path.

## G — Baseline and improvements

Coloring brute force assigns all m^n color vectors; MRV rejects conflicting prefixes. Hamiltonian baseline enumerates all n! vertex orders and checks their edges. Optimization baseline sums all feasible permutations; branch and bound skips subtrees that cannot beat a known feasible solution. Sorting cheap edges first is only an incumbent heuristic: a cheap next edge alone does not justify pruning.

## H — Complexity

Coloring with q=min(m,n) has safe O((n+1)²(q+1)^(n+1)) time including domain scans; matrix O(n²), frames/retained domains O(nq+n). Hamiltonian search has safe O(n²·n!) time for n≥1 with O(n) path/used/frames beyond input. Optimization has safe O(n² log(n+1)·n!) arithmetic-operation bound, O(n²) retained choice-list/input storage and O(n) recursion; pruning improves instances, not the factorial guarantee. BigInteger costs have O(log(n+1)+63) bits, so charge bit arithmetic/comparison additionally. Enumeration of candidate lists is not constant-time.

## I — Recognition

Constraint satisfaction seeks any consistent assignment. Hamiltonian path adds a global all-vertices-once condition. Exact optimization needs an incumbent plus a lower bound that never overestimates the best completion. Separate a feasible result from a proof of optimality.

## J — Failures and edge cases

Do not apply this outgoing-edge bound to negative weights without rederiving assumptions, sum path costs in long, stop at the first complete path, or mistake an absent edge for zero cost. Self-loops are forbidden for coloring; directed Hamiltonian search ignores loops because used vertices cannot be revisited. Returned color arrays are caller-owned, not immutable.

## K — Practice

Local tasks: triangle coloring2/3; directed-chain Hamiltonian; minimum-cost path with an early nonoptimal incumbent. These have original local specs, not invented LeetCode IDs. Extend to a Hamiltonian cycle only after adding and proving the closing-edge requirement. All learner items Not Started.

## L — Worked reasoning

Why subtract max(g) rather than min(g)? The unknown final vertex contributes no outgoing edge, so remove the largest possible contribution to keep a lower bound valid for every choice of final vertex. Choosing a smaller subtraction can overestimate and prune an optimum. If a vertex has no outgoing edge, using0 is conservative; it may be the terminal.

## M — Exercises

1. Verify the lower bound at root-prefix[0] in the displayed matrix.
2. Explain why the cost4 path is missed by stopping at cost102.
3. Give a directed graph with a Hamiltonian path but no Hamiltonian cycle. [Answers](../SOLUTIONS.md#8-graph-constraints).

## N — Interview questions

Does MRV change existence? No, it changes ordering. Is every bound useful? A weak admissible bound is correct but may prune little. What happens on resource exhaustion after a good incumbent? Throw; optimality remains unproven. Why BigInteger? A legal path can sum multiple Long.MAX_VALUE edges.

## O — Revision and references

Original explanations, proofs and local implementations. [Reference receipts](../../research/source-checks.json) record actual retrievals; the Java collection contracts used by the code are shared references. No online acceptance or official LeetCode metadata verification is claimed. The two incumbent changes in the trace were captured from the exact local solver.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [22. Generate Parentheses](https://leetcode.com/problems/generate-parentheses/) | Medium | String, Dynamic Programming, Backtracking, Parentheses | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#22) | Not Started |
| [46. Permutations](https://leetcode.com/problems/permutations/) | Medium | Array, Backtracking | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#46) | Not Started |
| [78. Subsets](https://leetcode.com/problems/subsets/) | Medium | Bit Manipulation, Array, Backtracking | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#78) | Not Started |

[Previous lesson](../07-string-constructions/README.md) · [Next lesson](../../17-greedy/01-exchange-counterexamples/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
