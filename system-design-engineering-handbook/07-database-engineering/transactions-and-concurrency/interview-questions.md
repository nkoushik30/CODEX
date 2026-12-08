# Database Transactions and Concurrency interview questions and answers

1. **Question:** Explain the principle: What is a lost update?
   **Answer:** Concurrent writes overwrite one another because both act on stale state without conflict detection.

2. **Question:** Explain the principle: How does optimistic concurrency work?
   **Answer:** A version predicate detects if state changed since read; failed match signals conflict.

3. **Question:** Explain the principle: What causes a deadlock?
   **Answer:** Transactions wait on a cycle of locks held by one another; the engine aborts a victim.

4. **Question:** Explain the principle: Is timeout proof of rollback?
   **Answer:** No; commit may have succeeded before acknowledgement was lost.

5. **Question:** Explain the principle: Why enforce constraints in database?
   **Answer:** They protect invariants across concurrent and alternate application writers at the authoritative boundary.

6. **Question:** How would you test: What is a lost update?
   **Answer:** Concurrent writes overwrite one another because both act on stale state without conflict detection.

7. **Question:** How would you test: How does optimistic concurrency work?
   **Answer:** A version predicate detects if state changed since read; failed match signals conflict.

8. **Question:** How would you test: What causes a deadlock?
   **Answer:** Transactions wait on a cycle of locks held by one another; the engine aborts a victim.

9. **Question:** How would you test: Is timeout proof of rollback?
   **Answer:** No; commit may have succeeded before acknowledgement was lost.

10. **Question:** How would you test: Why enforce constraints in database?
   **Answer:** They protect invariants across concurrent and alternate application writers at the authoritative boundary.

11. **Question:** What failure mode affects: What is a lost update?
   **Answer:** Concurrent writes overwrite one another because both act on stale state without conflict detection.

12. **Question:** What failure mode affects: How does optimistic concurrency work?
   **Answer:** A version predicate detects if state changed since read; failed match signals conflict.

13. **Question:** What failure mode affects: What causes a deadlock?
   **Answer:** Transactions wait on a cycle of locks held by one another; the engine aborts a victim.

14. **Question:** What failure mode affects: Is timeout proof of rollback?
   **Answer:** No; commit may have succeeded before acknowledgement was lost.

15. **Question:** What failure mode affects: Why enforce constraints in database?
   **Answer:** They protect invariants across concurrent and alternate application writers at the authoritative boundary.

16. **Question:** How would you operate: What is a lost update?
   **Answer:** Concurrent writes overwrite one another because both act on stale state without conflict detection.

17. **Question:** How would you operate: How does optimistic concurrency work?
   **Answer:** A version predicate detects if state changed since read; failed match signals conflict.

18. **Question:** How would you operate: What causes a deadlock?
   **Answer:** Transactions wait on a cycle of locks held by one another; the engine aborts a victim.

19. **Question:** How would you operate: Is timeout proof of rollback?
   **Answer:** No; commit may have succeeded before acknowledgement was lost.

20. **Question:** How would you operate: Why enforce constraints in database?
   **Answer:** They protect invariants across concurrent and alternate application writers at the authoritative boundary.

21. **Question:** What tradeoff applies to: What is a lost update?
   **Answer:** Concurrent writes overwrite one another because both act on stale state without conflict detection.

22. **Question:** What tradeoff applies to: How does optimistic concurrency work?
   **Answer:** A version predicate detects if state changed since read; failed match signals conflict.

23. **Question:** What tradeoff applies to: What causes a deadlock?
   **Answer:** Transactions wait on a cycle of locks held by one another; the engine aborts a victim.

24. **Question:** What tradeoff applies to: Is timeout proof of rollback?
   **Answer:** No; commit may have succeeded before acknowledgement was lost.

25. **Question:** What tradeoff applies to: Why enforce constraints in database?
   **Answer:** They protect invariants across concurrent and alternate application writers at the authoritative boundary.
