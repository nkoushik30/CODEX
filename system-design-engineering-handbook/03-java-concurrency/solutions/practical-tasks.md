# Java concurrency practical answers

1. Acquire permit, wrap in AutoCloseable token and release once in close; use lexical scope.
2. Reject early, queue boundedly or serve degraded response according to deadline/SLO.
3. Supply explicit executor and bounded queue/rejection policy; handle every exceptional stage.
4. Carry absolute deadline or remaining duration and subtract elapsed time before downstream call.
5. Handle exceptions in completion stage and avoid `join()` on event-loop/limited worker.
6. Interrupt/cancel local task cooperatively; remote server may already have committed, so reconcile via idempotency.
7. Run representative I/O workloads and compare memory/latency while retaining DB/CPU caps.
8. Semaphore protects dependency capacity even when virtual-thread count is high.
9. Throw inside permit scope and assert next acquisition succeeds.
10. Emit gauges/histograms/counters with bounded-cardinality dependency labels.
11. Use immutable context propagation or supported context carrier; don't use it as authorization.
12. Stop admission, boundedly drain, cancel remaining, close dependencies and report unfinished work.
