# Java concurrency practical tasks

1. Implement a semaphore permit with try-with-resources cleanup.
2. Define rejection behavior for a saturated downstream dependency.
3. Compose CompletableFuture calls on an explicit bounded executor.
4. Propagate an overall deadline across two service calls.
5. Handle exceptional completion without blocking a constrained executor.
6. Cancel work and distinguish local cancellation from remote operation cancellation.
7. Compare virtual threads and platform pools under blocking load.
8. Cap DB calls with a semaphore independent of thread count.
9. Test a permit leak when work throws.
10. Measure inflight work, queue time, rejects and dependency latency.
11. Preserve request context across thread/executor boundaries.
12. Define a shutdown protocol for intake, drain, cancel and close.
