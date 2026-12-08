# Advanced Java: contracts, collections, I/O and coordination

Catch errors where you can recover or translate them into a stable boundary contract. Checked exceptions express some failure paths in method signatures. Unchecked exceptions include programming errors and deliberate domain failures. Preserve error causes and use try-with-resources for closeable handles. In a list, indexed access differs between an array-backed and linked implementation. Hash maps require stable equality and hash semantics. Tree maps need an ordering consistent with intended key equality. Use generics to encode correct element types and remember invariance: `List<Integer>` is not `List<Number>`. Extends wildcards are useful for reading producers and super wildcards for writing consumers.

Streams are lazy pipelines until terminal operations. Prefer pure operations and assess when collecting creates memory pressure. Parallel streams can interfere with shared state or common pool work. Multithreaded code needs a happens-before relation where visibility matters and atomic transitions for invariants. A concurrent map does not make a broad workflow atomic without a boundary. Use bounded queues, deadlines and cancellation with executors. For file I/O, read large inputs incrementally, specify character encoding and close the resource even after an invalid record. JFR and heap/GC evidence can diagnose hotspots. CPU optimization should follow a measured workload.

## Interview and revision

Predict which code can throw before a stream terminal method and which code executes during traversal. Explain why `parallel()` can make a blocking operation slower.

## Practice

Complete the [guided and independent exercises](PRACTICE.md), then compare with the [worked solution](SOLUTIONS.md).

## References

Supporting source locations accessed on 2026-12-08. Reference versions support the cited mechanism areas and do not constitute a verified compatibility matrix for later integration exercises.

- [OpenJDK ArrayList API and implementation](https://raw.githubusercontent.com/openjdk/jdk21u/master/src/java.base/share/classes/java/util/ArrayList.java)
- [OpenJDK ConcurrentHashMap concurrency contract](https://raw.githubusercontent.com/openjdk/jdk21u/master/src/java.base/share/classes/java/util/concurrent/ConcurrentHashMap.java)

Start with [exception handling](exception-handling/README.md) and its executable failure-boundary fixture.
