# System concurrency practical answers

1. Both read 10, each writes 11; one increment is lost.
2. Debited and credited amounts balance; no negative balance if prohibited; operation applied once.
3. Pessimistic lock prevents concurrent change but can block; optimistic checks version and retries/conflicts.
4. Same key/same payload returns recorded outcome; same key/different payload conflicts.
5. Crash after effect before key write repeats effect; key before effect can suppress work never committed.
6. L=λW only for stable long-run averages under consistent units; state assumptions.
7. Semaphore/bulkhead plus queue/reject policy and deadline; align with DB capacity.
8. Monotonic token checked by resource to reject stale lease holders after expiry.
9. Bound retries/deadline, jitter and surface conflict; partition hot-key work if semantics allow.
10. Acquire both account locks in deterministic ID order; assert ledger invariant under barriers.
11. Crash/restart at each boundary and replay; verify durable idempotency and reconciliation.
12. Unit tests verify invariant in process; load tests reveal contention/capacity; fault tests validate persistence/partition behavior.
