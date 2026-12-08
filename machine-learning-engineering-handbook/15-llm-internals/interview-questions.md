# LLM Internals interview questions and answers

1. **Question:** What are logits?
   **Answer:** Unnormalized vocabulary scores.

2. **Question:** What is causal attention?
   **Answer:** Attention mask prevents future-token visibility.

3. **Question:** What is tokenizer?
   **Answer:** Algorithm/vocabulary mapping raw input to token IDs.

4. **Question:** What is prefill?
   **Answer:** Processing prompt tokens into initial hidden states/KV cache.

5. **Question:** What is decode?
   **Answer:** Incrementally generating new tokens.

6. **Question:** What is KV cache?
   **Answer:** Saved attention keys/values for prior tokens during generation.

7. **Question:** What determines KV cache size?
   **Answer:** Layers, sequence length, KV heads, head dimension, precision and batch.

8. **Question:** What is GQA?
   **Answer:** Grouped-query attention shares KV heads among groups of query heads.

9. **Question:** What is MQA?
   **Answer:** Multi-query attention shares one key/value head across query heads.

10. **Question:** What is RoPE?
   **Answer:** Rotary position embedding encoding positions through rotations.

11. **Question:** What is MoE?
   **Answer:** Mixture-of-experts model routing inputs/tokens to selected expert subnetworks.

12. **Question:** What is router load balancing?
   **Answer:** Distributing tokens across experts to avoid overloaded/unused experts.

13. **Question:** What is quantization?
   **Answer:** Representing weights/activations at reduced numerical precision.

14. **Question:** What is continuous batching?
   **Answer:** Dynamically schedule sequences into batches as requests progress.

15. **Question:** What is TTFT?
   **Answer:** Time from request to first generated token.

16. **Question:** Why tokenizer/model paired?
   **Answer:** Token IDs and special-token semantics must match embedding/output vocab.

17. **Question:** What is next-token objective?
   **Answer:** Train model to predict next token from preceding sequence.

18. **Question:** What is sequence packing?
   **Answer:** Combine shorter examples to use context compute efficiently.

19. **Question:** What is data contamination?
   **Answer:** Evaluation examples overlap training/pretraining data.

20. **Question:** Why report concurrency?
   **Answer:** Serving throughput/latency depend on simultaneous requests and cache memory.

21. **Question:** What is speculative decoding?
   **Answer:** Use draft model/tokens and verify with target model to accelerate output.

22. **Question:** Does parameter count equal active compute?
   **Answer:** Not necessarily, especially for sparse expert architectures.

23. **Question:** What is context window?
   **Answer:** Maximum sequence tokens processed under model/runtime configuration.

24. **Question:** Why pin model revision?
   **Answer:** Weights/config/tokenizer changes alter output and serving requirements.

25. **Question:** Does benchmark score prove truth?
   **Answer:** No.
