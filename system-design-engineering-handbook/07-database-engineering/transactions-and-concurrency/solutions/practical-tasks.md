# Database Transactions and Concurrency practical task solutions

1. **Expected approach:** Execute both updates in one bounded transaction; check affected rows and roll back if any invariant fails.
2. **Expected approach:** Use version checks for conflict detection at low contention; use locks where contention/coordination justifies waiting.
3. **Expected approach:** Update WHERE id=? AND version=? and increment version; treat zero rows as conflict.
4. **Expected approach:** Retry the whole transaction with bounded backoff only when idempotent and no external side effect escaped.
5. **Expected approach:** Construct concurrent schedule against target DB; add constraint/locking/serializable retry where invariant needs it.
6. **Expected approach:** Commit/reserve local state and coordinate a saga/outbox; do not keep DB transaction open across network latency.
7. **Expected approach:** Persist operation identity/state and reconcile before repeating; client timeout does not prove rollback.
8. **Expected approach:** Set bounded budgets inside request deadline; ensure cancellation/rollback and classify retryability.
9. **Expected approach:** Acquire resources in a deterministic global order and still handle deadlock aborts with bounded safe retry.
10. **Expected approach:** Track waits, age, conflicts, deadlock/serialization errors, retries and transaction duration by query/operation.
11. **Expected approach:** Use unique/check/foreign constraints and conditional updates so concurrent or alternate writers cannot bypass rules.
12. **Expected approach:** Local statement/constraint semantics only; they do not prove concurrent isolation behavior in the production engine.
