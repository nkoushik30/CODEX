# NumPy fundamentals assessment key

1. Axis lengths, element type, memory step per axis.
2. (N,F).
3. Aligned trailing dimensions equal or one.
4. Expand logically along N rows.
5. Preserve reduced axis for compatible broadcasting.
6. Collapses examples, leaving feature values.
7. Basic slice generally shares memory; advanced indexing generally copies.
8. `np.shares_memory`.
9. Source data may change.
10. Less memory/bandwidth for reduced precision/range.
11. `np.isfinite`.
12. Fixed-width overflow.
13. Multiple full-size intermediate arrays coexist.
14. Process bounded row chunks into output.
15. Explicit pseudorandom draws/state.
16. Repeatable sequence under compatible implementation/path, not universal cross-device bitwise determinism.
17. Catch silent wrong broadcasting/axis semantics.
18. Global mean collapses all; axis 0 produces one mean per feature.
19. Selected results are materialized.
20. Scale-aware absolute/relative tolerance from numerical/error budget.
21. Predictable adjacent-memory layout for selected strides.
22. Python object overhead and object operations bypass numeric kernels.
23. Missing values, dtype coercion and copy behavior may change.
24. Every feature row maps to the intended target/row ID after transform/reorder.
25. Peak RSS/memory profiler under representative shape and concurrency.
26. L2 norm across features for each row.
27. Centering, shape, view/copy and invalid finite input examples.
28. Large array speed, device/parallel behavior and production memory.
29. Python, NumPy, BLAS/runtime, hardware and seed/algorithm details.
30. Tests plus representative pipeline correctness and target-hardware memory/throughput profile. Small fixtures do not establish scale performance.
