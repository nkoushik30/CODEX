# Feature Stores

A feature store manages feature definitions, lineage and serving across historical/offline training and online prediction paths. It does not automatically guarantee point-in-time correctness or training-serving parity. Define entity identity, event/availability time, transform version, missing semantics and ownership.

## Offline/online design

Offline storage supports large historical queries and training snapshots. Online storage serves low-latency values. Materialization moves consistent feature definitions to online serving; updates can come from batch or streaming. Point-in-time joins must use values available at prediction cutoff, including late-event policy. Version feature schema and transforms; compare identical samples across paths. Specify freshness, availability and stale fallback behavior.

## Governance and operations

Use tenant-aware keys, identity-derived authorization and scoped cache keys. Track source/version, owner, retention, sensitive classification and deletion propagation across online/offline stores, derived data and backups. Backfills should write a new version, validate and switch atomically without overwriting fresher online state. Monitor missingness, range/distribution, freshness, read/write errors and skew.

## References

- [Feast documentation](https://docs.feast.dev/)
- [Google Rules of ML: training-serving skew](https://developers.google.com/machine-learning/guides/rules-of-ml)
- [Tecton feature engineering guide](https://docs.tecton.ai/docs/)
- [AWS SageMaker Feature Store](https://docs.aws.amazon.com/sagemaker/latest/dg/feature-store.html)
