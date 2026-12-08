# Operating systems assessment

1. Distinguish process and thread.
2. Define context switch.
3. Explain virtual memory.
4. Distinguish virtual reservation and RSS.
5. What is a page fault?
6. Name four resources limited by an OS/container.
7. What is a file descriptor?
8. What does a syscall do?
9. What role do cgroups play?
10. What does a CPU quota constrain?
11. Why can a container OOM while JVM heap is below max?
12. What evidence can confirm OOM kill?
13. What does a container PID 1 need to handle?
14. Why are unbounded worker queues dangerous?
15. What is backpressure?
16. How can fd exhaustion appear in an app?
17. What is ephemeral-port exhaustion?
18. Why does a buffered write not always mean durable commit?
19. What is swapping and its latency risk?
20. What resources contribute to process memory beyond heap?
21. How can CPU throttling affect p99 latency?
22. Why test with production-like resource limits?
23. Define graceful shutdown.
24. Name useful operating-system saturation signals.
25. How bound worker count by memory and CPU?
26. Why separate CPU and blocking workloads?
27. What isolation do containers not automatically provide?
28. What does the local helper validate?
29. Name an important omitted OS behavior.
30. What evidence is required to validate this design?

## Completion check
Run the capacity-helper tests. Design a target-container load test with memory, CPU, descriptor and shutdown measurements.
