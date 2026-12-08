# Distributed systems and resilience

**Priority:** P1 · **Goal:** reason about partial failure and bounded dependency behavior.

Distributed components communicate over networks that can delay, duplicate or lose messages. A timeout means the caller stopped waiting; it does not prove the remote operation did not happen. Retries can amplify load and duplicate non-idempotent work. Use per-operation timeouts, retry only safe/transient failures, apply bounded backoff with jitter, and limit concurrent requests.

Queues decouple producers and consumers but introduce backlog, ordering, duplication and poison-message concerns. Consumers should be idempotent or deduplicate by stable identifiers. Dead-letter queues aid diagnosis but need retention and replay procedures. Circuit breakers can stop repeated calls to a failing dependency, but can also hide recovery if poorly tuned.

Design failure budgets and graceful degradation around user value. Prefer explicit overload responses over unbounded queues or thread exhaustion. Document consistency and ordering guarantees rather than assuming “exactly once.”

## Practical work

1. Simulate a slow upstream and show the effect of bounded timeout and concurrency limits.
2. Make a message consumer safe against duplicate delivery and document ordering assumptions.
3. Define a degraded mode for an optional dependency and a metric that would reveal its use.

## References

AWS Well-Architected Reliability Pillar: <https://docs.aws.amazon.com/wellarchitected/latest/reliability-pillar/welcome.html> · Google SRE book: <https://sre.google/sre-book/table-of-contents/>

## Detailed chapters

- [Timeouts, retries and idempotency](chapters/01-timeouts-retries-and-idempotency.md)
- [Circuit breakers and bulkheads](chapters/02-circuit-breakers-and-bulkheads.md)
