# Java concurrency assessment

1. What does a Semaphore limit?
2. Why use AutoCloseable permits?
3. Does fixed thread-pool size bound submitted queue?
4. How does CompletableFuture composition help?
5. Why provide explicit executors?
6. What is deadline propagation?
7. What can future cancellation not guarantee?
8. What do virtual threads improve?
9. What resource limits still apply?
10. How bound concurrent database calls?
11. What causes executor starvation deadlock?
12. Why avoid blocking join on limited workers?
13. How enforce permit release after exceptions?
14. What is the role of backpressure?
15. Which queue metrics expose latency buildup?
16. How should context propagate across async work?
17. Why separate CPU and blocking pools?
18. What is bulkheading?
19. What is the correct shutdown order?
20. When is async work acceptance durable?
21. What remains after a client timeout?
22. How retry remote side effects safely?
23. What does semaphore fairness affect?
24. How enforce concurrency across multiple JVMs?
25. What does the local gate validate?
26. What is excluded from the local gate?
27. Why define rejection behavior before saturation?
28. How test cancellation races?
29. What deployment evidence is needed for capacity claims?
30. What evidence is required to validate this design?

## Completion check
Run Java 21 checks and design a multi-instance downstream saturation test with timeout, cancellation and retry observation.
