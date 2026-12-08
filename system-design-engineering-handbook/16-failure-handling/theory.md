# Failure Handling

Distributed systems fail partially: a caller may time out while a downstream write succeeds, replicas may lag, and retries can amplify overload. Failure handling needs explicit deadlines, idempotency, safe fallback semantics and evidence that recovery works.

## Call and resource boundaries

Propagate an end-to-end deadline and allocate a budget across downstream calls. Retry only classified transient failures and only when operation is safe/idempotent; use bounded exponential backoff with jitter and total retry budget. Circuit breakers reduce pressure on unhealthy dependencies. Bulkheads isolate concurrency/queues; admission control and load shedding protect critical paths. Avoid nested retries and unbounded fanout.

## Partial outcomes and state

Define whether response can be partial and how freshness/completeness is represented. For commands, use idempotency keys, durable operation state and reconciliation when outcome is ambiguous. Queue poison messages need bounded attempts, quarantine, alert and replay ownership. Failover requires replication lag/RPO awareness, fencing and authoritative leadership to prevent split brain. Regional partitions require explicit consistency policy.

## Recovery and testing

Map failure modes to detection, mitigation, owner and customer behavior. Test dependency outage, overload, stale replica, duplicate request and recovery under controlled conditions. Verify integrity and authorization during fallback; never silently weaken them. Capture timelines and recovery evidence in incidents.

## References

- [Google SRE: Addressing cascading failures](https://sre.google/sre-book/addressing-cascading-failures/)
- [AWS Builders Library: Timeouts, retries, and backoff](https://aws.amazon.com/builders-library/timeouts-retries-and-backoff-with-jitter/)
- [AWS Well-Architected Reliability](https://docs.aws.amazon.com/wellarchitected/latest/reliability-pillar/welcome.html)
