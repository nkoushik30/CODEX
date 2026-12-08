# JDBC assessment answer key

1. **Expected answer:** Closing a pooled Connection returns the logical handle to the pool; it usually does not close the physical socket.
2. **Expected answer:** PreparedStatement separates SQL syntax from values and applies type-aware binding, which reduces injection risk.
3. **Expected answer:** No. A value placeholder cannot stand for an SQL identifier; select identifiers from a strict allowlist.
4. **Expected answer:** Auto-commit can expose partial multi-statement work; disable it for a unit that must commit or roll back atomically.
5. **Expected answer:** Preserve the original failure and attach rollback failure as suppressed context so neither error is lost.
6. **Expected answer:** A retry may repeat a write whose commit succeeded before the response was lost; use idempotency and outcome reconciliation.
7. **Expected answer:** Relational results have no guaranteed order unless ORDER BY is specified.
8. **Expected answer:** It bounds how long a caller can wait for a pooled connection before failing.
9. **Expected answer:** Use a typed getter and call wasNull(), or use a typed nullable API supported by the driver.
10. **Expected answer:** Batching, generated keys and partial errors vary by driver and engine; validate the deployed combination.
11. **Expected answer:** Observe query counts/traces and inspect repeated per-row lookups; integration tests can assert bounded query count.
12. **Expected answer:** Isolation controls visibility/anomaly behavior among concurrent transactions, with engine-specific details.
13. **Expected answer:** SQLState provides a standardized error category that can support portable classification, supplemented by vendor codes.
14. **Expected answer:** Request generated keys through the JDBC API and test the target driver's returned values and batching behavior.
15. **Expected answer:** A repository boundary owns query mapping and persistence intent; transaction scope usually belongs to a service/use-case boundary.
16. **Expected answer:** Deadlines bound resource occupation and tail latency; propagate a consistent budget to the driver.
17. **Expected answer:** Inject credentials through a managed secret mechanism, grant least privilege and rotate without logging values.
18. **Expected answer:** A migration version records applied schema change history so deployments can reason about current structure.
19. **Expected answer:** SQLite differs in dialect, locking and isolation; it cannot prove target database behavior.
20. **Expected answer:** Use bounded fetch sizes and driver-supported streaming; verify transaction and cursor semantics for the actual engine.
21. **Expected answer:** Indexes consume write/storage resources and can hurt updates; retain those justified by measured plans and workload.
22. **Expected answer:** Return the connection only after commit/rollback and reset session state; rely on pool hygiene but don't assume it fixes leaked transactions.
23. **Expected answer:** A stable operation identifier allows deduplication and reconciliation when a request is retried after ambiguous failure.
24. **Expected answer:** Log query identity, duration, row count and sanitized SQLState; redact parameter values and secrets.
25. **Expected answer:** Production confidence needs integration tests on the deployed engine/driver, migration checks, load evidence and production observability.
26. **Expected answer:** **Solution outline:** Return a sequence diagram: request borrows one connection, executes and closes statements/results, commits or rolls back, and closes the handle to return it to the pool.
27. **Expected answer:** **Solution outline:** Bind every value using a typed setter, distinguish no row from SQL NULL, and test both branches; identifiers come only from an allowlist.
28. **Expected answer:** **Solution outline:** Debit and credit in one transaction; check row counts and invariants; commit once, roll back on any failure and preserve rollback errors as suppressed exceptions.
29. **Expected answer:** **Solution outline:** Classify vendor SQLState/error codes. Retry bounded transient failures only at a safe transaction boundary; do not retry integrity violations blindly.
30. **Expected answer:** **Solution outline:** Map a small enum to fixed SQL fragments; bind all data values separately and reject unknown sort names.
