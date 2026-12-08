# Practical concurrency engineering assessment key

1. Memory, latency and downstream capacity.
2. Bound/decide whether work enters system.
3. Shows waiting latency and deadline violation.
4. min(cap, base×2^attempt) with bounded numeric handling.
5. De-synchronizes clients' retries.
6. Common attempt/time budget across call layers.
7. Up to 27 attempts.
8. Under idempotency/dedup or reliable status-reconciliation contract.
9. Beyond maximum supported retry, redelivery and manual replay horizon; account for durable business uniqueness.
10. Capacity isolation per dependency/tenant/work class.
11. Reject/degrade selected work to protect healthy core service.
12. Safe idempotent work when spare capacity exists and slow tail is independent.
13. Adds concurrent load to saturated dependency.
14. Treat outcome as unknown, query/reconcile or replay same durable idempotency key.
15. Owner, alert, reason metadata, repair and audited redrive process.
16. After diagnosis/fix, preserve identity and audit; verify safe idempotent replay.
17. Commit state may exist despite lost response; failure windows differ.
18. Backlog divided by net service capacity after arrivals, under stable estimates.
19. Per-tenant quotas/fair scheduling within global budget.
20. Server suggested wait for next attempt.
21. Work after caller deadline wastes capacity and can amplify load.
22. Age, depth, attempts, rejects, timeouts, saturation, drain rate and errors.
23. Persist operation before returning accepted status/ID; expose progress and terminal outcome.
24. Prevent multiplicative retries and coordinate one overall deadline/budget.
25. Deterministic capped exponential delay scaled by a supplied jitter fraction.
26. Network failures, service overload, distributed budgets, randomness and actual operation side effects.
27. Delay replay beyond expiry, test duplicate request and verify business-level unique constraint/reconciliation.
28. Compare tail improvement against extra requests, capacity and cancellation impact under load.
29. Formula growth, cap, jitter scaling and invalid parameters.
30. Unit checks plus outage/slow-dependency load and crash tests covering retries, queue, dedupe and recovery. Arithmetic alone is not resilience validation.
