# Java concurrency for system design interview bank

| # | Question | Answer | Common mistake | Follow-up |
|---:|---|---|---|---|
| 1 | What does a semaphore bound? | Concurrent holders/inflight operations. | Assuming queue bound too. | Queue policy? |
| 2 | Why wrap permit as AutoCloseable? | Scope-bound release on all exits. | Manual release in one branch. | Double-close? |
| 3 | What does a thread pool bound? | Worker threads, not necessarily queue or downstream calls. | Unbounded queue. | Executor type? |
| 4 | What is CompletableFuture? | Completion-stage abstraction for async result composition. | Assuming all methods async. | Explicit executor? |
| 5 | What executor do default async methods use? | Common pool unless explicit executor supplied. | Assuming request pool. | Blocking risk? |
| 6 | Why propagate deadlines? | Bound end-to-end work across dependency calls. | Per-hop timeout reset. | Remaining budget? |
| 7 | What does cancel(true) guarantee? | Requests interrupt/cancellation; cooperative task may stop. | Remote rollback. | Reconcile? |
| 8 | What is virtual thread benefit? | Cheap blocking task representation/management. | More CPU/DB capacity. | Admission? |
| 9 | How limit DB work with many virtual threads? | Semaphore/pool and bounded queue around DB access. | Pool by thread count alone. | Reject? |
| 10 | What is executor starvation? | Tasks occupy workers while waiting for tasks needing same workers. | Increase queue only. | Async composition? |
| 11 | Why avoid blocking join? | Can stall event loop or constrained executor thread. | Ignoring thread role. | Stage handler? |
| 12 | What is backpressure? | Restrict new work to match capacity. | Letting in-flight grow. | Metrics? |
| 13 | How propagate tracing context? | Explicit/managed context carrier across task boundaries. | ThreadLocal assumptions with async. | Security? |
| 14 | What is a permit leak? | Capacity token not released on all paths. | Diagnosing only lower service. | Test? |
| 15 | What does semaphore fairness trade? | Ordering fairness can cost throughput; nonfair may starve. | Assuming strict arrival order. | Workload? |
| 16 | Why separate CPU and blocking work? | They need different parallelism/resource bounds. | One pool for all. | CPU size? |
| 17 | What should shutdown do first? | Stop intake before bounded drain. | Immediate hard exit. | Async durability? |
| 18 | What makes async acceptance durable? | Persist work before confirming acceptance. | In-memory queue only. | Recovery? |
| 19 | What remains after caller timeout? | Remote operation may still execute/commit. | Assuming cancellation. | Idempotency? |
| 20 | What should queue metrics include? | Depth, age, wait, rejections and utilization. | Depth alone. | Cardinality? |
| 21 | Why cap fan-out? | Protect downstream and control latency. | Parallelize every call. | Deadline? |
| 22 | What is bulkheading? | Isolating capacity/failure domains. | One shared global pool. | Tradeoff? |
| 23 | How handle exceptional completion? | Observe and map/recover with explicit stage handling. | Dropping failed futures. | Retry? |
| 24 | What does local semaphore test validate? | One-process permit cap/release behavior. | Distributed rate limit. | Multi-instance? |
| 25 | How enforce cluster-wide concurrency? | Shared quota/lease or downstream-enforced limit with failure semantics. | JVM-local semaphore. | Partition? |
