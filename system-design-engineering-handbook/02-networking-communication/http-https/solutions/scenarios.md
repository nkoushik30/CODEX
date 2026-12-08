# HTTP and HTTPS scenario responses

## HTTP-01
Assign an idempotency key per logical payment and atomically persist the key, payload fingerprint and outcome. A retry with the same payload returns the stored result; a changed payload conflicts. Handle concurrent first requests with a uniqueness constraint. Provide operation lookup for ambiguous commit state and test duplicate races.

## HTTP-02
Retry only selected transient failures under one end-to-end deadline with capped exponential backoff, jitter and Retry-After. Set per-dependency retry budgets, concurrency limits and circuit breaking; avoid layered retry multiplication. Track attempt rate, queue depth, latency and success before restoring traffic.

## HTTP-03
Stop unsafe shared reuse while investigating. Inspect personalized headers, cookie and authorization behavior, cache key and Vary; purge affected entries and rotate exposed credentials if indicated. Test anonymous, user A and user B with varied headers across CDN and origin, then verify both headers and body isolation.

## HTTP-04
Compare failing clients' trust stores, chain building and hostname/time validity. Stage an overlapping chain and test representative client versions before deployment. Monitor handshake failures by client cohort; retain a reversible deployment and rollback threshold. Do not disable validation to restore compatibility.

## HTTP-05
Allocate explicit budgets to fan-out and reserve response/cleanup time. Propagate deadlines and cancellation. Return partial data only if the API defines degraded semantics and marks missing components; otherwise fail predictably. Measure per-hop latency and tail behavior under correlated load.
