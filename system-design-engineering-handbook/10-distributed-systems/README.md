# Replication, consistency and coordination

A distributed system has independent processes, variable network latency and partial failure. An unavailable peer can be crashed or simply unreachable. Synchronous replication waits for a configured acknowledgment rule, while asynchronous replication may lose data at failover. Read-your-writes, monotonic reads, causal consistency and linearizability are different properties. Linearizability relates operations to a single order respecting real-time precedence. During a partition, a system that must preserve it cannot accept every request at every isolated replica. CAP's availability refers to responses from nonfailed nodes in its model, distinct from an operational monthly SLA.

Consensus protocols agree on ordered changes through quorums, terms and membership rules. In a three-node majority group, two nodes can form quorum and one isolated node cannot commit a new entry under the same membership. A majority count alone does not prove consistency. A leader-election, log-matching and commitment protocol must enforce the invariants. Raft terms fence older leaders. Leases depend on clock and fencing assumptions. A stale worker returning after expiry needs its writes rejected by the resource, not merely by its local clock. Lamport clocks give a causality-consistent order where a known happens-before implies increasing timestamp, but the converse fails. Unique IDs are a separate concern from global order.

Sharding distributes ownership. Consistent hashing can limit remapping as membership changes, while virtual nodes reduce placement skew. A very popular key can still be hot. A two-phase commit coordinator can block progress while a decision is unavailable. Sagas use separately committed steps and compensation under explicit workflow semantics. Compensation cannot undo every external action.

## Interview and revision

Explain why a lease alone is insufficient when a paused old owner resumes after its lease expires. Require a monotonically increasing token checked at the authority.

## Practice

Complete the [guided and independent exercises](PRACTICE.md), then compare with the [worked solution](SOLUTIONS.md).

## References

Supporting source locations accessed on 2026-12-08. Reference versions support the cited mechanism areas and do not constitute a verified compatibility matrix for later integration exercises.

- [PostgreSQL 17 transaction isolation](https://raw.githubusercontent.com/postgres/postgres/REL_17_STABLE/doc/src/sgml/mvcc.sgml)
- [HTTP Semantics specification source](https://raw.githubusercontent.com/httpwg/http-core/main/rfc9110.xml)
- [MADR decision record template](https://raw.githubusercontent.com/adr/madr/develop/template/adr-template.md)

## Dedicated follow-up chapter

Study [consistent hashing, replication and membership changes](consistent-hashing.md) alongside a runnable Java ring and deterministic remapping experiment.
