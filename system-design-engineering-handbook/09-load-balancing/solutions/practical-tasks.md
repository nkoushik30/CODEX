# Load Balancing practical task solutions

1. **Expected approach:** Choose based on protocol-aware routing needs, TLS termination, connection scale and added complexity.
2. **Expected approach:** Use bounded lightweight checks that represent ability to serve; avoid dependency flapping loops.
3. **Expected approach:** Stop new assignments, allow bounded in-flight completion and force-close at deadline.
4. **Expected approach:** Compare weighted/least-active options with protocol multiplexing and measure per-backend queues.
5. **Expected approach:** Use one retry budget, exponential jitter and idempotency for non-safe methods; respect end-to-end deadline.
6. **Expected approach:** Only trust headers from known proxies and strip incoming client-supplied forwarding headers.
7. **Expected approach:** Remove unhealthy capacity, shed/queue within limits and alert on degraded redundancy.
8. **Expected approach:** Prefer shared/stateless session design; if affinity required, define failover and rebalance behavior.
9. **Expected approach:** Track per-backend request/connection/latency/error and queue metrics, not only aggregate health.
10. **Expected approach:** Inject latency/failure, verify timeouts, outlier ejection and no cascading retry storm.
11. **Expected approach:** Set caps from backend capacity and latency budget; reject/ shed early under overload.
12. **Expected approach:** It models backend choice only; no network, health probe, connection draining or concurrent traffic behavior.
