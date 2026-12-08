# Resilience Patterns

Resilience patterns limit the impact of partial failure; they do not make a dependency reliable. Combine them with explicit service objectives, capacity limits and recovery plans.

## Timeout, retry and backoff

Set a deadline based on caller budget and propagate remaining time downstream. Retry only transient failures and only when the operation is idempotent or has a stable idempotency key. Use bounded exponential backoff with jitter, a retry budget and maximum elapsed time. Retry storms multiply load during recovery; coordinate retries across layers instead of stacking them blindly.

## Circuit breaker, bulkhead and rate limit

A circuit breaker moves closed -> open after configured failures, then permits a limited half-open probe after cooldown. Choose failure/slow-call thresholds and reset behavior deliberately; too sensitive creates unnecessary outages, too lenient wastes capacity. A bulkhead isolates threads/connections/queues per dependency. Rate limiting protects a service or tenant with a defined key and response policy. Fallback should preserve a useful invariant (cached/stale response or explicit unavailable state), not silently return misleading data.

## Graceful degradation

Define which functions remain available when a dependency fails. Bound queues, shed low-priority work and return clear partial results. Resilience4j provides composable Java implementations, but decorator order changes semantics: circuit-breaker around retry differs from retry around breaker. Test timeouts, open/half-open transitions, recovery, cancellation and metrics. References: [Resilience4j](https://resilience4j.readme.io/docs), [AWS retries and jitter](https://aws.amazon.com/builders-library/timeouts-retries-and-backoff-with-jitter/), [Google SRE cascading failures](https://sre.google/sre-book/addressing-cascading-failures/), [Spring Cloud CircuitBreaker](https://docs.spring.io/spring-cloud-circuitbreaker/reference/).

The fixture below models a small closed/open/half-open breaker using an injected monotonic time value. It is pedagogical and lacks concurrency safety, metrics and real call execution.
