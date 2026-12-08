# Transformer-Based NLP Models assessment answer key

1. **Expected answer:** Bidirectional Transformer encoder pretrained with masked language objective.
2. **Expected answer:** Causal autoregressive Transformer predicting subsequent tokens.
3. **Expected answer:** Encoder represents input and decoder generates conditioned output.
4. **Expected answer:** Reserved token marking boundaries/tasks/control.
5. **Expected answer:** Indicates valid input positions versus padding.
6. **Expected answer:** Mapping word-level labels/spans onto tokenizer pieces.
7. **Expected answer:** Low-rank trainable adapter updates inserted into model weights.
8. **Expected answer:** Not necessarily; base model computation remains unless merged/optimized.
9. **Expected answer:** Sum gradients across microbatches before optimizer step.
10. **Expected answer:** Selecting answer span from provided context.
11. **Expected answer:** Generating answer text, possibly conditioned on retrieved/context input.
12. **Expected answer:** Retrieval-augmented generation using external context.
13. **Expected answer:** No, retrieval and generation can still be irrelevant or false.
14. **Expected answer:** Prevent test set from influencing model selection.
15. **Expected answer:** Saved previous keys/values reused during autoregressive generation.
16. **Expected answer:** Exponentiated average negative log likelihood.
17. **Expected answer:** Mean per-class F1 giving equal class weight.
18. **Expected answer:** Examples whose supplied context does not support an answer.
19. **Expected answer:** Untrusted content attempting to override intended instructions.
20. **Expected answer:** Tokens/IDs and offsets must match checkpoint and serving.
21. **Expected answer:** Removing input tokens past maximum sequence length.
22. **Expected answer:** Tokens or requests processed per unit time under stated setup.
23. **Expected answer:** Weights/tokenizers/training data can have distinct usage terms.
24. **Expected answer:** Choosing model state by validation criterion.
25. **Expected answer:** Not model execution, accuracy or safety.
26. **Expected answer:** Choose classification/tagging versus autoregressive generation/conditional mapping requirements.
27. **Expected answer:** Map original labels to subword pieces, special/pad tokens and ignore index consistently.
28. **Expected answer:** Split user/source/time groups before chunking and tokenizer/model selection.
29. **Expected answer:** Compare trainable memory, quality, latency and target base model/license.
30. **Expected answer:** Measure answer span exactness, unanswerable handling and truncation.
