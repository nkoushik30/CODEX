# NumPy fundamentals interview bank

| # | Question | Answer | Common mistake | Follow-up |
|---:|---|---|---|---|
| 1 | What is ndarray shape? | Length along each axis. | Forgetting semantic axis meaning. | Batch-feature? |
| 2 | What is dtype? | Element representation/precision/range. | Assuming Python float. | Memory? |
| 3 | What are strides? | Byte steps between positions along axes. | Assuming contiguous. | View? |
| 4 | How does broadcasting align? | Trailing dimensions match or equal one. | Expecting arbitrary expansion. | Example? |
| 5 | What does keepdims do? | Retains reduced axis of length one. | Losing broadcast axis. | Mean example? |
| 6 | Basic slice vs advanced index? | Slice often view; advanced indexing generally copy. | Assuming view always. | shares_memory? |
| 7 | What is a view? | Array metadata referencing shared underlying storage. | Independent copy. | Mutation effect? |
| 8 | Why explicit axis matters? | Specifies aggregation dimension and output meaning. | Global reduction accidentally. | Axis 0? |
| 9 | What does float32 trade? | Memory/bandwidth versus precision/range. | Assuming always adequate. | Threshold impact? |
| 10 | What can integer overflow do? | Wrap or produce dtype-defined result beyond range. | Unlimited integer behavior in ndarray. | Guard? |
| 11 | Why `isfinite`? | Detect NaN and ±infinity. | Only check NaN. | Invalid count? |
| 12 | Why vectorize? | Execute elementwise kernels in compiled loops, often reducing Python overhead. | Assuming always faster. | Copies? |
| 13 | What is intermediate allocation? | Temporary array produced by operation expression. | Ignoring peak memory. | Chunk? |
| 14 | How reduce peak memory? | Chunk, reuse buffers/fuse or in-place where safe. | Mutating aliased input. | Ownership? |
| 15 | What is Generator? | Explicit pseudorandom generator API. | Global random state. | Reproducibility? |
| 16 | Does seed guarantee all hardware identical? | No; versions and nondeterministic parallel operations matter. | Bitwise promise. | Record? |
| 17 | What is axis=0 for (N,F)? | Reduce examples, result per feature. | Confusing with per-row. | axis=1? |
| 18 | What does advanced boolean indexing do? | Selects elements, usually materializing a copy. | Assume in-place view. | Memory? |
| 19 | What is broadcasting bug? | Valid but unintended shape expansion/operation. | Only runtime exception. | Assert shapes? |
| 20 | Why compare float arrays with tolerance? | Rounding means exact equality often inappropriate. | One absolute tolerance for scales. | Relative error? |
| 21 | What does contiguous mean? | Data layout follows contiguous stride pattern. | All arrays contiguous. | Check? |
| 22 | Why avoid object dtype? | Loses typed numeric kernel behavior and compact storage. | Mixed Python objects. | Validate? |
| 23 | How handle pandas conversion? | Check dtype, copy/view and missing-value semantics. | Assuming zero copy. | Profile? |
| 24 | What does row-norm fixture return shape? | One value per row, shape N. | Keep unwanted 2D dimensions. | Axis? |
| 25 | What do local tests demonstrate? | Shape-aware centering and alias behavior on small arrays. | Large-scale benchmark. | Next? |
