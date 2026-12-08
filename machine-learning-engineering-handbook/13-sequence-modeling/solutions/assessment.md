# Sequence Modeling assessment answer key

1. **Expected answer:** Probabilistic model with latent states and conditional emissions/transitions.
2. **Expected answer:** Dynamic programming for most likely hidden-state sequence.
3. **Expected answer:** Dynamic programming to sum probability over possible state paths.
4. **Expected answer:** Conditional probabilistic model over structured label sequences.
5. **Expected answer:** Neural network that updates hidden state sequentially across inputs.
6. **Expected answer:** Controls information retention/update in cell state.
7. **Expected answer:** Gated recurrent architecture with update/reset gates.
8. **Expected answer:** Gradient magnitude shrinks across long computational path.
9. **Expected answer:** Train decoder using true prior target tokens.
10. **Expected answer:** Train/inference mismatch from generated prior tokens at inference.
11. **Expected answer:** Prevent padded positions affecting computation/loss.
12. **Expected answer:** Processes sequence forward and backward using future context.
13. **Expected answer:** Strict online/causal prediction where future input unavailable.
14. **Expected answer:** Exponentiated average negative log likelihood per token.
15. **Expected answer:** Exact entity span/type precision and recall summary.
16. **Expected answer:** Repeated future holdout after progressively later training cutoffs.
17. **Expected answer:** Avoid correlated sequence leakage across train and test.
18. **Expected answer:** Observation arriving after expected event-time order.
19. **Expected answer:** Prevent hidden information leaking across independent sequences/entities.
20. **Expected answer:** Limit sequence length by dropping or chunking positions.
21. **Expected answer:** Bucket by length or use packed sequence operations.
22. **Expected answer:** Prediction uses only current and past input.
23. **Expected answer:** Token metric under ground-truth context, not free generation.
24. **Expected answer:** Persist hidden state across chunks for one logical sequence.
25. **Expected answer:** Only mask/order arithmetic, not sequence model quality.
26. **Expected answer:** Use Viterbi for most likely state path; forward for summed sequence likelihood.
27. **Expected answer:** Exclude pad positions from loss/metrics/attention according to model API.
28. **Expected answer:** Group by subject/session and preserve temporal order for future prediction.
29. **Expected answer:** Use only when entire sequence context exists at prediction time.
30. **Expected answer:** Compare teacher-forced training and autoregressive validation/scheduled strategy.
