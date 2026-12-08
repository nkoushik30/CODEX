# Database Internals interview questions and answers

1. **Question:** Explain: What is WAL?
   **Answer:** A log of changes persisted before corresponding data pages, used for crash recovery/durability.

2. **Question:** Explain: What is MVCC?
   **Answer:** A versioning approach that can let readers see snapshots while writes create newer row versions.

3. **Question:** Explain: Why can long transactions harm cleanup?
   **Answer:** They may retain old snapshots/versions and hold locks/resources, increasing bloat/contention.

4. **Question:** Explain: What does EXPLAIN show?
   **Answer:** The optimizer’s planned access/operation strategy; actual execution stats are needed to compare estimates.

5. **Question:** Explain: Why are replicas not backups?
   **Answer:** They replicate many logical errors/deletions and do not provide independent restore history.

6. **Question:** How would you test: What is WAL?
   **Answer:** A log of changes persisted before corresponding data pages, used for crash recovery/durability.

7. **Question:** How would you test: What is MVCC?
   **Answer:** A versioning approach that can let readers see snapshots while writes create newer row versions.

8. **Question:** How would you test: Why can long transactions harm cleanup?
   **Answer:** They may retain old snapshots/versions and hold locks/resources, increasing bloat/contention.

9. **Question:** How would you test: What does EXPLAIN show?
   **Answer:** The optimizer’s planned access/operation strategy; actual execution stats are needed to compare estimates.

10. **Question:** How would you test: Why are replicas not backups?
   **Answer:** They replicate many logical errors/deletions and do not provide independent restore history.

11. **Question:** What failure can occur in: What is WAL?
   **Answer:** A log of changes persisted before corresponding data pages, used for crash recovery/durability.

12. **Question:** What failure can occur in: What is MVCC?
   **Answer:** A versioning approach that can let readers see snapshots while writes create newer row versions.

13. **Question:** What failure can occur in: Why can long transactions harm cleanup?
   **Answer:** They may retain old snapshots/versions and hold locks/resources, increasing bloat/contention.

14. **Question:** What failure can occur in: What does EXPLAIN show?
   **Answer:** The optimizer’s planned access/operation strategy; actual execution stats are needed to compare estimates.

15. **Question:** What failure can occur in: Why are replicas not backups?
   **Answer:** They replicate many logical errors/deletions and do not provide independent restore history.

16. **Question:** What operational metric helps with: What is WAL?
   **Answer:** A log of changes persisted before corresponding data pages, used for crash recovery/durability.

17. **Question:** What operational metric helps with: What is MVCC?
   **Answer:** A versioning approach that can let readers see snapshots while writes create newer row versions.

18. **Question:** What operational metric helps with: Why can long transactions harm cleanup?
   **Answer:** They may retain old snapshots/versions and hold locks/resources, increasing bloat/contention.

19. **Question:** What operational metric helps with: What does EXPLAIN show?
   **Answer:** The optimizer’s planned access/operation strategy; actual execution stats are needed to compare estimates.

20. **Question:** What operational metric helps with: Why are replicas not backups?
   **Answer:** They replicate many logical errors/deletions and do not provide independent restore history.

21. **Question:** What tradeoff applies to: What is WAL?
   **Answer:** A log of changes persisted before corresponding data pages, used for crash recovery/durability.

22. **Question:** What tradeoff applies to: What is MVCC?
   **Answer:** A versioning approach that can let readers see snapshots while writes create newer row versions.

23. **Question:** What tradeoff applies to: Why can long transactions harm cleanup?
   **Answer:** They may retain old snapshots/versions and hold locks/resources, increasing bloat/contention.

24. **Question:** What tradeoff applies to: What does EXPLAIN show?
   **Answer:** The optimizer’s planned access/operation strategy; actual execution stats are needed to compare estimates.

25. **Question:** What tradeoff applies to: Why are replicas not backups?
   **Answer:** They replicate many logical errors/deletions and do not provide independent restore history.
