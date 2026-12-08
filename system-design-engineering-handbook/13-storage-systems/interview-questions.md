# Storage Systems interview questions and answers

1. **Question:** What is block storage?
   **Answer:** Raw addressable blocks attached to compute and formatted by host/software.

2. **Question:** What is file storage?
   **Answer:** Hierarchical file/directory interface with metadata and filesystem semantics.

3. **Question:** What is object storage?
   **Answer:** Keyed object API with metadata and whole-object operations.

4. **Question:** Why object store not POSIX?
   **Answer:** Rename, partial update and directory semantics differ.

5. **Question:** What is replication?
   **Answer:** Maintaining copies across nodes/failure domains.

6. **Question:** What is erasure coding?
   **Answer:** Redundancy split into data/parity fragments to tolerate failures.

7. **Question:** Is replication a backup?
   **Answer:** No, logical corruption/deletion may replicate.

8. **Question:** What is durability?
   **Answer:** Probability stored data remains intact over time.

9. **Question:** What is availability?
   **Answer:** Probability service can respond when requested.

10. **Question:** What is IOPS?
   **Answer:** Input/output operations per second.

11. **Question:** What is write amplification?
   **Answer:** Physical writes exceed logical writes due to storage mechanics.

12. **Question:** What is compaction?
   **Answer:** Rewriting/merging storage segments to reclaim/update data.

13. **Question:** What is LSM tree?
   **Answer:** Log-structured merge tree optimized for writes with multi-level sorted runs.

14. **Question:** What is B-tree?
   **Answer:** Balanced ordered index structure supporting lookup/range updates.

15. **Question:** What is hot/cold tier?
   **Answer:** Different cost/latency storage class based on access frequency.

16. **Question:** What is RTO?
   **Answer:** Target service recovery duration.

17. **Question:** What is RPO?
   **Answer:** Target data-loss interval.

18. **Question:** Why test restore?
   **Answer:** Backup snapshot presence does not verify usable recovery time/data.

19. **Question:** What is queue depth?
   **Answer:** Outstanding operations waiting/being serviced.

20. **Question:** Why use latency percentiles?
   **Answer:** Tail response behavior is hidden by averages.

21. **Question:** What is capacity headroom?
   **Answer:** Reserved space/performance for growth, failure and maintenance.

22. **Question:** What is object lifecycle?
   **Answer:** Policy transition/expiration based on age or conditions.

23. **Question:** What is legal hold?
   **Answer:** Retention control preventing deletion for specified compliance reason.

24. **Question:** How manage key loss?
   **Answer:** Define key recovery, separation of duties and tested restoration.

25. **Question:** Why include repair bandwidth?
   **Answer:** Rebuild consumes network/IO and may affect workload availability.
