# JVM performance assessment

1. Define throughput and latency.
2. Define p99 and one caveat.
3. Contrast allocation and retention.
4. What does a garbage collector reclaim?
5. Why can process memory exceed heap max?
6. What is JIT compilation?
7. Why does warmup matter?
8. Name two JMH controls.
9. How prevent dead-code elimination in benchmark?
10. What does JFR record?
11. What does a CPU profile reveal?
12. What does an allocation profile reveal?
13. Distinguish heap allocation rate and leak.
14. Why inspect GC logs with latency metrics?
15. What does escape analysis optimize?
16. What is deoptimization?
17. Why can pooling regress performance?
18. What belongs in container memory budget?
19. Why report latency percentiles and sample count?
20. What is coordinated omission?
21. What does a flame graph aggregate?
22. How diagnose blocked threads?
23. Why compare cold and warm requests separately?
24. How conduct a safe tuning experiment?
25. What can a microbenchmark omit?
26. What does nearest-rank indexing choose?
27. What JDK/runtime details affect reproducibility?
28. What does this local fixture validate?
29. Name an untested production claim.
30. What evidence is required to validate this design?

## Completion check
Run the Java fixture and outline an end-to-end JFR/JMH/load measurement protocol with rollback criteria.
