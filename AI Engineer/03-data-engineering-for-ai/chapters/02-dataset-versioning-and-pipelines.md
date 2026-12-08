# Dataset versioning and reproducible pipelines

**Priority:** P0 · **Prerequisites:** data schemas, Git and basic Python. **Goal:** transform source data into versioned, auditable training/evaluation artifacts with bounded resource use.

## Pipeline model

A data pipeline has explicit source, transformation, validation and sink boundaries. Separate extraction from transformation from loading (ETL) or extract-load-transform (ELT) according to where processing and governance belong. Each stage should define input schema, output schema, failure behavior, idempotency, privacy boundary and owner. A successful process exit is insufficient if it silently drops records or writes partial output.

```mermaid
flowchart LR
  A[Source snapshot] --> B[Ingest and checksum]
  B --> C[Validate schema and policy]
  C --> D[Transform and deduplicate]
  D --> E[Split and annotate]
  E --> F[Write versioned artifact]
  F --> G[Manifest and lineage]
  C -->|invalid| Q[Quarantine with reason]
```

Quarantine should preserve only what policy allows and restrict access; it must not become an unbounded store of sensitive rejected rows. A manifest records counts, hashes and transformation identity without exposing private examples.

## Version identity and reproducibility

A robust version record includes immutable source snapshot ID/hash, schema version, transformation source revision, parameters, dependency environment, split strategy/seed, partition counts and resulting artifact checksums. Record time zones, locale and ordering when they can affect results. Hashes detect byte changes but do not explain semantic changes; lineage and documented schemas do.

Reproducibility has layers: same Python dependencies, same source bytes, same transformation, same random partition assignment and same output artifact. Distributed systems can introduce nondeterministic ordering or aggregation; specify stable ordering and deterministic tie-breaking where needed. Floating-point operations can vary by implementation. State what reproducibility guarantee is actually provided.

## Idempotency, atomicity and retries

A pipeline is idempotent when repeating it for the same inputs/version produces the same intended result without duplicate side effects. Use stable run IDs and output paths, write to a temporary/versioned location, validate outputs, then publish a completion marker or atomically switch a pointer. If a task fails midway, consumers should not mistake partial output for a finished dataset. Retry transient storage/network failures with bounds; do not repeat non-idempotent labeling, billing or external API steps without deduplication keys.

Large files should be streamed or chunked; validate limits and avoid loading an entire corpus into memory unnecessarily. Parallel work requires controlled concurrency, deterministic aggregation and backpressure. Monitor input/output counts, rejected records, latency, throughput, resource use and cost.

## Data and model lineage

A training run should link to exact dataset version, feature/transform code, model source, dependency lock, parameters and evaluation report. A registry or experiment tracker can store this metadata, but access policy, retention and artifact integrity remain your responsibility. Do not store raw personal data in run metadata. Define deletion propagation for cached, copied, derived and exported artifacts.

## Practical tasks

1. Build a local pipeline that ingests a small licensed/synthetic source, validates schema, writes partitioned output and a manifest. Run it twice; compare checksums and counts.
2. Inject failure after transform but before publish. Demonstrate that readers cannot consume incomplete output; resume safely without duplicate rows.
3. Change one source record and show how the dataset version and downstream model lineage record the change.

## Troubleshooting

- **Same inputs, different output:** inspect nondeterministic ordering, unrecorded parameters, time zone/locale, library versions, parallel reduction or random seed handling.
- **Duplicate partitions:** inspect retries, run ID idempotency and publish marker semantics.
- **Partial dataset marked complete:** separate staging and committed versions; publish only after validation.
- **Pipeline memory spike:** stream/chunk, inspect skew and large joins, set resource budgets and backpressure.
- **Deletion request not fully honored:** trace replicas, caches, exports, feature stores and derived artifacts under retention policy.

## Assessment

1. Which metadata belongs in a dataset manifest?
2. Why does a hash not describe semantic change?
3. How should a pipeline publish output atomically?
4. What operations are unsafe to retry without deduplication?
5. How can parallel transformations break determinism?
6. Why are run IDs useful?
7. What should happen to invalid records?
8. How do you track lineage without copying raw private examples?
9. What does idempotency mean for a data build?
10. How do you prove a rerun used the same source and code?

## Key notes

- Define stage contracts and schema at every boundary.
- Keep immutable source references and checksums.
- Record code, parameters, environment, splits and output hashes.
- Semantic version changes need more than a byte hash.
- Write to staging and publish only after validation.
- Make retries bounded and side effects idempotent.
- Track rejected data under access/retention policy.
- Stream or chunk large inputs.
- Parallelism requires backpressure and deterministic merge rules.
- Track row counts and rejection reasons without sensitive values.
- Model runs should reference exact data versions.
- Experiment metadata also needs access control and retention.
- Deletion must include copies, caches and derived artifacts.
- Monitor resource use and data pipeline cost.
- State actual reproducibility limits.

## References and research status

[MLflow Tracking](https://mlflow.org/docs/latest/ml/tracking/), [DVC documentation](https://dvc.org/doc), [Apache Airflow](https://airflow.apache.org/docs/), and [AWS SageMaker ML Lineage](https://docs.aws.amazon.com/sagemaker/latest/dg/lineage.html). External pages could not be fetched because of HTTP tunnel 403; current features and versions remain unverified.
