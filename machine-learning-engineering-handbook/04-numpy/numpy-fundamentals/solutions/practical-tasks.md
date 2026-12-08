# NumPy practical answers

1. Construct shape (N,F) and assert `shape[0]==N`, `shape[1]==F`.
2. (F,) broadcasts along N; incompatible trailing dimension raises ValueError.
3. `mean(axis=0,keepdims=True)`, `var(axis=0,keepdims=True)`.
4. Basic slicing often view; advanced integer/boolean indexing generally creates copy; verify with shares_memory.
5. Shared storage changes source.
6. Float32 has less mantissa precision/range than float64; measure with known error-sensitive case.
7. Integer overflow wraps/behavior depends dtype; use bounds checks or wider type before arithmetic.
8. `default_rng(seed)` repeats for compatible version/path; record NumPy and execution settings.
9. Axis 0 yields features; no axis reduces all elements and obscures per-feature statistics.
10. `np.isfinite(array).all()` and count invalid locations.
11. Process rows in bounded batches and concatenate/output incrementally; measure peak RSS.
12. Profile identical pipeline with dtype, shape and memory-copy tracking; avoid assuming zero-copy conversion.
