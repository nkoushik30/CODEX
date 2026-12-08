# Database Transactions and Concurrency assessment answer key

1. **Expected answer:** Concurrent writes overwrite one another because both act on stale state without conflict detection.
2. **Expected answer:** A version predicate detects if state changed since read; failed match signals conflict.
3. **Expected answer:** Transactions wait on a cycle of locks held by one another; the engine aborts a victim.
4. **Expected answer:** No; commit may have succeeded before acknowledgement was lost.
5. **Expected answer:** They protect invariants across concurrent and alternate application writers at the authoritative boundary.
6. **Expected answer:** Concurrent writes overwrite one another because both act on stale state without conflict detection.
7. **Expected answer:** A version predicate detects if state changed since read; failed match signals conflict.
8. **Expected answer:** Transactions wait on a cycle of locks held by one another; the engine aborts a victim.
9. **Expected answer:** No; commit may have succeeded before acknowledgement was lost.
10. **Expected answer:** They protect invariants across concurrent and alternate application writers at the authoritative boundary.
11. **Expected answer:** Concurrent writes overwrite one another because both act on stale state without conflict detection.
12. **Expected answer:** A version predicate detects if state changed since read; failed match signals conflict.
13. **Expected answer:** Transactions wait on a cycle of locks held by one another; the engine aborts a victim.
14. **Expected answer:** No; commit may have succeeded before acknowledgement was lost.
15. **Expected answer:** They protect invariants across concurrent and alternate application writers at the authoritative boundary.
16. **Expected answer:** Concurrent writes overwrite one another because both act on stale state without conflict detection.
17. **Expected answer:** A version predicate detects if state changed since read; failed match signals conflict.
18. **Expected answer:** Transactions wait on a cycle of locks held by one another; the engine aborts a victim.
19. **Expected answer:** No; commit may have succeeded before acknowledgement was lost.
20. **Expected answer:** They protect invariants across concurrent and alternate application writers at the authoritative boundary.
21. **Expected answer:** Concurrent writes overwrite one another because both act on stale state without conflict detection.
22. **Expected answer:** A version predicate detects if state changed since read; failed match signals conflict.
23. **Expected answer:** Transactions wait on a cycle of locks held by one another; the engine aborts a victim.
24. **Expected answer:** No; commit may have succeeded before acknowledgement was lost.
25. **Expected answer:** They protect invariants across concurrent and alternate application writers at the authoritative boundary.
26. **Expected answer:** Execute both updates in one bounded transaction; check affected rows and roll back if any invariant fails.
27. **Expected answer:** Use version checks for conflict detection at low contention; use locks where contention/coordination justifies waiting.
28. **Expected answer:** Update WHERE id=? AND version=? and increment version; treat zero rows as conflict.
29. **Expected answer:** Retry the whole transaction with bounded backoff only when idempotent and no external side effect escaped.
30. **Expected answer:** Construct concurrent schedule against target DB; add constraint/locking/serializable retry where invariant needs it.
