# Data Engineering for Machine Learning

ML data engineering turns source records into versioned, validated datasets with explicit time and identity semantics. A pipeline must make retries safe, detect schema and quality drift, preserve lineage and bound compute and storage. This lesson covers batch and streaming, ingestion, contracts, idempotency, partitioning, late data, quality checks, backfills, privacy and reproducibility. The local lab validates a small in-memory event table; it is not a distributed pipeline.

## Pipeline boundaries and contracts

Define source ownership, event schema, stable entity/event keys, event time, processing time and retention. Validate required fields, ranges, key uniqueness, null rates and freshness at ingestion and before training. Separate raw immutable records from curated features; preserve provenance so a bad transformation can be replayed. Version schema changes and use compatibility rules for producers and consumers.

## Reliability and temporal correctness

Assume retries can duplicate work and delivery can be delayed or reordered. Use idempotent upserts keyed by event identity, checkpoints and explicit late-arrival windows. Exactly-once labels do not ensure exactly-once external side effects. Backfills need bounded concurrency, isolation from live jobs and a reconciliation plan. Partition by common filters while avoiding tiny files and hot keys. For training, retain the point-in-time availability needed to reconstruct features at prediction time.

## Data quality, privacy and operations

Track row counts, freshness, volume, schema versions, duplicates, nulls and distribution summaries by source/partition. Define which failures stop a pipeline and which quarantine records. Minimize sensitive fields, apply access and retention policies and audit exports. A passing schema check alone is not model readiness: verify labels, temporal leakage, cohort coverage and split isolation. Monitor job duration, retries, lag, cost and backfill impact.

References: [Apache Beam programming guide](https://beam.apache.org/documentation/programming-guide/), [Great Expectations](https://docs.greatexpectations.io/docs/), [TFX data validation](https://www.tensorflow.org/tfx/guide/tfdv). The helper fixture is a local contract example only.
