# Database Internals assessment answer key

1. **Expected answer:** A log of changes persisted before corresponding data pages, used for crash recovery/durability.
2. **Expected answer:** A versioning approach that can let readers see snapshots while writes create newer row versions.
3. **Expected answer:** They may retain old snapshots/versions and hold locks/resources, increasing bloat/contention.
4. **Expected answer:** The optimizer’s planned access/operation strategy; actual execution stats are needed to compare estimates.
5. **Expected answer:** They replicate many logical errors/deletions and do not provide independent restore history.
6. **Expected answer:** A log of changes persisted before corresponding data pages, used for crash recovery/durability.
7. **Expected answer:** A versioning approach that can let readers see snapshots while writes create newer row versions.
8. **Expected answer:** They may retain old snapshots/versions and hold locks/resources, increasing bloat/contention.
9. **Expected answer:** The optimizer’s planned access/operation strategy; actual execution stats are needed to compare estimates.
10. **Expected answer:** They replicate many logical errors/deletions and do not provide independent restore history.
11. **Expected answer:** A log of changes persisted before corresponding data pages, used for crash recovery/durability.
12. **Expected answer:** A versioning approach that can let readers see snapshots while writes create newer row versions.
13. **Expected answer:** They may retain old snapshots/versions and hold locks/resources, increasing bloat/contention.
14. **Expected answer:** The optimizer’s planned access/operation strategy; actual execution stats are needed to compare estimates.
15. **Expected answer:** They replicate many logical errors/deletions and do not provide independent restore history.
16. **Expected answer:** A log of changes persisted before corresponding data pages, used for crash recovery/durability.
17. **Expected answer:** A versioning approach that can let readers see snapshots while writes create newer row versions.
18. **Expected answer:** They may retain old snapshots/versions and hold locks/resources, increasing bloat/contention.
19. **Expected answer:** The optimizer’s planned access/operation strategy; actual execution stats are needed to compare estimates.
20. **Expected answer:** They replicate many logical errors/deletions and do not provide independent restore history.
21. **Expected answer:** A log of changes persisted before corresponding data pages, used for crash recovery/durability.
22. **Expected answer:** A versioning approach that can let readers see snapshots while writes create newer row versions.
23. **Expected answer:** They may retain old snapshots/versions and hold locks/resources, increasing bloat/contention.
24. **Expected answer:** The optimizer’s planned access/operation strategy; actual execution stats are needed to compare estimates.
25. **Expected answer:** They replicate many logical errors/deletions and do not provide independent restore history.
26. **Expected answer:** Check access path, estimates versus rows, buffers/reads and whether predicate/index matches workload.
27. **Expected answer:** Measure read benefit against write/storage cost; test selective and skewed parameters.
28. **Expected answer:** Describe log-before-data durability path and test recovery behavior on the chosen engine.
29. **Expected answer:** Find transaction age/locks/snapshot retention, bound transaction lifetime and monitor cleanup backlog.
30. **Expected answer:** Construct wait-for cycle, identify lock order and change transaction ordering/retry policy safely.
