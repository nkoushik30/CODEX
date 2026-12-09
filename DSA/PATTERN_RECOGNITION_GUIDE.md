# Pattern Recognition Guide

Patterns are candidate models, not rules. Check constraints, assumptions and counterexamples before committing to one.

| Signal | Candidate | Verify before use |
|---|---|---|
| Contiguous segment and fixed length | Fixed sliding window | Add/remove each element once; account for overflow. |
| Pair in sorted input | Two pointers | Prove a pointer move cannot discard a valid answer. |
| Many static range-sum queries | Prefix sum | Clarify inclusive/exclusive endpoints and long accumulation. |
| Range updates followed by point reads | Difference array | Apply prefix reconstruction at the end. |
| Monotone feasible/not-feasible predicate | Binary search on answer | Prove monotonicity and define feasible boundary exactly. |
| Next greater/smaller element | Monotonic stack | Specify strict vs non-strict comparison for duplicates. |
| Shortest unweighted path | BFS | Mark visited at enqueue time; include state in node identity. |
| Nonnegative weighted shortest path | Dijkstra | Reject or otherwise handle negative edges. |
| Dependency order in a DAG | Topological sort | Detect cycle when fewer than V vertices are emitted. |
| Connectivity under edge additions | DSU | DSU does not handle deletions without extra techniques. |
| Prefix-based word lookup | Trie | Evaluate memory and alphabet size. |
| Overlapping subproblems plus optimal substructure | Dynamic programming | Define state and prove it contains enough information. |
| Enumerate feasible choices | Backtracking | Bound search and prune only with safe conditions. |
| Repeated min/max extraction | Heap | Distinguish peek from arbitrary search/update. |
| Range query with point updates | Fenwick/segment tree | Select based on operation algebra and update/query shape. |
| Tiny n with two large halves | Meet in the middle | Memory grows about 2^(n/2). |

## Constraint-to-complexity filter

Estimate operations from n and constraints, then compare likely algorithms. `n log n` is often viable at 10^5; `n²` is often viable only at a few thousand or less, depending on time limits and language; exponential search usually requires small n. These are rough filters: memory, constants, repeated test cases and machine limits matter.

## Decision sketch

```mermaid
flowchart TD
  A[Read constraints and output] --> B{Contiguous range?}
  B -->|fixed length| C[Fixed window or prefix]
  B -->|variable length| D{Can validity be maintained monotonically?}
  D -->|yes| E[Expand and contract window]
  D -->|no| F[Prefix/hash, DP, or another model]
  A --> G{Sorted or monotone predicate?}
  G -->|yes| H[Binary search or two pointers]
  G -->|no| I{Graph/tree relationship?}
  I -->|yes| J[BFS DFS shortest path DSU or DP]
  I -->|no| K[Hashing heap stack recursion DP or brute-force baseline]
```

For every selected pattern, write the invariant, a failure case, and one alternative in the solution notes.
