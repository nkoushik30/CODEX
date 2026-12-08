# Distributed Transactions

A business workflow spanning databases and services cannot assume one local ACID transaction covers every side effect. Define invariants, commit points, duplicate behavior and recovery before choosing 2PC, saga, outbox or compensation.

## Two-phase commit

Two-phase commit asks participants to prepare, then a coordinator commits or aborts. It can provide atomic decision semantics under protocol/storage assumptions but may block while participants hold prepared state and the coordinator is unavailable. It adds latency and operational coupling. Use only where participants support the protocol and blocking/recovery costs are acceptable.

## Sagas and compensation

A saga is a sequence of local transactions with compensating actions for earlier completed steps if a later step fails. Compensation is a new business action, not a rollback: it may fail, be delayed or be impossible (e.g., refund instead of erase). Persist progress and make every step/compensation idempotent. Orchestration centralizes decisions; choreography communicates through events but can obscure global state. Define retries, deadlines, terminal/manual-recovery states and user-visible status.

## Outbox, inbox and observability

Transactional outbox atomically stores local state and message intent; a publisher retries, so consumers need idempotency/inbox deduplication. Do not claim exactly-once business effect from broker delivery alone. Record workflow id, step, attempt, outcome and compensation status. Reconcile stuck workflows and expose operator repair. References: [Saga paper](https://doi.org/10.1145/38713.38742), [AWS Saga pattern](https://docs.aws.amazon.com/prescriptive-guidance/latest/cloud-design-patterns/saga.html), [AWS transactional outbox](https://docs.aws.amazon.com/prescriptive-guidance/latest/cloud-design-patterns/transactional-outbox.html), [Microservices.io saga](https://microservices.io/patterns/data/saga.html).

The lab executes local callables in order and compensates completed steps in reverse after failure. It cannot simulate crash recovery, durable workflow state or distributed atomicity.
