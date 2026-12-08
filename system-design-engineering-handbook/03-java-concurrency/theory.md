# Java concurrency for system design

Java concurrency patterns matter at the service boundary: they determine admission, memory visibility, cancellation and resource release. A local thread-safe collection is not a distributed coordination mechanism. This chapter focuses on executor sizing, semaphores, atomic state, CompletableFuture composition, Java 21 virtual threads, timeouts, cancellation and resource ownership in services. The gate fixture bounds concurrent work within one JVM and uses AutoCloseable permits to limit leaks.

## Bound work and resource ownership

Use bounded executors or semaphores to cap in-flight work according to CPU and dependency limits. A semaphore permit must be released on every completion and failure path; try-with-resources can encode ownership. Define queue capacity, rejection behavior, fairness, timeout and cancellation. A thread pool size does not itself bound all queued tasks. Separate CPU-bound work from blocking dependencies and avoid unbounded fan-out.

## Composition, deadlines and cancellation

CompletableFuture supports asynchronous composition, but default async methods use a shared executor unless one is supplied. Propagate deadlines, handle exceptional completion and avoid blocking joins on event-loop or constrained executor threads. Cancellation is cooperative and may not cancel already-issued remote work. Use idempotency and reconciliation when result is ambiguous. Virtual threads simplify blocking code but still need explicit downstream concurrency limits and lifecycle cleanup.

## Visibility, state and observability

Use immutable request context or safely published state. Atomic variables handle isolated state transitions; locks protect compound invariants. ConcurrentHashMap offers thread-safe methods, but multi-step workflows need atomic compute or coordination. Track inflight count, queue delay, rejection, cancellation, timeout, pool utilization and dependency saturation. Thread dumps and JFR help diagnose stuck tasks, blocked monitors and pinning, but correlate them with request traces.

The fixture uses a semaphore-backed AutoCloseable permit. It validates per-process admission and double-close protection. It does not test async executor behavior, cancellation races, container CPU quotas, distributed limits or production throughput. [Semaphore API](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/concurrent/Semaphore.html), [CompletableFuture API](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/concurrent/CompletableFuture.html), [Virtual threads JEP 444](https://openjdk.org/jeps/444).
