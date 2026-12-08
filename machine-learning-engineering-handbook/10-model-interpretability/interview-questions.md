# Model Interpretability interview questions and answers

1. **Question:** What is global importance?
   **Answer:** A summary of model reliance across a dataset.

2. **Question:** What is local explanation?
   **Answer:** An account of a specific prediction under a chosen method.

3. **Question:** What does permutation importance measure?
   **Answer:** Score change when a feature is shuffled on evaluation data.

4. **Question:** Why can correlated features mask importance?
   **Answer:** Other correlated inputs can substitute when one is permuted.

5. **Question:** What bias can impurity importance have?
   **Answer:** It can favor features with more split opportunities/high cardinality.

6. **Question:** What is SHAP baseline dependence?
   **Answer:** Attributions depend on background distribution and feature-dependence assumptions.

7. **Question:** Does feature attribution show causality?
   **Answer:** No.

8. **Question:** What does partial dependence average?
   **Answer:** Predictions while varying a feature and marginalizing other features.

9. **Question:** What is extrapolation risk in PDP?
   **Answer:** It may construct feature combinations outside observed joint support.

10. **Question:** What is explanation fidelity?
   **Answer:** How faithfully an explanation represents the model behavior under a defined test.

11. **Question:** Why check stability?
   **Answer:** Small perturbations should not radically alter a relied-upon explanation without reason.

12. **Question:** What should accompany a local explanation?
   **Answer:** Method, baseline, instance, output scale, data context and caveats.

13. **Question:** Is feature importance a fairness metric?
   **Answer:** No.

14. **Question:** What does model-agnostic mean?
   **Answer:** A method can query a model without relying on its internal architecture.

15. **Question:** Why use held-out rows for permutation?
   **Answer:** Estimate dependence under data separate from fitting.

16. **Question:** What is grouped permutation?
   **Answer:** Shuffle related features together to probe a joint information group.

17. **Question:** What is an ICE curve?
   **Answer:** Individual conditional expectation curve for one observation across feature values.

18. **Question:** Why limit explanation data exposure?
   **Answer:** Explanations can reveal personal or sensitive information.

19. **Question:** What is recourse?
   **Answer:** Actionable changes a person might make to achieve a desired outcome, with feasibility constraints.

20. **Question:** Why is a plausible explanation insufficient?
   **Answer:** Plausibility does not demonstrate faithfulness.

21. **Question:** How does baseline affect additive attribution?
   **Answer:** It defines reference output against which contributions are allocated.

22. **Question:** What does confidence spread of permutation scores indicate?
   **Answer:** Variation across permutations, not necessarily full population uncertainty.

23. **Question:** Should test data repeatedly choose explainer?
   **Answer:** No; repeated selection adapts to holdout.

24. **Question:** What does synthetic importance test show?
   **Answer:** A signal feature has detectable score impact on toy data.

25. **Question:** What does the lab not establish?
   **Answer:** Causal effect, fairness, explanation faithfulness or deployment suitability.
