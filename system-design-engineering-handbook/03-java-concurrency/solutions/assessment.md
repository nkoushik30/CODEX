# Java concurrency assessment key

1. Concurrent acquisitions/inflight critical section.
2. Scope ensures release through exceptions/returns and reduces leaks.
3. No; queue may be unbounded depending on executor.
4. Express dependent async stages without blocking worker threads.
5. Control capacity, isolation and blocking behavior.
6. Carry remaining end-to-end time through each hop.
7. Remote work may already be running/committed.
8. Efficient handling of many blocking tasks.
9. CPU, memory, DB connections, file descriptors, service quotas.
10. Semaphore/connection pool independent of thread count.
11. All workers block waiting for child work queued to same full pool.
12. It can occupy capacity needed for dependent stage and stall progress.
13. `try` with AutoCloseable permit.
14. Control intake to available processing capacity.
15. Queue age, depth, wait, in-flight, reject and service time.
16. Explicit or supported context propagation; avoid ThreadLocal assumptions.
17. Resource profiles and appropriate capacity differ.
18. Isolate resources/failures so one workload does not exhaust all capacity.
19. Stop intake, bounded drain, cancel, close.
20. Only after durable work item/outbox has committed.
21. Operation could still complete remotely; outcome may be ambiguous.
22. Idempotency key, dedupe contract, bounded retry and status reconciliation.
23. Ordering/starvation and throughput behavior.
24. Shared enforcement or downstream quota service with partition/failure policy.
25. Local admission cap, permit release and invalid configuration.
26. Cluster-wide enforcement, executor lifecycle, real database and network behavior.
27. Prevent unbounded work/latency and specify caller outcome.
28. Coordinate cancellation and completion using latches/barriers; assert idempotent outcome under races.
29. Representative instance count, CPU/memory limits, dependency quotas, throughput and tail metrics.
30. Unit evidence plus multi-instance load/fault tests; a local semaphore does not establish cluster-wide capacity.
