# Circuit breakers, bulkheads and graceful degradation

## Learning objectives

This chapter develops resilience controls for services that depend on other services. You will choose finite concurrency and queue limits, reason about circuit-breaker states, design fallbacks around business correctness, and plan recovery without creating a second load spike.

## 1. Why isolation matters

A slow dependency consumes resources while callers wait. If all request workers are blocked on one dependency, unrelated endpoints can fail too. A bulkhead limits the resources one dependency or workload can consume: separate connection pools, concurrency semaphores, worker pools, queue limits or per-tenant quotas. Isolation is useful only if shared resources such as CPU, memory and database connections are also considered.

Queues must be bounded. When the queue is full, reject, shed or defer work with an explicit response. An unbounded queue increases latency and memory use until the service fails broadly. Choose which requests are most valuable and which can be delayed or dropped, based on product requirements.

## 2. Circuit-breaker states

A typical breaker has three states:

- **Closed:** calls flow; failures and latency are measured.
- **Open:** calls are rejected quickly or sent to an explicit fallback after a threshold is reached.
- **Half-open:** a limited number of probe calls test whether recovery has occurred.

Thresholds can use error ratio, consecutive failures, slow-call ratio or a combination over a time window. Minimum sample size matters: a ratio based on one request is noisy. The open duration and probe concurrency should fit dependency recovery characteristics. Breakers need bounded state per dependency and observable transitions.

Do not treat every error as a dependency failure. Validation errors, caller cancellations and authorization denials usually should not trip a breaker. Classify errors using the client's actual response semantics, and test them. Different operations against one host may need different policies if their reliability or business impact differs.

## 3. Fallback and graceful degradation

A fallback is a product decision. Cached catalog descriptions may be served stale for a defined period; an access-control check should not grant access based on stale authorization; a payment status may need to show “pending” until reconciled. Define maximum staleness, user-visible wording and recovery behavior.

Avoid fallback chains that multiply hidden work. If the primary dependency fails and each request immediately calls two alternates, the fallback path can overload all systems. Use separate concurrency budgets, deadlines and circuit state for fallback dependencies. If no safe fallback exists, fail clearly and quickly.

## 4. Recovery and retry interaction

When a dependency recovers, releasing every queued request at once can create a surge. Keep queues bounded and drain at controlled concurrency. Half-open probes should be limited. Retries should observe the same overall deadline and not bypass the breaker. If a request was rejected while open, the client should not retry in a tight loop.

Provide operators with breaker state, failure classification, open duration, probe outcome, in-flight requests, queue depth and fallback rate. Avoid dashboards with only a “healthy” indicator; they should reveal which dependency and operation is impaired.

## 5. Exercise: protect a catalog API

A product page reads a catalog service and an image metadata service. The catalog can be served from cache for at most ten minutes; image metadata is noncritical.

1. Choose per-dependency concurrency limits and bounded queue behavior.
2. Define breaker error classes, minimum sample and recovery probe policy.
3. Decide response behavior for cached catalog, cache miss, and image metadata failure.
4. State how operators identify whether the breaker is open or the cache is stale.
5. Describe a controlled recovery sequence.

**Worked outline:** Bound catalog calls and allow a cache fallback only while its recorded age is within ten minutes. If the cache is expired and the catalog breaker is open, return a clear temporary error or reduced page according to product requirements. Limit image requests separately and omit images when that noncritical dependency fails. Exclude invalid requests and caller cancellation from breaker statistics. On recovery, use a small half-open probe count and gradually restore concurrency. Measure cache age and fallback response count.

## 6. Common mistakes

- **Breaker opens too easily:** small traffic volume or caller cancellations trigger a false outage. Review sample thresholds and classification.
- **Fallback hides a prolonged incident:** users receive stale data without a clear freshness indicator. Expose stale state and alert on duration.
- **Queue is merely moved:** a local queue is bounded but forwards to another unbounded queue. Trace the full path.
- **Recovery overloads the dependency:** many clients probe or retry simultaneously. Add jitter, limit probes and ramp traffic gradually.
- **Breaker state is invisible:** operators cannot distinguish application rejection from dependency failure. Add state metrics and structured transitions.

## Review questions

1. How does a bulkhead reduce the blast radius of a slow dependency?
2. Which failures should usually be excluded from breaker thresholds?
3. Why can a retry policy undermine an open breaker?
4. What business rules determine whether stale data is an acceptable fallback?

## References to verify

AWS Builders' Library: <https://aws.amazon.com/builders-library/> · Google SRE Book, *Handling Overload*: <https://sre.google/sre-book/handling-overload/> · Microsoft Azure Architecture Center, *Circuit Breaker pattern*: <https://learn.microsoft.com/azure/architecture/patterns/circuit-breaker>. These sources could not be retrieved through the current environment (HTTP tunnel 403); library-specific behavior varies and should be checked in current documentation.
