# MLOps Fundamentals interview questions and answers

1. **Question:** What is MLOps?
   **Answer:** Practices for reliable, governed ML development, deployment and operations.

2. **Question:** Why version data?
   **Answer:** Reproduce model and understand changes caused by data inputs.

3. **Question:** What is model registry?
   **Answer:** Catalog for artifacts, versions, lineage, stages and approvals.

4. **Question:** What is pipeline idempotency?
   **Answer:** Retrying a stage does not duplicate or corrupt outputs.

5. **Question:** What is CI/CD for ML?
   **Answer:** Automated validation/build/promotion for code, data and model artifacts.

6. **Question:** Why separate training and serving?
   **Answer:** Different compute, timing, access and reliability requirements.

7. **Question:** What is data validation?
   **Answer:** Checking schema, quality and assumptions before model use.

8. **Question:** What is model promotion?
   **Answer:** Controlled movement of immutable candidate through review/deployment stages.

9. **Question:** Why not retrain in each environment?
   **Answer:** Different artifacts undermine validation and reproducibility.

10. **Question:** What is lineage?
   **Answer:** Traceable relationship among data, code, run, artifact and deployment.

11. **Question:** What is model retirement?
   **Answer:** Controlled removal with consumer and data lifecycle handling.

12. **Question:** What is reproducible run?
   **Answer:** Captured inputs/config/environment sufficient to recreate within known variability.

13. **Question:** What is approval gate?
   **Answer:** Required evidence and authorization before an artifact changes status.

14. **Question:** Why retain run artifacts?
   **Answer:** Audit, debugging, comparison, rollback and reproduction.

15. **Question:** What is pipeline orchestration?
   **Answer:** Managing stage dependencies, schedules, retries and status.

16. **Question:** What is feature parity?
   **Answer:** Same feature semantics during training and inference.

17. **Question:** What is data drift?
   **Answer:** Change in input distribution over time.

18. **Question:** What is concept drift?
   **Answer:** Change in relationship between input and target.

19. **Question:** Why monitor subgroup quality?
   **Answer:** Aggregate performance may hide harm/decline for cohorts.

20. **Question:** How secure training pipeline?
   **Answer:** Least-privilege identity, isolated execution, data controls and signed provenance.

21. **Question:** What is shadow deployment?
   **Answer:** Run candidate without serving its prediction.

22. **Question:** Why canary model?
   **Answer:** Limit exposure while measuring quality/safety/operations.

23. **Question:** What is model rollback?
   **Answer:** Restore known-good version and configuration.

24. **Question:** What is retraining trigger?
   **Answer:** Evidence-based rule for new training, with validation/approval not automatic blind updates.

25. **Question:** What is model card?
   **Answer:** Documentation for intended use, evaluation and limitations.
