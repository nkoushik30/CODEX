# Processes, threads and concurrency

A process owns a virtual address space and operating system resources. Threads within it share memory and file descriptors and have independent execution stacks. Scheduling and synchronization costs appear when many runnable tasks compete for cores. CPU-bound throughput is constrained by effective CPU, while blocking I/O can leave cores idle even when every worker is occupied. Java virtual threads reduce the footprint of many blocking tasks, but they do not increase database connections or CPU. Limit outstanding operations at the constrained boundary.

A race is a correctness issue when outcomes depend on an uncontrolled execution order. A volatile publication can provide visibility and ordering guarantees without making a compound read-modify-write atomic. A monitor or `Lock` can protect an invariant spanning fields. Atomics can coordinate individual operations and lock-free designs need careful reasoning about progress and composition. Use bounded worker pools where appropriate, propagate cancellation, release locks in `finally`, and keep long remote calls outside protected regions. Deadlock requires a dependency cycle among held resources. Consistent lock ordering or eliminating nested lock ownership can remove one cause.

## Interview and revision

Explain why a map's `compute` atomicity for one key cannot commit a business change across stock and another key in a separate map. Identify the common synchronization or storage boundary.

## Practice

Complete the [guided and independent exercises](PRACTICE.md), then compare with the [worked solution](SOLUTIONS.md).

## References

Supporting source locations accessed on 2026-12-08. Reference versions support the cited mechanism areas and do not constitute a verified compatibility matrix for later integration exercises.

- [OpenJDK ConcurrentHashMap concurrency contract](https://raw.githubusercontent.com/openjdk/jdk21u/master/src/java.base/share/classes/java/util/concurrent/ConcurrentHashMap.java)
