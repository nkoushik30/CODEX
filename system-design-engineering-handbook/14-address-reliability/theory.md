# System Design Step 8: Address Reliability

Reliability is the probability a system performs its required function over time under stated conditions. Translate user expectations into SLOs and recovery objectives, then identify failure modes, correlated dependencies, data correctness and recovery steps. High availability without correct state is not reliable service.

## Reliability analysis and targets

Define SLI with numerator/denominator, population, window and exclusions. SLO and error budget guide change risk and operational response. Model service dependency graph; independent availability multiplication is only a simplifying assumption and shared power/network/control planes create correlated failures. Use fault tree/FMEA to rank severity, likelihood and detectability. Set RTO/RPO for each data/workflow tier and test against them.

## Mechanisms

Use redundancy across failure domains, health-aware load balancing, graceful degradation, timeouts, bounded retries/jitter, circuit breakers, bulkheads, rate limits and load shedding. Make side effects idempotent and reconcile ambiguous outcomes. Replication supports availability/durability but propagates corruption/deletion; backup, immutability, versioning and restore drills are separate. Stateful recovery needs leader fencing, quorum/consistency, replay and dedup. Multi-region designs specify failover authority, split-brain prevention, replication lag and conflict resolution.

## Operations and validation

Monitor user SLIs and saturation; alerts need owner/runbook. Rehearse restore, AZ/region failure, dependency timeout, expired credentials, quota exhaustion, queue backlog and bad deploy. Chaos experiments need hypothesis, blast radius, abort signal and recovery verification. Practice incident command, communication, rollback and postmortem improvements. Capacity must survive failure while protecting downstream dependencies; recovering too aggressively can trigger another outage.

## References

- [Google SRE: service level objectives](https://sre.google/sre-book/service-level-objectives/)
- [AWS Well-Architected Reliability Pillar](https://docs.aws.amazon.com/wellarchitected/latest/reliability-pillar/welcome.html)
- [NIST contingency planning](https://csrc.nist.gov/pubs/sp/800/34/r1/upd1/final)
