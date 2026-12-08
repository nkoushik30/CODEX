# Database Scaling assessment answer key

1. **Expected answer:** After measured bottlenecks exceed viable query/schema/vertical/read-scaling improvements and workload can partition.
2. **Expected answer:** A shard disproportionately loaded by skewed key/tenant distribution.
3. **Expected answer:** Hash spreads keys but destroys natural ordering/locality for range scans.
4. **Expected answer:** Freshness and read-your-write behavior when reads route away from primary.
5. **Expected answer:** Routing, dual writes, partial copies and concurrent mutations can create missing/duplicate/inconsistent data.
6. **Expected answer:** After measured bottlenecks exceed viable query/schema/vertical/read-scaling improvements and workload can partition.
7. **Expected answer:** A shard disproportionately loaded by skewed key/tenant distribution.
8. **Expected answer:** Hash spreads keys but destroys natural ordering/locality for range scans.
9. **Expected answer:** Freshness and read-your-write behavior when reads route away from primary.
10. **Expected answer:** Routing, dual writes, partial copies and concurrent mutations can create missing/duplicate/inconsistent data.
11. **Expected answer:** After measured bottlenecks exceed viable query/schema/vertical/read-scaling improvements and workload can partition.
12. **Expected answer:** A shard disproportionately loaded by skewed key/tenant distribution.
13. **Expected answer:** Hash spreads keys but destroys natural ordering/locality for range scans.
14. **Expected answer:** Freshness and read-your-write behavior when reads route away from primary.
15. **Expected answer:** Routing, dual writes, partial copies and concurrent mutations can create missing/duplicate/inconsistent data.
16. **Expected answer:** After measured bottlenecks exceed viable query/schema/vertical/read-scaling improvements and workload can partition.
17. **Expected answer:** A shard disproportionately loaded by skewed key/tenant distribution.
18. **Expected answer:** Hash spreads keys but destroys natural ordering/locality for range scans.
19. **Expected answer:** Freshness and read-your-write behavior when reads route away from primary.
20. **Expected answer:** Routing, dual writes, partial copies and concurrent mutations can create missing/duplicate/inconsistent data.
21. **Expected answer:** After measured bottlenecks exceed viable query/schema/vertical/read-scaling improvements and workload can partition.
22. **Expected answer:** A shard disproportionately loaded by skewed key/tenant distribution.
23. **Expected answer:** Hash spreads keys but destroys natural ordering/locality for range scans.
24. **Expected answer:** Freshness and read-your-write behavior when reads route away from primary.
25. **Expected answer:** Routing, dual writes, partial copies and concurrent mutations can create missing/duplicate/inconsistent data.
26. **Expected answer:** Use query plans, CPU/IO, lock waits, connections, storage and workload evidence before choosing a scaling step.
27. **Expected answer:** Route stale-tolerant reads only; protect read-your-write and monitor replication lag.
28. **Expected answer:** Balance tenant size/traffic and co-locate common transactions; plan hot tenant isolation and query routing.
29. **Expected answer:** Range helps ordered access but can hotspot; hash spreads writes but weakens range locality.
30. **Expected answer:** Version routing map, copy/dual-write or controlled migration, reconcile counts and cut over with rollback path.
