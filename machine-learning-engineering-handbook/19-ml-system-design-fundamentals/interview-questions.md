# ML System Design Fundamentals interview questions and answers

1. **Question:** What is ML system design?
   **Answer:** Designing data, training, evaluation, serving and feedback components to meet product constraints.

2. **Question:** What is a feature pipeline?
   **Answer:** Process producing model inputs from source data.

3. **Question:** What is point-in-time correctness?
   **Answer:** Features reflect only information available at prediction time.

4. **Question:** What is candidate generation?
   **Answer:** Retrieve a manageable set of items for downstream ranking.

5. **Question:** What is ranking?
   **Answer:** Order candidates by predicted utility/relevance.

6. **Question:** What is cold start?
   **Answer:** Limited interaction/history for new user or item.

7. **Question:** What is exposure bias?
   **Answer:** Observed outcomes depend on what prior system chose to show.

8. **Question:** What is propensity?
   **Answer:** Probability an item/action was exposed/selected under a policy.

9. **Question:** What is counterfactual evaluation?
   **Answer:** Estimate outcome under alternate action/policy from logged data/assumptions.

10. **Question:** What is online experiment?
   **Answer:** Controlled live comparison of system variants.

11. **Question:** What is offline metric?
   **Answer:** Evaluation on historical heldout data.

12. **Question:** Why offline-online mismatch?
   **Answer:** Distribution, policy, latency, user behavior and feedback differ.

13. **Question:** What is decision threshold?
   **Answer:** Score boundary mapping prediction to action.

14. **Question:** What is model fallback?
   **Answer:** Safe known behavior under model/feature unavailability.

15. **Question:** What is feature freshness?
   **Answer:** Delay between source event and available feature.

16. **Question:** What is quality-adjusted throughput?
   **Answer:** Rate of predictions meeting task-quality conditions.

17. **Question:** What is MLOps lineage?
   **Answer:** Trace data/code/run/model/deployment version.

18. **Question:** What is monitoring drift?
   **Answer:** Detect changes in inputs, predictions or outcome relationship.

19. **Question:** Why include human review?
   **Answer:** Provide accountable decision path for uncertain/high-impact cases.

20. **Question:** What is privacy in ML design?
   **Answer:** Controls for data purpose, minimization, access, retention and deletion.

21. **Question:** What is responsible AI slice?
   **Answer:** Evaluation by relevant population/use context and harm dimensions.

22. **Question:** What is label leakage?
   **Answer:** Training uses target or future information unavailable at deployment.

23. **Question:** What is inference SLO?
   **Answer:** Latency/availability/quality target for prediction service.

24. **Question:** Why measure feature store latency?
   **Answer:** It contributes directly to end-to-end decision path.

25. **Question:** How roll back ML system?
   **Answer:** Restore compatible model, features, index/runtime and routing config.
