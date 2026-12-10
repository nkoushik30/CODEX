# Bitmask state DP and exact Traveling Salesman cycles

## A — Purpose and contract

A bitmask stores which of a small fixed set has been used. A DP key may combine mask with last vertex; the same visited set with different endpoints has different future costs. This lesson reuses GraphOptimization.travelingSalesman, an exact directed Hamiltonian CYCLE through0 with nonnegative long costs/−1 absent and explicit n≤18 cap. Empty0/empty and singleton0/[0] are defined zero-edge tours.

## B — State and correctness

DP[mask][last] is the cheapest path starting0, visiting exactly mask and ending last. Initialize DP[001][0]=0. For an unused next vertex with an edge, set its bit and add that edge; smaller-mask predecessors are already known. At the all-visited mask, add the closing last→0 edge explicitly. Every tour decomposes into one such prefix and closing edge, proving complete optimality. Parent choices recover one optimum.

## C — State diagram

```text
3vertices: mask001,last0 →011,last1 →111,last2 →close2→0
contains bitv: (mask & (1<<v))!=0
add bitv: mask | (1<<v)
```

## D — Algorithm steps

Validate n/cost shape/domain before shifting/allocating; enumerate masks containing0, relax unused vertices, evaluate closure and reconstruct parent states. For ordinary subset enumeration use only supported bit widths; Java int shifts mask the shift count, so n32 cannot be treated as a fresh bit safely.

## E — Executable Java

[GraphOptimization.java](../../18-graphs/examples/GraphOptimization.java), [full Held–Karp lesson](../../18-graphs/20-traveling-salesman/README.md). Canonical implementation uses BigInteger costs and byte parent indices under n≤18; historical checks remain unchanged.

## F — Normal and boundary dry runs

Normal costs0→1=4,1→2=3,2→0=2 and reverse tour edges0→2=10,2→1=10,1→0=10 give optimum9 via masks001/011/111 thenclosure2. Boundary a chain0→1→2 without2→0 has a Hamiltonian path but no tour. Empty/singleton zero-edge contracts do not require a self-loop; n19 rejects the explicit DP domain.

## G — Approaches

Permutation enumeration takes factorial time; subset DP merges equivalent(mask,last) prefixes into O(n2^n) states. A mask alone discards endpoint information. Branch-and-bound path search is a distinct exact method with different output and worst-case behavior; no general polynomial TSP claim follows.

## H — Complexity

O(n²2^n) exact transitions/O(n2^n) values/parents plus O(n) tour. Finite tour sums require O(64+log n) bits. Exponential state growth dominates; n≤18 is a teaching/resource cap, not a tested performance guarantee for new environments.

## I — Recognition

A small set of used objects plus a compact boundary condition suggests subset-state DP: assignment, visitation and packing variants differ in the additional key and combine operator. Always estimate2^n before allocation.

## J — Mistakes and failures

Do not forget closure, merge different last vertices, reuse a visited bit, shift an int by an unsupported count, allocate unrestricted2^n tables, or assume a nearest-neighbor path is an optimal tour. Signed costs are not accepted by this specific shared API.

## K — Practice

Local exact tour task and shared Chapter18 TSP material. Practice-number selection remains honest; an unrelated superstring/route problem is not falsely labeled an exact adapter for this contract.

## L — Worked reasoning

The three-vertex prefix costs4 then7; closure adds2, giving9. A path-only solver might stop at7 and understate the cycle objective. Both need mask/last state but differ in final acceptance.

## M — Exercises

33. Trace masks, prove endpoint necessity and explain the missing-closing-edge boundary. [Answers](../SOLUTIONS.md#33-bitmask-tsp).

## N — Interview checks

Why retain only the cheapest equal state? Any suffix sees the same unvisited set and endpoint. Why explicit n cap? Bit width and exponential memory/time are separate constraints.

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

[Previous lesson](../32-tree-dag-reroot/README.md) · [Next lesson](../../20-tries/01-counting-trie/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
