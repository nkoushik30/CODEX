# Attention and Transformers assessment answer key

1. **Expected answer:** Projection representing what a position seeks from context.
2. **Expected answer:** Projection used to match/query against positions.
3. **Expected answer:** Information vector combined using attention weights.
4. **Expected answer:** Control dot-product variance and prevent softmax saturation.
5. **Expected answer:** Attention where queries/keys/values derive from same sequence.
6. **Expected answer:** Queries attend to another sequence’s keys/values.
7. **Expected answer:** Prevents a position attending to future tokens.
8. **Expected answer:** Prevents padded positions from influencing valid tokens.
9. **Expected answer:** Parallel learned attention subspaces concatenated/projected.
10. **Expected answer:** Inject order information into permutation-equivariant attention.
11. **Expected answer:** Skip path adding block input to transformed output.
12. **Expected answer:** Normalize feature activations per example/token axis configuration.
13. **Expected answer:** Bidirectional contextual transformer stack for input representation.
14. **Expected answer:** Causal autoregressive transformer predicting next token.
15. **Expected answer:** Input encoder plus autoregressive decoder with cross attention.
16. **Expected answer:** Dense pair interactions scale quadratically with sequence length.
17. **Expected answer:** Stored prior keys/values to avoid recomputing during generation.
18. **Expected answer:** Retains per-layer/head representations for each generated token.
19. **Expected answer:** No, it improves memory IO for dense pair interactions.
20. **Expected answer:** Training with true preceding target tokens.
21. **Expected answer:** Token IDs/normalization must match model embedding vocabulary.
22. **Expected answer:** Not necessarily faithful explanation of model reasoning.
23. **Expected answer:** Layer normalization before attention/feed-forward sublayer.
24. **Expected answer:** Limit exploding gradient magnitude.
25. **Expected answer:** Numerical attention arithmetic/mask only, not transformer quality.
26. **Expected answer:** For B,H,L,D, QKᵀ yields B,H,L,L and weights multiply V.
27. **Expected answer:** Divide by square root of key dimension to control variance/softmax saturation.
28. **Expected answer:** Block attending to future positions and test future-token perturbation does not change earlier outputs.
29. **Expected answer:** Exclude padded keys from attention and pad targets from loss.
30. **Expected answer:** Match architecture/context length and checkpoint tokenizer/config.
