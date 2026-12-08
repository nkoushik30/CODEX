# Distributed Systems Interview Preparation

Distributed-systems interviews test precise reasoning under partial failure. State the operation, consistency guarantee, fault model and assumptions. Avoid claiming “exactly once,” “CAP” or “strong consistency” without describing what a client can observe.

## Core reasoning patterns

For replication, specify write acknowledgment, replica membership, read selection, quorum intersection, epochs, stale-read behavior and repair. Distinguish linearizable, sequential, causal and eventual consistency using operation histories. For leader election, discuss terms/epochs, quorum, fencing and clock/lease assumptions; a timeout alone does not prove a node is dead.

For messaging, describe delivery semantics, offset/ack order, idempotent effects, outbox/inbox, poison message, replay and schema evolution. For transactions, compare 2PC blocking/coordinator risk with saga compensation and local transaction/outbox. For partitions, name which operations remain available and how conflict/recovery works.

## Interview practice

Explain a concrete history or failure timeline. Calculate quorum overlap. Walk crash windows for a consumer. Identify hot keys and ordering constraints. State retry deadline/idempotency. Finish with invariant, alternative, residual risk and a test plan.

## References

- [Designing Data-Intensive Applications](https://dataintensive.net/)
- [Jepsen analyses](https://jepsen.io/analyses)
- [Raft paper](https://raft.github.io/raft.pdf)
- [Google Spanner paper](https://research.google/pubs/spanner-googles-globally-distributed-database/)
