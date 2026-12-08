# Reliability Fundamentals

Reliability is the ability to deliver required user-visible behavior under stated operating conditions. It includes availability, durability, correctness, latency and recoverability; a high uptime percentage alone does not prove data integrity or safe behavior. Start with a clear service boundary and a measurable event.

## Objectives and failure models

Define SLI numerator/denominator, population, window and exclusions. An SLO sets a target and error budget. Identify dependencies, fault domains, correlated failures, capacity limits and partial degradation. Availability calculations depend on topology and independence assumptions; document those assumptions rather than multiplying nines blindly. Set durability and recovery objectives separately.

## Resilience patterns

Use bounded end-to-end deadlines, retries only for transient errors, exponential backoff with jitter and idempotency for repeated side effects. Circuit breakers, bulkheads, admission control and load shedding limit propagation. Replication/redundancy need independent failure domains and consistency policy. Fallbacks must preserve security/correctness constraints and expose stale/degraded state. Plan capacity headroom, graceful maintenance, rollback and dependency contracts.

## Operational validation

Track user-facing errors, latency, saturation, error budget, incident impact and recovery time. Test dependency loss, zone loss, overload and restoration safely; validate alerting and runbooks. Assign service ownership, on-call and recovery responsibility. Review incidents for systemic fixes and revisit objectives when workload or customer needs change.

## References

- [Google SRE Book](https://sre.google/sre-book/table-of-contents/)
- [AWS Well-Architected Reliability Pillar](https://docs.aws.amazon.com/wellarchitected/latest/reliability-pillar/welcome.html)
- [NIST SP 800-34 Contingency Planning](https://csrc.nist.gov/pubs/sp/800/34/r1/upd1/final)
