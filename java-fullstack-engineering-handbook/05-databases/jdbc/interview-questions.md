# JDBC interview questions and answers

1. **Question:** What does closing a pooled Connection mean?
   **Answer:** Closing a pooled Connection returns the logical handle to the pool; it usually does not close the physical socket.

2. **Question:** Why use PreparedStatement for values?
   **Answer:** PreparedStatement separates SQL syntax from values and applies type-aware binding, which reduces injection risk.

3. **Question:** Can a placeholder bind a table name?
   **Answer:** No. A value placeholder cannot stand for an SQL identifier; select identifiers from a strict allowlist.

4. **Question:** When is auto-commit dangerous?
   **Answer:** Auto-commit can expose partial multi-statement work; disable it for a unit that must commit or roll back atomically.

5. **Question:** What should happen after rollback itself fails?
   **Answer:** Preserve the original failure and attach rollback failure as suppressed context so neither error is lost.

6. **Question:** How can retry create duplicate writes?
   **Answer:** A retry may repeat a write whose commit succeeded before the response was lost; use idempotency and outcome reconciliation.

7. **Question:** Why is ResultSet order undefined without ORDER BY?
   **Answer:** Relational results have no guaranteed order unless ORDER BY is specified.

8. **Question:** What is a connection pool timeout?
   **Answer:** It bounds how long a caller can wait for a pooled connection before failing.

9. **Question:** How do you map a nullable numeric column?
   **Answer:** Use a typed getter and call wasNull(), or use a typed nullable API supported by the driver.

10. **Question:** Why must batch behavior be checked per driver?
   **Answer:** Batching, generated keys and partial errors vary by driver and engine; validate the deployed combination.

11. **Question:** How do you detect N+1 queries?
   **Answer:** Observe query counts/traces and inspect repeated per-row lookups; integration tests can assert bounded query count.

12. **Question:** What does isolation level describe?
   **Answer:** Isolation controls visibility/anomaly behavior among concurrent transactions, with engine-specific details.

13. **Question:** Why are SQLState codes useful?
   **Answer:** SQLState provides a standardized error category that can support portable classification, supplemented by vendor codes.

14. **Question:** How can generated keys be retrieved?
   **Answer:** Request generated keys through the JDBC API and test the target driver's returned values and batching behavior.

15. **Question:** What belongs in a DAO/repository boundary?
   **Answer:** A repository boundary owns query mapping and persistence intent; transaction scope usually belongs to a service/use-case boundary.

16. **Question:** Why should queries have deadlines?
   **Answer:** Deadlines bound resource occupation and tail latency; propagate a consistent budget to the driver.

17. **Question:** How can credentials be managed safely?
   **Answer:** Inject credentials through a managed secret mechanism, grant least privilege and rotate without logging values.

18. **Question:** What does a schema migration version record?
   **Answer:** A migration version records applied schema change history so deployments can reason about current structure.

19. **Question:** Why can SQLite tests mislead?
   **Answer:** SQLite differs in dialect, locking and isolation; it cannot prove target database behavior.

20. **Question:** How should a large result set be consumed?
   **Answer:** Use bounded fetch sizes and driver-supported streaming; verify transaction and cursor semantics for the actual engine.

21. **Question:** When are indexes harmful?
   **Answer:** Indexes consume write/storage resources and can hurt updates; retain those justified by measured plans and workload.

22. **Question:** How do you avoid leaking transaction state in a pool?
   **Answer:** Return the connection only after commit/rollback and reset session state; rely on pool hygiene but don't assume it fixes leaked transactions.

23. **Question:** What is an idempotency key?
   **Answer:** A stable operation identifier allows deduplication and reconciliation when a request is retried after ambiguous failure.

24. **Question:** How should SQL errors be logged?
   **Answer:** Log query identity, duration, row count and sanitized SQLState; redact parameter values and secrets.

25. **Question:** Which evidence proves a JDBC path works in production?
   **Answer:** Production confidence needs integration tests on the deployed engine/driver, migration checks, load evidence and production observability.
