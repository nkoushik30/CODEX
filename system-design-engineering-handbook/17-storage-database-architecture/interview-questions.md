# Storage and Database Architecture interview questions and answers

1. **Question:** What is relational database?
   **Answer:** Structured tables with relations and transaction/query capabilities.

2. **Question:** What is key-value store?
   **Answer:** Store keyed values optimized for known lookup patterns.

3. **Question:** What is document database?
   **Answer:** Store semi-structured documents with flexible schema/query.

4. **Question:** What is partitioning?
   **Answer:** Split dataset/work across storage units using a key or range.

5. **Question:** What is sharding?
   **Answer:** Horizontal partitioning across nodes.

6. **Question:** What is hot key?
   **Answer:** Key receiving disproportionate request/load.

7. **Question:** What is replication lag?
   **Answer:** Delay between source and replica state.

8. **Question:** What is read-after-write consistency?
   **Answer:** Client observes its successful write on subsequent read.

9. **Question:** What is isolation level?
   **Answer:** Guarantees about concurrent transaction visibility/anomalies.

10. **Question:** What is index selectivity?
   **Answer:** How much an index filters rows relative to total.

11. **Question:** Why index every column?
   **Answer:** Indexes add write/storage cost and may not improve queries.

12. **Question:** What is expand-contract migration?
   **Answer:** Compatible additive schema change, migration, then removal after consumers move.

13. **Question:** What is online index build?
   **Answer:** Create index while reducing blocking of concurrent workload, engine-dependent.

14. **Question:** What is point-in-time recovery?
   **Answer:** Restore database to a selected timestamp using backups/logs.

15. **Question:** Why test restore?
   **Answer:** Backup presence does not prove successful application recovery.

16. **Question:** What is cache stampede?
   **Answer:** Many requests trigger same cache-miss computation/load.

17. **Question:** What is cache invalidation?
   **Answer:** Ensuring cached state reflects source changes under policy.

18. **Question:** What is a transaction?
   **Answer:** Atomic set of database operations under consistency/durability guarantees.

19. **Question:** What is multi-region conflict?
   **Answer:** Concurrent writes diverge across replicated locations and require resolution.

20. **Question:** What is soft delete?
   **Answer:** Mark record deleted while retaining data for a period.

21. **Question:** What is data retention?
   **Answer:** Time and policy governing how long data remains stored.

22. **Question:** Why classify data?
   **Answer:** Apply appropriate access, encryption and retention controls.

23. **Question:** What is connection pool?
   **Answer:** Reuse bounded DB connections to reduce setup and protect service.

24. **Question:** What is query plan?
   **Answer:** Optimizer strategy for executing query.

25. **Question:** When choose NoSQL?
   **Answer:** When access pattern/scale/availability benefits justify its consistency/query trade-offs.
