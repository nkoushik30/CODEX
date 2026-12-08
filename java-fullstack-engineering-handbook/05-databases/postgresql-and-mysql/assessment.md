# PostgreSQL and MySQL assessment

1. Why does SQL overlap not guarantee portability?
2. What engine versions must a contract name?
3. What is MVCC?
4. How can isolation behavior differ?
5. What is a serialization failure?
6. How should whole-transaction retry behave?
7. What is a PostgreSQL partial index?
8. What MySQL pattern may represent a partial predicate index?
9. Why validate query plans on each engine?
10. What can long-lived snapshots delay?
11. Why set session time zone?
12. What is collation's impact on unique text?
13. Why use JDBC pool limits/timeouts?
14. How test a unique-key race?
15. Why can online index build still affect service?
16. Why are replicas not backups?
17. Define RPO and RTO.
18. How test restore?
19. What ambiguity follows connection loss after commit?
20. How design safe payment retry?
21. What does failover do to pooled connections?
22. How stage a breaking schema change?
23. What target-engine tests belong in CI?
24. What does SQLite fixture evidence say about PG/MySQL?
25. What do provided SQL scripts establish?
26. How test JSON portability?
27. What is a gap lock?
28. How preserve read-your-writes during replica lag?
29. What evidence is needed for production readiness?
30. What evidence is required to validate this design?

## Completion check
Execute the scripts and shared behavior tests on pinned PostgreSQL and MySQL instances; record isolation, plan, restore and failover evidence.
