# ML engineering algorithms answers

1. Index O(1); slice O(k) time/space for k copied elements.
2. Typed contiguous array reduces per-element object overhead and supports vectorized kernels; conversion/copies may dominate.
3. Return insertion index and retain stable row IDs; test duplicates and absent values.
4. Keep min-heap of k; replace smallest when candidate larger, O(n log k), O(k) memory.
5. Use explicit stack and visited states (unseen/active/done as required); reject or report cycles according to dependency semantics.
6. Nonnegative edges.
7. Define prefixes/positions, base row/column and recurrence; document memory optimization.
8. Enumerate all candidate solutions on tiny n and compare exact result.
9. Profile allocation/copy counts and peak memory under realistic array shape.
10. Include empty, sorted, reverse, repeated, NaN policy and extremes.
11. Carry stable row key through transformation and assert labels map back unchanged.
12. Limit nodes, edges, depth and total bytes before allocation; fail predictably.
