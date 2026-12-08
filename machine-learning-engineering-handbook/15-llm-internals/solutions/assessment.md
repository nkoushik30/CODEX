# LLM Internals assessment answer key

1. **Expected answer:** Unnormalized vocabulary scores.
2. **Expected answer:** Attention mask prevents future-token visibility.
3. **Expected answer:** Algorithm/vocabulary mapping raw input to token IDs.
4. **Expected answer:** Processing prompt tokens into initial hidden states/KV cache.
5. **Expected answer:** Incrementally generating new tokens.
6. **Expected answer:** Saved attention keys/values for prior tokens during generation.
7. **Expected answer:** Layers, sequence length, KV heads, head dimension, precision and batch.
8. **Expected answer:** Grouped-query attention shares KV heads among groups of query heads.
9. **Expected answer:** Multi-query attention shares one key/value head across query heads.
10. **Expected answer:** Rotary position embedding encoding positions through rotations.
11. **Expected answer:** Mixture-of-experts model routing inputs/tokens to selected expert subnetworks.
12. **Expected answer:** Distributing tokens across experts to avoid overloaded/unused experts.
13. **Expected answer:** Representing weights/activations at reduced numerical precision.
14. **Expected answer:** Dynamically schedule sequences into batches as requests progress.
15. **Expected answer:** Time from request to first generated token.
16. **Expected answer:** Token IDs and special-token semantics must match embedding/output vocab.
17. **Expected answer:** Train model to predict next token from preceding sequence.
18. **Expected answer:** Combine shorter examples to use context compute efficiently.
19. **Expected answer:** Evaluation examples overlap training/pretraining data.
20. **Expected answer:** Serving throughput/latency depend on simultaneous requests and cache memory.
21. **Expected answer:** Use draft model/tokens and verify with target model to accelerate output.
22. **Expected answer:** Not necessarily, especially for sparse expert architectures.
23. **Expected answer:** Maximum sequence tokens processed under model/runtime configuration.
24. **Expected answer:** Weights/config/tokenizer changes alter output and serving requirements.
25. **Expected answer:** No.
26. **Expected answer:** Multiply layers, sequence length, KV heads, head dimension, bytes and concurrent batch; document overhead.
27. **Expected answer:** Explain query-to-KV head sharing and cache/quality/performance tradeoffs.
28. **Expected answer:** Prefill processes full prompt attention; decode generates incremental tokens using cache.
29. **Expected answer:** Match checkpoint config and test context/generalization behavior.
30. **Expected answer:** Measure memory/latency/quality on target workload and model/hardware.
