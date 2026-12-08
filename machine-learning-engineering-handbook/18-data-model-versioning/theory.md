# Data and Model Versioning

A model result is reproducible only when source data, transformations, split, code, configuration, runtime and artifact versions are traceable. Human-readable tags are useful labels but may be mutable; use immutable snapshots/digests for identity.

## Dataset and feature versions

Capture source object/version, schema, transformation code/parameters, time boundaries, split manifest, row counts and content digest. Point-in-time feature semantics must be versioned with code and availability rules. Define how schema changes propagate through consumers. A dataset “latest” tag is not a reproducible snapshot.

## Model and deployment versions

Version weights, architecture/config, tokenizer, preprocessing, runtime dependencies and input/output signature. Bind training run and evaluation to exact data/model versions. At deployment, resolve aliases to immutable digest and record it with configuration/cohort. Rollback requires compatible schema/features/runtime, not only old weights.

## Governance

Protect registries/snapshots with scoped access, encryption, audit and retention. Immutable history must not override privacy deletion obligations: define governed erasure/retraining treatment across source, derived features, backups and artifacts. Track provenance and approval for corrections and releases.

## References

- [DVC data versioning](https://dvc.org/doc/user-guide/data-management)
- [Delta Lake time travel](https://docs.delta.io/latest/delta-batch.html#-time-travel)
- [MLflow Model Registry](https://mlflow.org/docs/latest/ml/model-registry/)
- [W3C PROV](https://www.w3.org/TR/prov-overview/)
