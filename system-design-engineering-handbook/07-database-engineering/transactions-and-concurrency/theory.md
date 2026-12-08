# Database Transactions and Concurrency

Transactions group operations around invariants while concurrent requests interleave. Correctness depends on isolation, constraints, lock/update strategy, retry behavior and engine semantics. This chapter covers ACID, lost updates, dirty/non-repeatable reads, write skew, optimistic/pessimistic locking, deadlocks, transaction retries, idempotency and timeout ambiguity.

## Isolation and anomalies

Read committed, repeatable read and serializable have engine-specific semantics. A transaction name alone does not guarantee the same anomaly set across engines. Identify the invariant and possible concurrent schedules. Use unique/check constraints, conditional updates or serializable transactions with retry as appropriate. A read-then-write precheck can race; make the mutation conditional and inspect affected rows.

## Locking and retries

Optimistic locking uses a version predicate and detects conflict; pessimistic locking holds locks and may block. Establish consistent lock order to reduce deadlocks. A deadlock victim can often retry the entire transaction with bounded backoff, but only if the operation is idempotent and external effects are not duplicated. Timeouts can leave commit outcome ambiguous. Use an idempotency key, durable operation state or reconciliation rather than assuming timeout means rollback.

## Operations and verification

Keep transactions short, avoid network calls while holding locks, set timeouts and observe wait/deadlock/serialization failure rates. Test on the target engine with concurrent sessions; sequential unit tests do not establish serializability. The SQLite fixture exercises conditional update and transaction rollback in one local process only. References: [PostgreSQL transaction isolation](https://www.postgresql.org/docs/current/transaction-iso.html), [PostgreSQL explicit locking](https://www.postgresql.org/docs/current/explicit-locking.html), [SQLite isolation](https://www.sqlite.org/isolation.html).
