# Database Fundamentals practical task solutions

1. **Expected approach:** Define keys/cardinality and read/write queries; justify normalized authoritative schema or deliberate denormalization.
2. **Expected approach:** Use stable identity with explicit uniqueness and lifecycle; test duplicate requests and key generation assumptions.
3. **Expected approach:** Enforce valid amount and relationship at the database so concurrent writes cannot bypass application prechecks.
4. **Expected approach:** Inspect representative query plan/selectivity/write impact and storage; keep indexes that justify their maintenance cost.
5. **Expected approach:** Debit/credit atomically with constraints/conditional updates and explicit rollback; verify concurrency conflicts.
6. **Expected approach:** Identify anomalies and engine behavior, then use constraints/locking/version conditions and integration tests.
7. **Expected approach:** Route read-your-write/critical decisions to authoritative consistent path; measure replication lag before stale-tolerant reads.
8. **Expected approach:** Set RPO/RTO, automate backups, restore to isolated environment and validate data/application recovery.
9. **Expected approach:** Compare relationships, transaction/query patterns, schema evolution, scale and consistency using measured workload.
10. **Expected approach:** Use stable idempotency key or query durable outcome and reconcile before repeating writes.
11. **Expected approach:** Use expand/backfill/contract, compatible application versions and migration verification.
12. **Expected approach:** It tests constraints, rollback and one index plan locally; it does not prove engine-specific isolation, performance or recovery.
