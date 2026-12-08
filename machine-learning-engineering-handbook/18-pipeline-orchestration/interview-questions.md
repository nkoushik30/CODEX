# Pipeline Orchestration interview questions and answers

1. **Question:** What is a DAG?
   **Answer:** Directed acyclic graph describing ordered task dependencies.

2. **Question:** What is orchestration?
   **Answer:** Scheduling, dependency management, execution state and retry of workflow tasks.

3. **Question:** What is idempotent stage?
   **Answer:** Rerun yields same logical output without duplicate side effect.

4. **Question:** What is backfill?
   **Answer:** Run workflow for historical schedule/data periods.

5. **Question:** Why use watermark?
   **Answer:** Mark expected completeness point for event-time data.

6. **Question:** What is task checkpoint?
   **Answer:** Durable completed stage state enabling safe resumption.

7. **Question:** What is exactly-once stage execution?
   **Answer:** Usually an effect guarantee built via idempotency/transactions, not scheduler promise alone.

8. **Question:** How bound retries?
   **Answer:** Attempt/time budgets and failure classification.

9. **Question:** What is concurrency limit?
   **Answer:** Cap simultaneous workflow/task execution.

10. **Question:** What is dynamic task mapping?
   **Answer:** Create tasks based on runtime input cardinality.

11. **Question:** What is approval gate?
   **Answer:** Controlled transition requiring evidence and authorization.

12. **Question:** Why pin execution image?
   **Answer:** Reproduce dependencies and code for each run.

13. **Question:** What is data lineage?
   **Answer:** Mapping of source, transformations, run and resulting outputs.

14. **Question:** How handle manual rerun?
   **Answer:** Use same idempotent key or explicit new run with audited intent.

15. **Question:** What is late data?
   **Answer:** Input arriving after expected processing window.

16. **Question:** What is sensor task?
   **Answer:** Wait for an external condition/event before downstream work.

17. **Question:** Why isolate backfill?
   **Answer:** Prevent historical workloads starving current production.

18. **Question:** What should pipeline log?
   **Answer:** Run/stage IDs, status, duration, version and safe diagnostics.

19. **Question:** Why avoid secrets in parameters?
   **Answer:** Metadata and logs can expose credentials broadly.

20. **Question:** What is workflow SLA?
   **Answer:** Target completion/freshness for whole pipeline.

21. **Question:** How recover partial failure?
   **Answer:** Resume from durable stage outputs after validating consistency.

22. **Question:** What is Airflow?
   **Answer:** Python-based workflow orchestration platform.

23. **Question:** What is Kubeflow Pipelines?
   **Answer:** Kubernetes-oriented ML workflow pipeline system.

24. **Question:** What is SageMaker Pipelines?
   **Answer:** AWS managed ML workflow and approval orchestration.

25. **Question:** How test pipeline?
   **Answer:** Unit/integration DAG tests, idempotency/retry, backfill and permission checks.
