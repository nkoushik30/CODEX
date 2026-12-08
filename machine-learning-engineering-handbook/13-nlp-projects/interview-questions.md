# NLP Engineering Projects interview questions and answers

1. **Question:** What is a prediction unit?
   **Answer:** Entity for which one model output is produced, such as ticket/thread.

2. **Question:** Why grouped split?
   **Answer:** Prevent correlated user/thread examples leaking across sets.

3. **Question:** What is macro-F1?
   **Answer:** Unweighted mean of classwise F1.

4. **Question:** What is abstention?
   **Answer:** Model declines decision and routes for review under policy.

5. **Question:** Why baseline first?
   **Answer:** Quantifies value of added complexity against simple method.

6. **Question:** What is cost-sensitive threshold?
   **Answer:** Decision cutoff selected against explicit error costs.

7. **Question:** What is calibration?
   **Answer:** Confidence agreement with empirical correctness.

8. **Question:** What is adjudication?
   **Answer:** Resolution process for ambiguous/disagreeing human labels.

9. **Question:** Why temporal test?
   **Answer:** Simulates future distribution and prevents future leakage.

10. **Question:** What is model card?
   **Answer:** Document intended use, evaluation, provenance, limits and risk controls.

11. **Question:** What is data card?
   **Answer:** Dataset source, composition, governance, collection and limitations.

12. **Question:** What is drift?
   **Answer:** Change in data/prediction/outcome distribution over time.

13. **Question:** Why monitor override rate?
   **Answer:** Human corrections reveal operational quality and boundary failures.

14. **Question:** What is OOV?
   **Answer:** Text token not represented in vocabulary.

15. **Question:** Why package tokenizer with model?
   **Answer:** Ensures identical token IDs and normalization at inference.

16. **Question:** How treat prompt injection?
   **Answer:** Untrusted text must not alter instructions/policy.

17. **Question:** What is locked test?
   **Answer:** Held-out final evaluation not used for selection.

18. **Question:** What does CI provide?
   **Answer:** Uncertainty interval around estimate under sampling assumptions.

19. **Question:** Why report false urgency?
   **Answer:** It has distinct operational cost from missed urgency.

20. **Question:** What is reproducibility manifest?
   **Answer:** Pinned dataset, split, code, dependencies, model and run configuration.

21. **Question:** What is rollback unit?
   **Answer:** Model and all dependent preprocessing/config artifacts.

22. **Question:** Why avoid PII logs?
   **Answer:** Reduce privacy exposure and retention risk.

23. **Question:** What is human override?
   **Answer:** Operator correction/decision superseding model output.

24. **Question:** What is per-class recall?
   **Answer:** Fraction of true examples in class recovered.

25. **Question:** What does a notebook score not prove?
   **Answer:** Deployability, privacy, reproducibility or production quality.
