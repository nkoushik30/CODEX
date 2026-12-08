# Activation Functions practical task solutions

1. **Expected approach:** Use one logit with binary cross-entropy-with-logits; interpret sigmoid output with calibration context.
2. **Expected approach:** Compare ReLU/LeakyReLU/GELU given architecture, initialization and validation.
3. **Expected approach:** Subtract max logit before exponentiation and normalize along class axis.
4. **Expected approach:** Measure activation/gradient distributions and review initialization/learning rate.
5. **Expected approach:** Tanh is zero-centered but both saturate at large magnitude.
6. **Expected approach:** Select activation/loss matching binary, multiclass or regression task.
7. **Expected approach:** Pass logits to stable cross-entropy API.
8. **Expected approach:** Track per-layer gradient norm and activation saturation.
9. **Expected approach:** Use Xavier for symmetric activation or He for ReLU-family as starting assumption.
10. **Expected approach:** Assert probability normalization across class dimension per example.
11. **Expected approach:** Use large positive/negative logits and require finite outputs.
12. **Expected approach:** Functions and normalization tests do not evaluate model training.
