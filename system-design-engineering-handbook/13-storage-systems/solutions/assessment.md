# Storage Systems assessment answer key

1. **Expected answer:** Raw addressable blocks attached to compute and formatted by host/software.
2. **Expected answer:** Hierarchical file/directory interface with metadata and filesystem semantics.
3. **Expected answer:** Keyed object API with metadata and whole-object operations.
4. **Expected answer:** Rename, partial update and directory semantics differ.
5. **Expected answer:** Maintaining copies across nodes/failure domains.
6. **Expected answer:** Redundancy split into data/parity fragments to tolerate failures.
7. **Expected answer:** No, logical corruption/deletion may replicate.
8. **Expected answer:** Probability stored data remains intact over time.
9. **Expected answer:** Probability service can respond when requested.
10. **Expected answer:** Input/output operations per second.
11. **Expected answer:** Physical writes exceed logical writes due to storage mechanics.
12. **Expected answer:** Rewriting/merging storage segments to reclaim/update data.
13. **Expected answer:** Log-structured merge tree optimized for writes with multi-level sorted runs.
14. **Expected answer:** Balanced ordered index structure supporting lookup/range updates.
15. **Expected answer:** Different cost/latency storage class based on access frequency.
16. **Expected answer:** Target service recovery duration.
17. **Expected answer:** Target data-loss interval.
18. **Expected answer:** Backup snapshot presence does not verify usable recovery time/data.
19. **Expected answer:** Outstanding operations waiting/being serviced.
20. **Expected answer:** Tail response behavior is hidden by averages.
21. **Expected answer:** Reserved space/performance for growth, failure and maintenance.
22. **Expected answer:** Policy transition/expiration based on age or conditions.
23. **Expected answer:** Retention control preventing deletion for specified compliance reason.
24. **Expected answer:** Define key recovery, separation of duties and tested restoration.
25. **Expected answer:** Rebuild consumes network/IO and may affect workload availability.
26. **Expected answer:** Object for immutable/keyed blobs and lifecycle; file for required hierarchy/shared filesystem semantics.
27. **Expected answer:** Include replicas/erasure, indexes, metadata, snapshots, headroom and retention.
28. **Expected answer:** State failure domains, ack behavior, replication/erasure and restore path.
29. **Expected answer:** Include compaction, replication and indexing in throughput/capacity budget.
30. **Expected answer:** Define access distribution, restore delay, lifecycle and retrieval cost.
