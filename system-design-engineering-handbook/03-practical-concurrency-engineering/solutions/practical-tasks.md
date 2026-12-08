# Practical concurrency engineering answers

1. Estimate wait budget from end-to-end deadline, backlog/service rate and variance; keep bounded headroom.
2. Return fast overload status/degraded path and retry guidance only when safe; enforce per-caller limit.
3. Shared deadline, capped exponential ceiling, randomized delay, attempt cap and server guidance.
4. Each layer retries its own attempts, multiplying downstream calls (e.g. 3×3×3=27).
5. Durable unique key maps to payload fingerprint and stored result; define expiry longer than retry/replay horizon.
6. Separate permits/queues and quotas; fair scheduling or tenant tokens prevent monopolization.
7. Hedging duplicates concurrent load but may reduce tail when independent replica latency; restrict to safe idempotent reads and cancel losers.
8. Treat timeout as unknown; query operation status or replay with same durable key.
9. Assign operator, reason metadata, alert SLA, quarantine, repair and audited idempotent replay.
10. Crash/fault at both boundaries; verify committed state and response/key recovery.
11. Backlog age, drain rate, retry/reject/DLQ rates, duplicate suppressions and reconciliation age.
12. Inject slowdown under target quotas; track p99, errors, queue, resource saturation and recovery.
