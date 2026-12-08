# Experiment Tracking interview questions and answers

1. **Question:** What is experiment tracking?
   **Answer:** Recording runs, parameters, metrics, artifacts and provenance for comparison/reproduction.

2. **Question:** What identifies a run?
   **Answer:** Unique immutable run ID with source/data/config/environment lineage.

3. **Question:** Why log metric definition?
   **Answer:** Same label can represent different windows, weighting or denominators.

4. **Question:** What is a hyperparameter trial?
   **Answer:** Run using a candidate configuration in search/evaluation.

5. **Question:** What is parent run?
   **Answer:** Container grouping related child trials or pipeline stages.

6. **Question:** Why track artifacts by digest?
   **Answer:** Detect replacement and bind record to exact bytes.

7. **Question:** What is data lineage?
   **Answer:** Trace from source/version through transformations to model/run.

8. **Question:** How compare seeds?
   **Answer:** Run multiple seeds and report distribution/uncertainty.

9. **Question:** What is a baseline?
   **Answer:** Reference model or method against which candidate improvement is assessed.

10. **Question:** Why keep raw metrics?
   **Answer:** Enable aggregation/review beyond one final summary.

11. **Question:** What is test leakage?
   **Answer:** Using final evaluation information to tune decisions.

12. **Question:** How restrict test access?
   **Answer:** Role-based tracking/data access and monitored run metadata.

13. **Question:** What is model registry integration?
   **Answer:** Promotion of evaluated artifact with lineage and stage metadata.

14. **Question:** What is tracking backend?
   **Answer:** Storage/service retaining run metadata and metrics.

15. **Question:** Why separate artifact store?
   **Answer:** Large files require scalable storage with access/retention controls.

16. **Question:** What is reproducibility?
   **Answer:** Ability to recreate run inputs/process/output within stated stochastic limits.

17. **Question:** What is nondeterminism?
   **Answer:** Variation due to random seeds, hardware, kernels or data ordering.

18. **Question:** What is metric aggregation?
   **Answer:** Summarizing time/sample-level measurements under defined rule.

19. **Question:** Why track code revision?
   **Answer:** Bind results to exact logic used.

20. **Question:** What should not be logged?
   **Answer:** Credentials and unnecessary sensitive data.

21. **Question:** What is lineage gap?
   **Answer:** Missing link that prevents traceability or reconstruction.

22. **Question:** How handle backend outage?
   **Answer:** Use local buffering/checkpoint policy and reconcile without changing run identity.

23. **Question:** What is artifact retention?
   **Answer:** Policy for duration/access/deletion of run outputs.

24. **Question:** Why not choose only best run?
   **Answer:** Selection bias and seed noise can overstate expected quality.

25. **Question:** What is experiment audit?
   **Answer:** Check evidence and process supporting reported result/promotion.
