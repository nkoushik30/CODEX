# Model Monitoring interview questions and answers

1. **Question:** What is model monitoring?
   **Answer:** Observing data, predictions, outcomes and service behavior after deployment.

2. **Question:** What is data drift?
   **Answer:** Change in input data distribution.

3. **Question:** What is concept drift?
   **Answer:** Change in relation between inputs and target outcome.

4. **Question:** Does drift prove model failure?
   **Answer:** No; it is a signal to evaluate impact.

5. **Question:** What is label delay?
   **Answer:** Time between prediction and ground-truth outcome availability.

6. **Question:** What is calibration drift?
   **Answer:** Mismatch between predicted confidence and observed correctness over time.

7. **Question:** What is prediction drift?
   **Answer:** Change in model output distribution.

8. **Question:** Why monitor schema?
   **Answer:** Input contract changes can silently corrupt predictions.

9. **Question:** What is mature cohort?
   **Answer:** Examples with sufficient time for outcome labels to arrive.

10. **Question:** What is censoring?
   **Answer:** Outcome not observed yet or incomplete due observation window.

11. **Question:** Why use subgroup metrics?
   **Answer:** Aggregate values may hide uneven performance.

12. **Question:** What is retraining trigger?
   **Answer:** Evidence-based condition prompting evaluation/training, not automatic production rollout.

13. **Question:** Why separate training from promotion?
   **Answer:** A new model needs validation/approval before serving.

14. **Question:** What is monitoring freshness?
   **Answer:** Age/completeness of current monitoring events/labels.

15. **Question:** How set threshold?
   **Answer:** Use historical data, cost of misses/false alerts and sustained window.

16. **Question:** What is model incident?
   **Answer:** Production behavior causing user/business/safety harm.

17. **Question:** How rollback model?
   **Answer:** Route to verified prior artifact/baseline with compatible input schema.

18. **Question:** Why minimize monitoring PII?
   **Answer:** Reduce privacy exposure from production telemetry.

19. **Question:** What is feature distribution baseline?
   **Answer:** Reference distribution from training or agreed prior production period.

20. **Question:** What is performance decay?
   **Answer:** Worsening task metric as data/relationship/serving changes.

21. **Question:** How detect label issue?
   **Answer:** Check delay, missingness, consistency and source pipeline health.

22. **Question:** What is data quality monitoring?
   **Answer:** Checks for schema, range, missingness, duplication and freshness.

23. **Question:** Why not alert on every drift?
   **Answer:** Changes may be expected and not harmful; measure outcomes.

24. **Question:** What is model card update?
   **Answer:** Record changed deployment context, evaluation and known limitations.

25. **Question:** What does model telemetry omit?
   **Answer:** It cannot guarantee detection of unobserved harms or unlabeled outcomes.
