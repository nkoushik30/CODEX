# Attention and Transformers interview questions and answers

1. **Question:** What is query?
   **Answer:** Projection representing what a position seeks from context.

2. **Question:** What is key?
   **Answer:** Projection used to match/query against positions.

3. **Question:** What is value?
   **Answer:** Information vector combined using attention weights.

4. **Question:** Why scale by sqrt(dk)?
   **Answer:** Control dot-product variance and prevent softmax saturation.

5. **Question:** What is self-attention?
   **Answer:** Attention where queries/keys/values derive from same sequence.

6. **Question:** What is cross-attention?
   **Answer:** Queries attend to another sequence’s keys/values.

7. **Question:** What is causal mask?
   **Answer:** Prevents a position attending to future tokens.

8. **Question:** What is padding mask?
   **Answer:** Prevents padded positions from influencing valid tokens.

9. **Question:** What is multi-head attention?
   **Answer:** Parallel learned attention subspaces concatenated/projected.

10. **Question:** Why positional encoding?
   **Answer:** Inject order information into permutation-equivariant attention.

11. **Question:** What is residual connection?
   **Answer:** Skip path adding block input to transformed output.

12. **Question:** What is layer normalization?
   **Answer:** Normalize feature activations per example/token axis configuration.

13. **Question:** What is encoder?
   **Answer:** Bidirectional contextual transformer stack for input representation.

14. **Question:** What is decoder-only model?
   **Answer:** Causal autoregressive transformer predicting next token.

15. **Question:** What is encoder-decoder?
   **Answer:** Input encoder plus autoregressive decoder with cross attention.

16. **Question:** What is attention complexity?
   **Answer:** Dense pair interactions scale quadratically with sequence length.

17. **Question:** What is KV cache?
   **Answer:** Stored prior keys/values to avoid recomputing during generation.

18. **Question:** Why KV cache grows?
   **Answer:** Retains per-layer/head representations for each generated token.

19. **Question:** Does FlashAttention remove quadratic compute?
   **Answer:** No, it improves memory IO for dense pair interactions.

20. **Question:** What is teacher forcing?
   **Answer:** Training with true preceding target tokens.

21. **Question:** What is tokenizer compatibility?
   **Answer:** Token IDs/normalization must match model embedding vocabulary.

22. **Question:** Are attention weights explanation?
   **Answer:** Not necessarily faithful explanation of model reasoning.

23. **Question:** What is pre-norm?
   **Answer:** Layer normalization before attention/feed-forward sublayer.

24. **Question:** Why gradient clipping?
   **Answer:** Limit exploding gradient magnitude.

25. **Question:** What does tiny attention lab prove?
   **Answer:** Numerical attention arithmetic/mask only, not transformer quality.
