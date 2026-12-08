# Java concurrency practical tasks

1. Demonstrate a data race with a plain shared counter; avoid relying on one run to reproduce it.
2. Replace the counter with AtomicInteger and with a synchronized critical section.
3. Show why `volatile int count; count++` is not an atomic increment.
4. Write a happens-before chain using start, task completion and Future.get.
5. Submit a callable that fails and observe its exception through Future.get.
6. Bound a task queue and define rejection behavior under overload.
7. Cancel a blocking task and implement cooperative interruption handling.
8. Create a deadlock with inconsistent lock order, then fix the ordering.
9. Compare fixed platform threads and Java 21 virtual threads for blocking tasks.
10. Explain why virtual threads do not raise CPU or DB connection capacity.
11. Stress-test a concurrent invariant with barriers rather than sleeps.
12. Define a JMH plan for contention and throughput without using wall-clock timing in a unit test.
