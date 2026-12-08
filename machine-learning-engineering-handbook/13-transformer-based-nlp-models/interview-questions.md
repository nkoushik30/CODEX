# Transformer-Based NLP Models interview questions and answers

1. **Question:** What is BERT?
   **Answer:** Bidirectional Transformer encoder pretrained with masked language objective.

2. **Question:** What is decoder-only model?
   **Answer:** Causal autoregressive Transformer predicting subsequent tokens.

3. **Question:** What is encoder-decoder?
   **Answer:** Encoder represents input and decoder generates conditioned output.

4. **Question:** What is special token?
   **Answer:** Reserved token marking boundaries/tasks/control.

5. **Question:** What is attention mask?
   **Answer:** Indicates valid input positions versus padding.

6. **Question:** What is subword alignment?
   **Answer:** Mapping word-level labels/spans onto tokenizer pieces.

7. **Question:** What is LoRA?
   **Answer:** Low-rank trainable adapter updates inserted into model weights.

8. **Question:** Does LoRA reduce inference cost?
   **Answer:** Not necessarily; base model computation remains unless merged/optimized.

9. **Question:** What is gradient accumulation?
   **Answer:** Sum gradients across microbatches before optimizer step.

10. **Question:** What is extractive QA?
   **Answer:** Selecting answer span from provided context.

11. **Question:** What is generative QA?
   **Answer:** Generating answer text, possibly conditioned on retrieved/context input.

12. **Question:** What is RAG?
   **Answer:** Retrieval-augmented generation using external context.

13. **Question:** Does RAG guarantee truth?
   **Answer:** No, retrieval and generation can still be irrelevant or false.

14. **Question:** Why validation-only tuning?
   **Answer:** Prevent test set from influencing model selection.

15. **Question:** What is KV cache?
   **Answer:** Saved previous keys/values reused during autoregressive generation.

16. **Question:** What is perplexity?
   **Answer:** Exponentiated average negative log likelihood.

17. **Question:** What is macro-F1?
   **Answer:** Mean per-class F1 giving equal class weight.

18. **Question:** What is unanswerable QA?
   **Answer:** Examples whose supplied context does not support an answer.

19. **Question:** What is prompt injection?
   **Answer:** Untrusted content attempting to override intended instructions.

20. **Question:** Why document tokenizer revision?
   **Answer:** Tokens/IDs and offsets must match checkpoint and serving.

21. **Question:** What is truncation?
   **Answer:** Removing input tokens past maximum sequence length.

22. **Question:** What is inference throughput?
   **Answer:** Tokens or requests processed per unit time under stated setup.

23. **Question:** Why license audit?
   **Answer:** Weights/tokenizers/training data can have distinct usage terms.

24. **Question:** What is checkpoint selection?
   **Answer:** Choosing model state by validation criterion.

25. **Question:** What does syntax-only test establish?
   **Answer:** Not model execution, accuracy or safety.
