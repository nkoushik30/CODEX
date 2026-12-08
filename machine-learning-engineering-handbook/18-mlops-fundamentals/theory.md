# MLOps Fundamentals

MLOps applies software delivery, data engineering and operational governance to the model lifecycle. The unit of release is a traceable combination of model artifact, preprocessing, schema, runtime and configuration. A notebook result is not a production pipeline until inputs, execution and validation are repeatable.

## Lifecycle and pipeline

Stages include data ingestion/validation, feature transformation, training, evaluation, registry, approval, deployment, monitoring and retirement. Each stage declares versioned inputs/outputs, owner, permissions and retry/idempotency behavior. Capture source revision, data snapshot, config, dependencies, seed, metrics, artifact digest and lineage. CI gates cover code/schema/data quality, leakage checks, feature parity, task/safety thresholds, image/provenance and deployment compatibility.

## Promotion and operations

Promote immutable artifacts through controlled registry states; do not silently retrain or overwrite mutable tags per environment. Require evaluation evidence and risk-based approval, then shadow/canary with rollback. Monitor serving SLO, feature freshness, drift, quality proxies, safety and subgroup outcomes. Triggered retraining requires data validation and promotion gates. Maintain rollback, incident, model retirement and deletion policies.

## Security and governance

Use scoped short-lived identities, protected data access and isolated execution. Treat training code/artifacts as supply-chain assets. Separate developer, pipeline, registry and production permissions. Record access, approvals and deployment lineage; retain only under policy. Name operational owner for data/model/service alarms.

## References

- [Google MLOps architecture](https://cloud.google.com/architecture/mlops-continuous-delivery-and-automation-pipelines-in-machine-learning)
- [MLflow](https://mlflow.org/docs/latest/)
- [Kubeflow Pipelines](https://www.kubeflow.org/docs/components/pipelines/)
- [NIST AI RMF](https://www.nist.gov/itl/ai-risk-management-framework)
