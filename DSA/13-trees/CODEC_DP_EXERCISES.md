# Tree codec, reconstruction, DP and rerooting exercises

Learner status: Not Started. Write assumptions, invariants, two traces and cost bounds before comparing answers.

1. **Codec:** encode/decode empty, left/right-only, duplicate-valued and extreme-valued trees. Track pending slots; reject missing/extra/empty tokens and enforce a nonnull-node budget. Test deep input without recursive calls.
2. **Reconstruction:** trace both stack directions on pre[1,2,3]/in[2,1,3]/post[2,3,1]. Contrast two-node left/right cases. Validate uniqueness, set equality, ordering consistency and unchanged arrays.
3. **Tree DP:** derive weighted independent-set and unweighted vertex-cover take/skip states. Compute all sample states and test negative/empty/singleton inputs with exhaustive subsets.
4. **Rerooting:** derive answer(child)=answer(parent)+n−2*size(child). Compute every sample/general834 answer. Compare with all-pairs distances, stars, permuted labels and a long chain; reject invalid graphs.

[Separate answers](CODEC_DP_SOLUTIONS.md) · [Codec](16-serialization-codec/README.md) · [Tree DP](18-tree-dynamic-programming/README.md)
