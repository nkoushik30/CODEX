# Data Distribution interview questions and answers

1. **Question:** What is partitioning?
   **Answer:** Dividing keyspace/data among nodes.

2. **Question:** What is replication?
   **Answer:** Maintaining copies of a partition/data across nodes.

3. **Question:** What does range partition preserve?
   **Answer:** Key order and range locality.

4. **Question:** What is range partition risk?
   **Answer:** Hot ranges under skew/monotonic writes.

5. **Question:** What does hash partition provide?
   **Answer:** Broad distribution of keys, often weak range locality.

6. **Question:** What is modulo rehash problem?
   **Answer:** Many keys change owners when node count changes.

7. **Question:** What is rendezvous hashing?
   **Answer:** Select node with highest deterministic key-node hash score.

8. **Question:** What are virtual nodes?
   **Answer:** Multiple ring positions per physical node to smooth consistent-hash balance.

9. **Question:** What is a hot partition?
   **Answer:** A shard receiving disproportionate traffic/data.

10. **Question:** Why choose key from transaction boundary?
   **Answer:** Keeps related atomic operations local when possible.

11. **Question:** What is tombstone?
   **Answer:** Versioned deletion marker preventing old data resurrection.

12. **Question:** Why version ownership?
   **Answer:** Coordinates routing and prevents stale writers during movement.

13. **Question:** What is data migration verification?
   **Answer:** Check copied contents/counts/checksums/offsets before switching ownership.

14. **Question:** What does cross-shard transaction cost?
   **Answer:** Coordination, latency and failure complexity.

15. **Question:** What should be monitored per shard?
   **Answer:** Bytes, QPS, latency, queues, errors and skew.

16. **Question:** What is resharding?
   **Answer:** Changing partition ownership/count and moving data.

17. **Question:** How does rendezvous reduce remapping?
   **Answer:** Only keys whose new node scores highest move to added node.

18. **Question:** What can sparse key cardinality cause?
   **Answer:** Imbalance or concentration on few partitions.

19. **Question:** What is a salted key tradeoff?
   **Answer:** Distributes hot key but makes reads/aggregation fanout more complex.

20. **Question:** Why independent backup?
   **Answer:** Replication can copy logical deletion/corruption.

21. **Question:** What does lab verify?
   **Answer:** Deterministic assignment and membership property on 100 keys.

22. **Question:** Does consistent assignment migrate data?
   **Answer:** No.

23. **Question:** Why use stable hash?
   **Answer:** Reproducible ownership across process runs/languages when encoded consistently.

24. **Question:** What is partition locality?
   **Answer:** Related records/queries mapped close to same node.

25. **Question:** Can hash placement guarantee equal load?
   **Answer:** No; hash distribution and workload skew still vary.
