# Design Data Models interview questions and answers

1. **Question:** What is normalization?
   **Answer:** Organizing relational data to reduce redundancy/update anomalies.

2. **Question:** What is denormalization?
   **Answer:** Duplicating/combining data for read performance with consistency cost.

3. **Question:** What is primary key?
   **Answer:** Unique identifier for row/entity in a table/model.

4. **Question:** What is composite index?
   **Answer:** Index over multiple ordered fields.

5. **Question:** Why index costs writes?
   **Answer:** Each mutation must maintain index storage/structure.

6. **Question:** What is partition key?
   **Answer:** Attribute determining data distribution across partitions.

7. **Question:** What is hot partition?
   **Answer:** Partition receiving disproportionate traffic/storage.

8. **Question:** What is embedding in document store?
   **Answer:** Storing related fields/documents together in one aggregate.

9. **Question:** When reference document?
   **Answer:** When related entity is large, independently updated/shared or queried separately.

10. **Question:** What is expand/contract?
   **Answer:** Compatible schema transition before removing old representation.

11. **Question:** What is soft delete?
   **Answer:** Marking logical deletion while retaining data per policy.

12. **Question:** What is authoritative writer?
   **Answer:** Owner responsible for canonical state updates.

13. **Question:** What is read model?
   **Answer:** Query-optimized projection derived from authoritative data/events.

14. **Question:** What is reconciliation?
   **Answer:** Comparing/reparing divergent copies or migration results.

15. **Question:** What is tenant isolation?
   **Answer:** Preventing cross-customer data access and interference.

16. **Question:** What is referential integrity?
   **Answer:** Rules ensuring relationships reference valid records.

17. **Question:** What is TTL?
   **Answer:** Automatic expiration after configured duration.

18. **Question:** Why model access patterns?
   **Answer:** Physical design and indexes depend on query shape.

19. **Question:** What is uniqueness constraint?
   **Answer:** Store-enforced rule preventing duplicate key/value scope.

20. **Question:** What is idempotency table?
   **Answer:** Durable mapping from request key to operation result.

21. **Question:** What is lifecycle policy?
   **Answer:** Rules for creation, retention, update, deletion and archival.

22. **Question:** What is audit trail?
   **Answer:** Recorded history of changes/actors for traceability.

23. **Question:** Why composite key order?
   **Answer:** Determines usable prefix/range query patterns.

24. **Question:** What is schema evolution?
   **Answer:** Controlled changes to stored representation and consumers.

25. **Question:** What does model lab not prove?
   **Answer:** Production database performance or concurrency correctness.
