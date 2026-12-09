# Complexity Cheat Sheet

| Growth | Typical use | Approximate n=10^5 intuition |
|---|---|---|
| O(1) | Indexed access, bounded arithmetic | constant work |
| O(log n) | Binary search, balanced-tree operation | about 17 iterations |
| O(n) | One scan, BFS/DFS over vertices with bounded edges | linear work |
| O(n log n) | Comparison sort | about 1.7 million scale operations |
| O(n²) | All pairs, simple DP table | 10 billion cells at 10^5: too large |
| O(2^n) | Subsets, some backtracking | grows rapidly; n must be small |
| O(n!) | Permutations | only tiny n |

These are growth models, not time guarantees. Check constants, memory, input distribution, recursion depth and the number of repeated queries.

| Structure/operation | Typical time | Caveat |
|---|---:|---|
| Array index | O(1) | Insert/delete in middle shifts O(n). |
| HashMap lookup | expected O(1) | Worst-case depends on collisions and implementation. |
| TreeMap lookup | O(log n) | Maintains key order. |
| Binary heap peek / offer / poll | O(1) / O(log n) / O(log n) | Arbitrary remove/search is O(n). |
| Fenwick point update/range sum | O(log n) | Standard form assumes additive group-like prefix operations. |
| Segment tree point update/range query | O(log n) | Range updates need a correctly designed lazy invariant. |
| BFS/DFS | O(V+E) | Adjacency-list representation. |
| Dijkstra with binary heap | O((V+E) log V) | Requires nonnegative weights. |

## Space terminology

Total space includes input, output and auxiliary structures. Auxiliary space excludes the input and often the returned output; state the convention. Recursive algorithms also use call-stack space, usually proportional to depth. Amortized bounds describe sequences of operations and are not average-case probabilities.
