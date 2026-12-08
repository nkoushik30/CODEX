# Java concurrency assessment key

1. Concurrency overlaps tasks; parallelism executes simultaneously.
2. Conflicting unsynchronized accesses, with a write involved.
3. Guaranteed visibility/order relation between actions.
4. Mutual exclusion and visibility through the same monitor.
5. A compound read-modify-write.
6. Multiple threads can read same value then overwrite increments.
7. Atomically update only if current value equals expectation.
8. Region that accesses state under a synchronization/ownership rule.
9. Deadlock cyclic wait; starvation lacks fair progress.
10. Manage task execution and lifecycle without manual thread-per-call management.
11. Completion result or wrapped task failure; it can block.
12. Prevent resource exhaustion and unbounded queue delay.
13. Control intake based on downstream capacity.
14. A cancellation request and interruption signal.
15. Propagate InterruptedException or restore interrupt status when handling.
16. Task may ignore interrupt or be blocked in non-interruptible operation.
17. Acquire locks in a stable global order.
18. Keep mutable data owned by one thread.
19. Per-operation safety does not make arbitrary multi-operation invariant atomic.
20. Makes many blocking tasks cheaper to represent and manage.
21. CPU, memory, file handles and downstream quotas.
22. Sleep provides no happens-before guarantee and schedules vary.
23. CountDownLatch, CyclicBarrier, Phaser or semaphore, used deliberately.
24. JDK, hardware, worker count, workload, throughput, latency distribution, warmup/forks and allocation.
25. Retain and inspect Future/completion result or uncaught failure handler.
26. Avoid circular wait.
27. Whether overload rejects, blocks, runs caller task or sheds work.
28. 1,000 increments via bounded executor, final count, empty work and invalid input.
29. One local schedule run does not prove all interleavings or performance.
30. Passing tests plus stress/system validation under realistic contention and load; benchmark claims require repeatable JMH evidence. The fixture is not a proof.
