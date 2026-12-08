# AWS data engineering integration practical task solutions

1. **Expected approach:** Align partitions to query filters and time, cap cardinality, and monitor file size/skew.
2. **Expected approach:** Grant least-privilege actions on exact bucket prefixes, catalog resources and KMS keys; test effective access.
3. **Expected approach:** Use representative bytes-scanned metrics, partition pruning and column projection; record workgroup limits.
4. **Expected approach:** Write to versioned/staging paths, validate, then publish/commit with deterministic keys and reconciliation.
5. **Expected approach:** Trace the actual principal and resource grants through both layers; test allow/deny cases instead of assuming precedence.
6. **Expected approach:** Bound worker count, isolate input/output, reconcile counts and publish only after data-quality checks.
7. **Expected approach:** Use role-based short-lived access, scoped datasets, audit, masking/minimization and no embedded credentials.
8. **Expected approach:** Record source snapshot, code/query/schema versions, partition set and output checksum/manifest.
9. **Expected approach:** Compare actual objects to schema contract, measure null/new-field rates and block/quarantine incompatible changes.
10. **Expected approach:** Compact files with controlled job concurrency; compare planning/scan overhead and avoid overly coarse partitions.
11. **Expected approach:** Track job failures/retries/duration/cost, freshness, lag, row counts, partition skew and quality violations.
12. **Expected approach:** It tests string path validation only; no AWS API, IAM, Glue, Athena, KMS or Lake Formation policy is exercised.
