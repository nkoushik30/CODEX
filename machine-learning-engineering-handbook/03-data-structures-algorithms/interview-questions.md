# ML engineering algorithms interview bank

| # | Question | Answer | Common mistake | Follow-up |
|---:|---|---|---|---|
| 1 | What is Big-O? | Asymptotic growth under a defined input size. | Exact runtime claim. | Space? |
| 2 | Python list index cost? | O(1). | Ignoring slice copy. | Insert? |
| 3 | Hash-map expected lookup? | Expected O(1) under hash assumptions. | Worst-case guarantee. | Adversarial input? |
| 4 | What does heap provide? | Efficient min/max extraction. | Fully sorted iteration. | Top-k cost? |
| 5 | What is lower bound? | First index value ≥ target. | Any matching duplicate. | Empty result? |
| 6 | Binary search requirement? | Sorted/monotone range. | Unsorted input. | Overflow? |
| 7 | Merge sort costs? | O(n log n), extra memory; stable. | In-place claim. | Merge invariant? |
| 8 | BFS complexity? | O(V+E) adjacency list. | Ignoring graph representation. | Shortest paths? |
| 9 | What is a visited set for? | Avoid repeated graph processing/cycles. | Marking too late. | State colors? |
| 10 | Why iterative DFS? | Avoid interpreter recursion limit on deep graphs. | Stack overflow. | Memory? |
| 11 | Dijkstra precondition? | Nonnegative edge weights. | Negative edges. | Alternative? |
| 12 | What is dynamic programming? | Reuse overlapping subproblem results. | Memoize wrong state. | Base case? |
| 13 | What is a heap top-k tradeoff? | O(n log k), O(k) memory. | Sort all data. | Tie policy? |
| 14 | Why stable sort matter? | Preserves equal-key original order. | Losing row relation. | Row IDs? |
| 15 | Why typed arrays? | Compact typed storage/vectorized kernels. | Ignoring conversion allocation. | Peak memory? |
| 16 | What is cache locality? | Nearby accesses benefit from memory hierarchy. | Big-O-only reasoning. | Measure? |
| 17 | Why compare brute force on small cases? | Provides trusted oracle for optimized code. | Only test one example. | Generated? |
| 18 | How prevent feature-label drift? | Carry row keys/permutation through all transforms. | Sort one side only. | Assertion? |
| 19 | What is amortized analysis? | Sequence cost averaged over operations. | Random average. | Dynamic array? |
| 20 | How detect cycle in directed graph? | DFS state or topological count. | Visited only maybe insufficient. | DAG? |
| 21 | How bound untrusted graph size? | Validate nodes/edges/bytes before allocation/work. | Unbounded recursion. | Reject? |
| 22 | Why benchmark memory and speed? | A faster method can exceed memory capacity. | Runtime only. | Peak RSS? |
| 23 | What is adversarial complexity? | Input drives poor-case behavior. | Assuming random keys. | Limits? |
| 24 | Does NumPy make all algorithm O(n) faster? | No; data conversion, allocation and operation shape matter. | Vectorization dogma. | Profile? |
| 25 | What do local tests show? | Small algorithm contracts/reference agreement. | Production scale proof. | Next check? |
