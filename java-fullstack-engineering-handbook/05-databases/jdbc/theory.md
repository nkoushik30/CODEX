# JDBC: database access from Java

JDBC is Java's standard API for relational database access. A production repository must preserve transaction boundaries, bind untrusted values, close resources, handle SQL state deliberately, and make connection ownership clear. This lesson covers `DataSource`, connection pools, prepared statements, result sets, transactions, batching, generated keys, isolation and failure recovery. The example is a compile-only repository method: it does not connect to a database.

## Connection and resource ownership

Use a configured `DataSource` supplied by the application. A pooled connection is a borrowed handle; closing it returns it to the pool. Do not cache a `Connection` in a singleton or share it across concurrent requests. Bound pool size and acquisition wait, and monitor active/idle connections, wait time, timeout rate and database saturation. Keep credentials external and use TLS and least-privilege database roles.

`try`-with-resources should close `Connection`, `PreparedStatement` and `ResultSet` in reverse acquisition order. A pool reset typically rolls back a non-autocommit transaction when the connection is returned, but application code must explicitly commit or roll back. A connection close is not a substitute for deliberate transaction handling.

## Queries and transaction semantics

Bind values with `PreparedStatement`; SQL identifiers cannot generally be bound as values, so dynamic table/order names need a strict allowlist. Map nullable columns with explicit `wasNull()` or typed retrieval. Do not assume result ordering without `ORDER BY`. Use bounded result sizes and streaming only when driver and transaction settings support it.

For a multi-statement unit, disable auto-commit, commit only after all writes succeed, and roll back on failure. Preserve the original exception and attach rollback failure as suppressed context. Retry only errors known to be transient and only when the entire operation is safe to repeat; write idempotency keys or use database constraints for duplicate protection. Isolation names have engine-specific behavior, so document and test the target database.

## Throughput, migrations and observability

Batch inserts where the driver supports them; measure batch size and transaction duration. Avoid N+1 calls and unbounded `IN` lists. Indexes and query plans are engine-specific; inspect plans with representative data. Make schema migrations versioned, ordered and backward compatible for rolling deployments. Log query identity, duration, row count and SQL state without logging secrets or sensitive parameter values.

The Java sample demonstrates bound parameters and resource closure. It compiles against JDK 21 but does not execute SQL because no JDBC driver or server is configured. See [JDBC basics](https://docs.oracle.com/javase/tutorial/jdbc/basics/), [DataSource API](https://docs.oracle.com/en/java/javase/21/docs/api/java.sql/javax/sql/DataSource.html) and [OWASP SQL injection prevention](https://cheatsheetseries.owasp.org/cheatsheets/SQL_Injection_Prevention_Cheat_Sheet.html).
