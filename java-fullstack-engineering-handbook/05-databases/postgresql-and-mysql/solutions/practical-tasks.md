# PostgreSQL and MySQL practical answers

1. Use engine/version-specific concurrency schedules; do not infer from isolation name alone.
2. Conditional update/constraint and verify at most available stock is reserved.
3. Partial index directly filters rows in PostgreSQL; MySQL example uses generated value/index as a different tradeoff; verify plan.
4. Pin JSON type/operators/index expression and benchmark representative queries.
5. Set explicit timezone/collation, compare accent/case/order and round trips.
6. Use each engine's online/lock options, monitor replication/lag and rollback; rehearse on production-sized copy.
7. Update WHERE id/version; check row count and expose conflict, bounded safe retry.
8. Bound pool to capacity, connection/validation/query timeout, leak detection and metrics.
9. Run same behavior suite and engine-specific failure cases in CI service matrix.
10. Restore isolated backup and measure recovery-point and recovery-time evidence.
11. Simulate primary failover, connection invalidation, retry budget and ambiguous transaction.
12. List syntax/semantics/operational exceptions explicitly and test every supported release.
