# Pipeline Orchestration

An ML pipeline is a versioned dependency graph from data arrival through validation, feature generation, training, evaluation, registry and optional deployment. The orchestrator manages scheduling/state; it does not automatically make task effects exactly once, data correct or promotions authorized.

## Workflow design

Define DAG tasks with explicit immutable inputs/outputs, execution identity and lineage. Use idempotent writes and atomic output publication so retries/resume are safe. Classify transient/permanent failures, bound attempts/time and set timeouts. Control concurrency, resource queues, dependencies, late data/watermarks, schedule overlap and backfill range. Pin code/container per run.

## Lifecycle and governance

Persist task/run checkpoints, logs and artifact references. Approval gates include evaluation and safety evidence; enforce promotion permissions outside the DAG UI as well. Manual reruns have explicit identity and deduplication. Backfills should have quotas, isolation and priority policy. Secrets come from managed identity/secret stores and are never task parameters/log content.

## Selection and operations

Compare managed, Airflow, Kubeflow or other orchestrators by integrations, scale, retries, visibility, security boundary, team skill and cost. Track completion/freshness SLO, duration, queue, retries, failure cause, data quality and artifact promotion. Test replay/backfill, partial failures, schedule changes and recovery.

## References

- [Apache Airflow](https://airflow.apache.org/docs/)
- [Kubeflow Pipelines](https://www.kubeflow.org/docs/components/pipelines/)
- [SageMaker Pipelines](https://docs.aws.amazon.com/sagemaker/latest/dg/pipelines.html)
- [Prefect](https://docs.prefect.io/)
