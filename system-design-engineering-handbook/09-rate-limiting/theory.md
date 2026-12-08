# Rate Limiting

Rate limiting bounds request or resource consumption to protect fairness, cost and availability. Algorithms include fixed window, sliding window/log, sliding counter, token bucket and leaky bucket. Define identity key, quota, burst, window, distributed coordination, fail-open/closed behavior and client response. A limit without a clear resource/cost model can block legitimate users or fail to protect the service.

## Algorithms and scope

Fixed windows are simple but allow boundary bursts. Sliding logs are accurate but memory-heavy; counters approximate with lower state. Token buckets permit bounded bursts at a refill rate. Leaky buckets smooth output. Limits can be per user, tenant, IP, route or API key; account for NAT and spoofable headers. Distributed limits require atomic shared state or explicit per-node budget allocation, and add network latency/failure modes.

## Failure and client contract

Return 429 with a stable problem response and `Retry-After` when known. Use bounded clock assumptions, atomic increments and expiration. Define fail-open versus fail-closed from abuse/cost risk; protect the limiter itself. Coordinate rate limits with concurrency limits, queue depth and downstream budgets. Observe allowed/rejected rates, limiter errors, hot keys, state latency and distribution. The local token-bucket fixture is single-process with injected clock and does not provide cluster-wide atomicity. References: [RFC 6585 429](https://www.rfc-editor.org/rfc/rfc6585), [AWS rate limiting](https://docs.aws.amazon.com/wellarchitected/latest/framework/rel_mitigate_interaction_failure_limit_requests.html).
