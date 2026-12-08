# Microservices Resilience Patterns

Resilience means sustaining acceptable behavior during faults and recovering within stated objectives. Define request deadlines, SLOs, dependency budgets, data-loss bounds and recovery goals before choosing mechanisms. Resilience controls prevent amplification; they do not make a dependency reliable or repair corrupted business state.

## Timeouts, retries and isolation

Propagate absolute deadlines or remaining budgets across calls. Set connection, request and queue timeouts with cleanup allowance. Retry only classified transient failures, with bounded attempts, exponential backoff, jitter, shared retry budgets and idempotency. A timeout does not prove the remote operation stopped: reconcile ambiguous outcomes. Circuit breakers track failures/slow calls and limit pressure; half-open concurrency and window/reset rules must be explicit. Bulkheads isolate concurrency, connection pools, queues and worker capacity; load shedding rejects lower priority work early. Rate limits are scoped by tenant/workload and include fairness and overload response.

## Degradation and recovery

Fallbacks can serve stale or partial data only with explicit freshness/validity semantics. Avoid fabricating defaults for critical values. Queue buffering smooths bursts but moves pressure into storage and age; impose bounds and dead-letter policy. Health checks distinguish liveness from readiness and avoid removing every replica due transient dependency checks. Recovery requires gradual traffic ramp, backlog drain rate limits, replay/idempotency, reconciliation and clear operator controls. Chaos experiments need hypotheses, blast-radius limits, abort conditions, measurement and follow-up; injecting faults alone is not evidence of resilience.

## References

- [Google SRE: cascading failures](https://sre.google/sre-book/addressing-cascading-failures/)
- [AWS Builders Library: timeouts, retries and jitter](https://aws.amazon.com/builders-library/timeouts-retries-and-backoff-with-jitter/)
- [AWS Well-Architected Reliability Pillar](https://docs.aws.amazon.com/wellarchitected/latest/reliability-pillar/welcome.html)
