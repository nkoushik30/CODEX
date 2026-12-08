# MongoDB assessment

1. What is BSON?
2. Give an embedding use case.
3. Give a reference use case.
4. What bounds embedded data?
5. What operation atomicity is document-scoped?
6. What does a replica set provide?
7. Contrast read and write concern.
8. Do retryable writes guarantee business exactly once?
9. Why does compound index order matter?
10. What is TTL cleanup timing caveat?
11. Why use server-side schema validation?
12. What does shard key control?
13. What causes hot shards?
14. What can `$lookup` do to cardinality?
15. When use multi-document transactions?
16. Why avoid long transactions?
17. How enforce tenant-scoped uniqueness?
18. How handle ambiguous commit after network loss?
19. Why is replica set not backup?
20. What should restore drill measure?
21. What is read-your-writes consistency?
22. How test query plan/index usage?
23. What is document growth risk?
24. What does local validator check?
25. What server properties are untested?
26. Why pin MongoDB version?
27. How test concurrent duplicate insert?
28. How validate `$lookup` tenant filter?
29. What operations evidence supports sharding?
30. What evidence is required to validate this design?

## Completion check
Run local contract tests and repeat schema/query/transaction/failover/restore checks on the intended MongoDB topology.
