# Consistency and Availability

Consistency describes what reads may observe after writes. Availability describes whether requests return a useful response under a defined measurement. Neither is a single universal switch: specify operation, scope, failure model, latency target and denominator.

## Consistency guarantees

Linearizability makes operations appear atomic in one order consistent with real time. Sequential consistency requires one order that respects each process’s program order, but not necessarily real time. Causal consistency preserves cause-before-effect order while concurrent updates may be observed differently. Eventual consistency promises convergence under assumptions such as updates stopping and repair continuing; it does not define how quickly or which conflicting value wins. Read-your-writes and monotonic reads are useful session guarantees weaker than global linearizability.

## Availability and objectives

Define availability as successful eligible requests over eligible requests during a window. Explicitly define slow responses, partial results, planned maintenance, exclusions and dependency failures. A time-based 99.9% objective over 30 days allows 43.2 minutes of unavailability. An error budget turns reliability tradeoffs into a measurable policy. A response after its useful deadline may count as failure. Independent components in series multiply availability; redundancy math depends on independence that shared control planes, DNS, deployments and networks can violate.

## Partitions and consistency choices

During a network partition, preserving a strong consistency guarantee can require delaying or rejecting some operations; continuing can require stale reads or conflict resolution. CAP describes this partition-time tradeoff, not a universal choose-two menu. Guarantees can vary per operation and data. Quorum intersection is meaningful only with the protocol’s versioning, membership and failure assumptions. State stale-read bounds, write acknowledgments, conflict policy and repair behavior. References: [Google SRE: SLOs](https://sre.google/sre-book/service-level-objectives/), [Gilbert and Lynch CAP proof](https://users.ece.cmu.edu/~adrian/731-sp04/readings/GL-cap.pdf), [Jepsen consistency models](https://jepsen.io/consistency), [AWS Reliability Pillar](https://docs.aws.amazon.com/wellarchitected/latest/reliability-pillar/welcome.html).

The fixture calculates a simple time-based budget, independent series availability and whether quorum set sizes intersect. It does not model correlated failures, request-weighted availability, a quorum protocol, latency or failover.
