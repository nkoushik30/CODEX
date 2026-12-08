# Java concurrency practical answers

1. Multiple unsynchronized increments race, but a particular run may coincidentally return the expected result; test design should not assume failure every time.
2. AtomicInteger incrementAndGet or synchronized shared monitor establishes atomic update and visibility.
3. Each increment is read-modify-write and can lose another thread's update despite volatile visibility.
4. Start happens-before actions in started thread; task completion is observed by Future.get, which establishes visibility of its result.
5. `get()` throws ExecutionException whose cause is the task failure; preserve and report context.
6. Use bounded ThreadPoolExecutor queue with explicit reject, backpressure or caller-runs policy suited to caller latency.
7. Check interrupt status/throw InterruptedException and clean up; `cancel(true)` requests interruption but does not forcibly stop arbitrary work.
8. Acquire locks in one global order or reduce nested locking; use timed acquisition only with correct recovery semantics.
9. Compare resource footprint and latency under representative blocking concurrency; keep CPU-bound task parallelism near actual capacity.
10. CPU slots, memory, downstream sockets and rate limits remain finite.
11. Coordinate workers with CountDownLatch/CyclicBarrier and repeat seeded operations; assert invariant and bounded completion.
12. Use JMH forks/warmup and vary threads/contention; report throughput, tail latency and allocation on identified JDK/hardware.
