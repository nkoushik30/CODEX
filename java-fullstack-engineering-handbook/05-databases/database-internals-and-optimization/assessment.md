# Database internals assessment

1. Describe B-tree traversal.
2. Define selectivity.
3. Why can a sequential scan be efficient?
4. What does WAL enable?
5. What is MVCC?
6. How can long snapshots affect cleanup?
7. What is a deadlock cycle?
8. How should deadlock retry scope work?
9. What does EXPLAIN show?
10. Contrast estimated and actual rows.
11. What is a buffer cache?
12. Why can bigger connection pools reduce performance?
13. What is index write amplification?
14. How do parameter values affect plan choice?
15. What does a conditional update protect?
16. Why avoid remote RPC in a DB transaction?
17. What can data partitioning complicate?
18. Define query spill.
19. What does a long transaction retain?
20. How compare plan quality?
21. Why test representative bind parameters?
22. What should index evaluation measure besides reads?
23. How safely retry a transaction with external payment?
24. What does the SQLite lab validate?
25. What engine behavior remains untested?
26. Why are replica reads not a cure for every slow query?
27. What monitoring reveals lock contention?
28. How size DB pool?
29. What rollback criterion should a tuning change have?
30. What evidence is required to validate this design?

## Completion check
Run SQLite tests and design a target-engine plan/load test with WAL, lock, pool and recovery observation.
