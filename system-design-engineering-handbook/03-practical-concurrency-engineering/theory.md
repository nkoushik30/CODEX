# Practical concurrency engineering

Concurrency engineering turns correctness and capacity principles into operational policies. Every queue, lock, retry and asynchronous handoff changes how work accumulates and fails. This chapter covers admission control, bounded queues, retry budgets, exponential backoff with jitter, idempotency, bulkheads, cancellation, hedging risks, overload response and fault testing. The lab calculates a capped full-jitter retry delay; it does not simulate a distributed outage.

## Admission, queues and load shedding

Limit in-flight requests at the point where a scarce resource is consumed. A bounded queue absorbs short bursts but adds waiting and memory cost; choose size from deadline and drain capacity. Reject, defer or degrade explicitly when saturated. Use bulkheads to isolate dependencies and tenants. Load shedding should preserve critical paths and return a clear retry signal where possible. Measure queue age, not only depth.

## Retries and idempotency

Retry only transient failures within a shared end-to-end budget. Exponential backoff reduces request rate as failures persist; random jitter avoids synchronized retry waves. Honor server retry guidance without exceeding caller deadline. Coordinate retries across layers to avoid multiplicative amplification. A timed-out write may have committed, so require idempotency keys, durable deduplication or operation reconciliation before replay. Hedged requests can lower tail latency for safe idempotent reads but increase load; cancel losing work only where cancellation is meaningful.

## Coordination and repair

Prefer atomic database constraints and transactions over ad hoc distributed locks for data invariants. When leases are necessary, use fencing tokens and define partition behavior. Outbox/inbox patterns bridge transaction and messaging boundaries but require replay, retention and repair procedures. Dead-letter queues need ownership, alerting and controlled redrive; a DLQ that no one examines is silent data loss.

## Validate failures, not just happy paths

Inject timeouts before and after commit, duplicate delivery, slow dependencies, process restart, queue saturation and partial regional failure. Verify invariants, user-visible status and recovery. Track retries, duplicate suppression, rejections, cancellations, queue drain time and reconciliation actions. Run load tests at realistic quotas and failure rates. The helper test covers only a pure delay calculation and cannot establish resilience of a service. [Google SRE overload chapter](https://sre.google/sre-book/handling-overload/), [AWS Builders' Library: timeouts, retries and jitter](https://aws.amazon.com/builders-library/timeouts-retries-and-backoff-with-jitter/), [Resilience4j retry guide](https://resilience4j.readme.io/docs/retry).
