# Sequence Modeling interview questions and answers

1. **Question:** What is HMM?
   **Answer:** Probabilistic model with latent states and conditional emissions/transitions.

2. **Question:** What is Viterbi?
   **Answer:** Dynamic programming for most likely hidden-state sequence.

3. **Question:** What is forward algorithm?
   **Answer:** Dynamic programming to sum probability over possible state paths.

4. **Question:** What is CRF?
   **Answer:** Conditional probabilistic model over structured label sequences.

5. **Question:** What is RNN?
   **Answer:** Neural network that updates hidden state sequentially across inputs.

6. **Question:** What does LSTM gate?
   **Answer:** Controls information retention/update in cell state.

7. **Question:** What is GRU?
   **Answer:** Gated recurrent architecture with update/reset gates.

8. **Question:** What is vanishing gradient?
   **Answer:** Gradient magnitude shrinks across long computational path.

9. **Question:** What is teacher forcing?
   **Answer:** Train decoder using true prior target tokens.

10. **Question:** What is exposure bias?
   **Answer:** Train/inference mismatch from generated prior tokens at inference.

11. **Question:** Why padding mask?
   **Answer:** Prevent padded positions affecting computation/loss.

12. **Question:** What is bidirectional RNN?
   **Answer:** Processes sequence forward and backward using future context.

13. **Question:** When is bidirectional invalid?
   **Answer:** Strict online/causal prediction where future input unavailable.

14. **Question:** What is perplexity?
   **Answer:** Exponentiated average negative log likelihood per token.

15. **Question:** What is span-level F1?
   **Answer:** Exact entity span/type precision and recall summary.

16. **Question:** What is rolling-origin validation?
   **Answer:** Repeated future holdout after progressively later training cutoffs.

17. **Question:** Why split by entity?
   **Answer:** Avoid correlated sequence leakage across train and test.

18. **Question:** What is late event?
   **Answer:** Observation arriving after expected event-time order.

19. **Question:** Why state reset?
   **Answer:** Prevent hidden information leaking across independent sequences/entities.

20. **Question:** What is truncation?
   **Answer:** Limit sequence length by dropping or chunking positions.

21. **Question:** How reduce padding waste?
   **Answer:** Bucket by length or use packed sequence operations.

22. **Question:** What is causal model?
   **Answer:** Prediction uses only current and past input.

23. **Question:** What is teacher-forced accuracy?
   **Answer:** Token metric under ground-truth context, not free generation.

24. **Question:** What is stateful inference?
   **Answer:** Persist hidden state across chunks for one logical sequence.

25. **Question:** What does tiny lab prove?
   **Answer:** Only mask/order arithmetic, not sequence model quality.
