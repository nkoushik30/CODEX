# SQL for Machine Learning Data Work

SQL is often the reproducible boundary between raw events and model-ready datasets. This lesson focuses on relational semantics that can silently corrupt features: joins, duplicate grain, `NULL`, time windows, deterministic ordering, leakage and point-in-time correctness. The lab executes a small SQLite feature query; it does not validate warehouse-specific performance or temporal joins at scale.

## Define grain before joining

State what one row represents before writing a query: event, account-day, user or prediction. Verify key uniqueness on both sides of a join. A one-to-many join duplicates labels and changes the effective training weight; aggregate deliberately or retain a documented event grain. Prefer explicit join conditions and project named columns instead of `SELECT *`. Test row counts, key uniqueness and unmatched rates at each transformation.

## Missing values, time and leakage

SQL uses three-valued logic: comparisons with `NULL` are unknown, so use `IS NULL` and explicit missingness policies. A `LEFT JOIN` followed by a right-table predicate in `WHERE` may remove unmatched rows and act like an inner join. Define UTC/time-zone conversion and event-time versus processing-time semantics. For training examples at time *t*, only use information available by *t*; an ordinary join to a current dimension table can leak future state. Use validity intervals or point-in-time joins and test boundary timestamps.

## Determinism and scale

Use explicit `ORDER BY` with a unique tie-breaker for stable extracts. Window frames need deliberate partition, ordering and frame boundaries. Avoid non-deterministic sampling when reproducibility matters. Push filters and projections where appropriate, then inspect the warehouse's query plan and bytes scanned on representative volumes. Parameterize values; never splice untrusted input into SQL text. Record query version, snapshot date, source lineage and row-count checks with every dataset build.

The fixture creates event and label tables and materializes an aggregate with bound date parameters. It tests a small known result and does not prove leakage-free features or warehouse execution. References: [SQLite SELECT](https://www.sqlite.org/lang_select.html), [PostgreSQL table expressions](https://www.postgresql.org/docs/current/queries-table-expressions.html), [BigQuery query syntax](https://cloud.google.com/bigquery/docs/reference/standard-sql/query-syntax).
