# Preprocessing and Feature Engineering interview questions and answers

1. **Question:** Explain the concept: Why fit preprocessing after splitting?
   **Answer:** Learned statistics must not see held-out data; fitting inside a pipeline also avoids fold leakage.

2. **Question:** Explain the concept: When is ordinal encoding misleading?
   **Answer:** For nominal categories without a meaningful order, it injects artificial numeric rank.

3. **Question:** Explain the concept: What should an unknown category do?
   **Answer:** Follow an explicit tested fallback and trigger monitoring; do not crash or silently remap meaning.

4. **Question:** Explain the concept: Why add missingness indicators?
   **Answer:** Missingness can carry signal, but behavior must be justified and monitored for source changes.

5. **Question:** Explain the concept: What is point-in-time feature construction?
   **Answer:** Only use feature data available at or before the prediction instant.

6. **Question:** Explain the concept: What is ablation?
   **Answer:** A controlled comparison that removes/adds a feature group to estimate incremental value.

7. **Question:** Explain the concept: Which models often need scaling?
   **Answer:** Distance-based and many regularized/gradient optimizers; exact impact is estimator-dependent.

8. **Question:** Explain the concept: Where should preprocessing live in deployment?
   **Answer:** Bundled/versioned with the estimator or a shared implementation with parity tests.

9. **Question:** Explain the concept: How test online/offline parity?
   **Answer:** Run common fixtures through both paths and compare encoded values, null handling and tolerances.

10. **Question:** Explain the concept: What does a pipeline protect against?
   **Answer:** Inconsistent fit/transform, train-test leakage through preprocessing and manual step drift.

11. **Question:** Explain the concept: Why can random split overstate generalization?
   **Answer:** Related entities or future records can appear in both sets, leaking identity/time structure.

12. **Question:** Explain the concept: How should rare categories be handled?
   **Answer:** Use a documented grouping/unknown policy and monitor frequency; avoid arbitrary target-informed encoding.

13. **Question:** Explain the concept: What is target encoding risk?
   **Answer:** It can leak labels unless computed out-of-fold with smoothing and careful temporal/group boundaries.

14. **Question:** Explain the concept: Why track units and timezone?
   **Answer:** Same-shaped features can change meaning, creating silent inference mismatch.

15. **Question:** Explain the concept: What is a learned transform?
   **Answer:** A transform whose parameters/vocabulary are estimated from data, such as median imputation or scaling.

16. **Question:** Give a failure example for: Why fit preprocessing after splitting?
   **Answer:** Learned statistics must not see held-out data; fitting inside a pipeline also avoids fold leakage.

17. **Question:** Give a failure example for: When is ordinal encoding misleading?
   **Answer:** For nominal categories without a meaningful order, it injects artificial numeric rank.

18. **Question:** Give a failure example for: What should an unknown category do?
   **Answer:** Follow an explicit tested fallback and trigger monitoring; do not crash or silently remap meaning.

19. **Question:** Give a failure example for: Why add missingness indicators?
   **Answer:** Missingness can carry signal, but behavior must be justified and monitored for source changes.

20. **Question:** Give a failure example for: What is point-in-time feature construction?
   **Answer:** Only use feature data available at or before the prediction instant.

21. **Question:** Give a failure example for: What is ablation?
   **Answer:** A controlled comparison that removes/adds a feature group to estimate incremental value.

22. **Question:** Give a failure example for: Which models often need scaling?
   **Answer:** Distance-based and many regularized/gradient optimizers; exact impact is estimator-dependent.

23. **Question:** Give a failure example for: Where should preprocessing live in deployment?
   **Answer:** Bundled/versioned with the estimator or a shared implementation with parity tests.

24. **Question:** Give a failure example for: How test online/offline parity?
   **Answer:** Run common fixtures through both paths and compare encoded values, null handling and tolerances.

25. **Question:** Give a failure example for: What does a pipeline protect against?
   **Answer:** Inconsistent fit/transform, train-test leakage through preprocessing and manual step drift.
