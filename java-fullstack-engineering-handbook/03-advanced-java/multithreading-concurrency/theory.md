# Java multithreading and concurrency

Concurrency allows overlapping work; parallelism executes work simultaneously. Correctness requires reasoning about visibility, atomicity, ordering and ownership, not merely adding threads. This Java 21 chapter covers thread lifecycle, happens-before, synchronized monitors, volatile, atomic variables, executors, futures, concurrent collections, cancellation and virtual threads. The fixture checks a bounded executor workload and atomic accumulation; it is not a benchmark or proof of all schedules.

## Visibility, atomicity and coordination

The Java Memory Model defines when writes in one thread become visible to another. Program order, monitor unlock/lock, volatile write/read, thread start/join and documented concurrent abstractions establish happens-before edges. Without one, a racing read may observe stale state or an allowed reordered outcome. `volatile` provides visibility and ordering for reads/writes of that variable, but does not make compound operations such as `count++` atomic. A synchronized region provides mutual exclusion and visibility for threads using the same monitor; keep its critical section short and define lock ordering to avoid deadlock.

Atomic classes support selected lock-free operations such as compare-and-set and atomic increment. They do not make a group of fields transactional. Concurrent collections provide specific operation and iteration guarantees; compound invariants still need atomic methods or coordination. Prefer immutable messages and thread confinement when possible. Avoid sharing mutable state unless its synchronization contract is clear.

## Tasks, executors and cancellation

Use `ExecutorService` to separate task submission from thread management. `submit` returns a Future that exposes completion, failure and cancellation. Always observe task exceptions and define shutdown/await behavior. Bound queues and concurrency for overload control; unbounded task submission can exhaust memory. Timeouts limit waiting but do not guarantee a cancelled task stopped; tasks must respond to interruption or use deadline-aware APIs. Preserve the interrupt signal when catching `InterruptedException` unless deliberately translating it at a boundary.

Virtual threads in Java 21 make thread-per-task blocking designs cheaper to represent, but do not increase CPU capacity or downstream connection limits. They still need admission control, deadlines, structured resource cleanup and protection from unbounded fan-out. Pinning and native/monitor interactions need JDK-version-aware review. Use platform pools for CPU-bound work sized to capacity and virtual threads for large numbers of mostly blocking tasks after measuring the workload.

## Deadlock, contention and testing

Deadlock requires conditions such as circular wait; prevent it with consistent lock ordering, timeouts or avoiding nested locks. Contention can serialize a supposedly parallel workload. Thread-safe does not mean scalable. Tests can expose races but cannot prove absence from a finite number of schedules. Use deterministic synchronization primitives, stress testing and Java concurrency tooling; avoid `Thread.sleep` as synchronization. Use JMH for throughput and latency, and capture JDK, CPU, workload and contention evidence.

The fixture submits 1,000 increments through a bounded executor to an AtomicInteger and joins task completion. It checks the final count and executor termination. It does not compare performance or exhaustively explore schedules. [JLS threads and locks](https://docs.oracle.com/javase/specs/jls/se21/html/jls-17.html), [Java concurrency package](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/concurrent/package-summary.html), [Virtual threads (JEP 444)](https://openjdk.org/jeps/444).
