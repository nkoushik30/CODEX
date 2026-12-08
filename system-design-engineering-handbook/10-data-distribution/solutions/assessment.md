# Data Distribution assessment answer key

1. **Expected answer:** Dividing keyspace/data among nodes.
2. **Expected answer:** Maintaining copies of a partition/data across nodes.
3. **Expected answer:** Key order and range locality.
4. **Expected answer:** Hot ranges under skew/monotonic writes.
5. **Expected answer:** Broad distribution of keys, often weak range locality.
6. **Expected answer:** Many keys change owners when node count changes.
7. **Expected answer:** Select node with highest deterministic key-node hash score.
8. **Expected answer:** Multiple ring positions per physical node to smooth consistent-hash balance.
9. **Expected answer:** A shard receiving disproportionate traffic/data.
10. **Expected answer:** Keeps related atomic operations local when possible.
11. **Expected answer:** Versioned deletion marker preventing old data resurrection.
12. **Expected answer:** Coordinates routing and prevents stale writers during movement.
13. **Expected answer:** Check copied contents/counts/checksums/offsets before switching ownership.
14. **Expected answer:** Coordination, latency and failure complexity.
15. **Expected answer:** Bytes, QPS, latency, queues, errors and skew.
16. **Expected answer:** Changing partition ownership/count and moving data.
17. **Expected answer:** Only keys whose new node scores highest move to added node.
18. **Expected answer:** Imbalance or concentration on few partitions.
19. **Expected answer:** Distributes hot key but makes reads/aggregation fanout more complex.
20. **Expected answer:** Replication can copy logical deletion/corruption.
21. **Expected answer:** Deterministic assignment and membership property on 100 keys.
22. **Expected answer:** No.
23. **Expected answer:** Reproducible ownership across process runs/languages when encoded consistently.
24. **Expected answer:** Related records/queries mapped close to same node.
25. **Expected answer:** No; hash distribution and workload skew still vary.
26. **Expected answer:** Match access/transaction locality and measure skew, cardinality and hot-key risk.
27. **Expected answer:** Range preserves locality/order but risks hot ranges; hash spreads load but weakens range scan.
28. **Expected answer:** Expect broad remapping; consider consistent/rendezvous hashing with explicit migration plan.
29. **Expected answer:** Version ownership, copy snapshot, capture concurrent writes, verify and switch routing with rollback.
30. **Expected answer:** Monitor per-key/partition QPS/bytes/latency and split or salt with query tradeoff.
